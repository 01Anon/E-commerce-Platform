// Theme Toggle — persists choice in localStorage
(function () {
    var saved = localStorage.getItem('theme');
    if (saved) {
        document.documentElement.setAttribute('data-theme', saved);
    }
})();

function toggleTheme() {
    var current = document.documentElement.getAttribute('data-theme');
    var next = current === 'dark' ? 'light' : 'dark';
    document.documentElement.setAttribute('data-theme', next);
    localStorage.setItem('theme', next);

    // Update the icon on the toggle button
    var btn = document.getElementById('themeToggleBtn');
    if (btn) {
        btn.textContent = next === 'dark' ? '☀️' : '🌙';
    }
}

// Set correct icon on page load
document.addEventListener('DOMContentLoaded', function () {
    var theme = localStorage.getItem('theme') || 'light';
    var btn = document.getElementById('themeToggleBtn');
    if (btn) {
        btn.textContent = theme === 'dark' ? '☀️' : '🌙';
    }
});
