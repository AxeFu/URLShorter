package ru.axefu.urlshorter;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.test.context.SpringBootTest;
import ru.axefu.urlshorter.component.ShortCodeGenerator;
import ru.axefu.urlshorter.services.LinkService;

import java.util.HashMap;
import java.util.concurrent.ThreadLocalRandom;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
class GeneratorTests {

    @Value("${symcount:7}")
    private int symcount;

    @Test
    void checkCollisionsForGenerator() {
        ShortCodeGenerator generator = new ShortCodeGenerator();

        HashMap<String, String> container = new HashMap<>();
        for (int k = 0; k < 100_000; k++) {
            String random = ThreadLocalRandom.current().ints(48, 123).filter(i -> (i <= 57 || i >= 65) && (i <= 90 || i >= 97)).limit(10).collect(StringBuilder::new, StringBuilder::appendCodePoint, StringBuilder::append).toString();
            if (container.containsKey(random)) continue;
            String generated = generator.generate(random, symcount);
            assertFalse(container.containsValue(generated));
            container.put(random, generated);
        }
    }

    @Test
    void generatorOutputIsComparable() {
        ShortCodeGenerator generator = new ShortCodeGenerator();

        String url1 = "https://google.com";
        String url2 = "https://ya.ru";

        String res1 = generator.generate(url1, symcount);
        String res2 = generator.generate(url2, symcount);

        assertNotEquals(res1, res2);
        assertEquals(res1, generator.generate(url1, symcount));
        assertEquals(res2, generator.generate(url2, symcount));
    }

}
