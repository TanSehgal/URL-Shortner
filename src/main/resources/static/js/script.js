const form = document.getElementById('shortenForm');
const messageBox = document.getElementById('message');
const recentLinks = document.getElementById('recentLinks');

function showMessage(html, isError = false) {
    messageBox.innerHTML = html;
    messageBox.classList.remove('hidden');
    messageBox.classList.toggle('error', isError);
}

async function loadRecentLinks() {
    const response = await fetch('/api/links');
    const links = await response.json();
    if (!links.length) {
        recentLinks.innerHTML = '<p class="muted">No short links created yet.</p>';
        return;
    }

    recentLinks.innerHTML = links.map(link => `
        <div class="link-item">
            <div class="url-block"><strong>Short:</strong> <a href="${link.shortUrl}" target="_blank">${link.shortUrl}</a></div>
            <div class="url-block"><strong>Original:</strong> ${link.originalUrl}</div>
            <div class="small">Clicks: ${link.clickCount}</div>
        </div>
    `).join('');
}

form.addEventListener('submit', async (event) => {
    event.preventDefault();

    const payload = {
        url: document.getElementById('url').value.trim(),
        customCode: document.getElementById('customCode').value.trim()
    };

    const response = await fetch('/api/shorten', {
        method: 'POST',
        headers: { 'Content-Type': 'application/json' },
        body: JSON.stringify(payload)
    });

    const data = await response.json();

    if (!response.ok) {
        showMessage(`<strong>Error:</strong> ${data.error}`, true);
        return;
    }

    showMessage(`
        <h3>Short URL created 🎉</h3>
        <div class="url-block"><strong>Original:</strong> ${data.originalUrl}</div>
        <div class="url-block"><strong>Shortened:</strong> <a href="${data.shortUrl}" target="_blank">${data.shortUrl}</a></div>
        <button class="copy-btn" onclick="navigator.clipboard.writeText('${data.shortUrl}')">Copy Link</button>
    `);

    form.reset();
    loadRecentLinks();
});

loadRecentLinks();
