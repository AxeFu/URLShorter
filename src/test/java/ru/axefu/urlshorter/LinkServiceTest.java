package ru.axefu.urlshorter;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.test.context.SpringBootTest;
import ru.axefu.urlshorter.component.ShortCodeGenerator;
import ru.axefu.urlshorter.exception.LinkNotFoundException;
import ru.axefu.urlshorter.repository.MemoryRepository;
import ru.axefu.urlshorter.services.LinkService;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
public class LinkServiceTest {

    @Value("${symcount:7}")
    private int symcount;

    @Test
    void createLinkTest() {
        LinkService linkService = new LinkService(symcount, new ShortCodeGenerator(), new MemoryRepository());

        assertEquals(symcount, linkService.create("https://google.com").code().length());
    }

    @Test
    void resolveLinkTest() {
        LinkService linkService = new LinkService(symcount, new ShortCodeGenerator(), new MemoryRepository());
        String code = linkService.create("https://link.test").code();

        assertEquals("https://link.test", linkService.resolve(code).getOriginalUrl());

        LinkNotFoundException exception = null;
        try {
            linkService.resolve("TestCode");
            fail();
        } catch (LinkNotFoundException e) {
            exception = e;
        }
        assertNotEquals(null, exception);

        assertEquals(code, linkService.create("https://link.test").code());
    }
}
