const form = document.getElementById("shorter-form");
form.addEventListener("submit", event => create(event));
const copyButton = document.getElementById("copy-button");
copyButton.addEventListener("click", event => copy());

function create(event) {
    event.preventDefault();

    const result = document.getElementById("result");
    const resultUrl = document.getElementById("result-url");
    const input = document.getElementById("url-input");

    shortenUrl(input.value).then(link => {
        console.log(link);
        resultUrl.textContent = link.shortUrl;
        result.hidden = false;
    }).catch(error => console.error(error));
}

function copy() {
    const shortUtl = document.getElementById("result-url");
    navigator.clipboard.writeText(shortUtl.textContent);
}

async function shortenUrl(originalUrl) {
    const response = await fetch("/api/links", {
        method: "POST",
        headers: {
            "Content-Type": "application/json"
        },
        body: JSON.stringify({ originalUrl })
    });

    if (!response.ok) {
        throw new Error("Не удалось сократить ссылку");
    }

    return await response.json();
}