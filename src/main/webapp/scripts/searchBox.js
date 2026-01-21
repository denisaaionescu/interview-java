let typingTimer;
const doneTypingInterval = 800;

function performSearch() {
    const searchInput = document.getElementById('search-input');
    if (!searchInput) return;

    const searchValue = searchInput.value;
    const urlParams = new URLSearchParams(window.location.search);

    // Folosim 'search' pentru a fi compatibili cu ${param.search}
    urlParams.set('searchValue', searchValue);
    urlParams.set('page', '1');

    window.location.href = window.location.pathname + '?' + urlParams.toString();
}

window.addEventListener('DOMContentLoaded', () => {
    const input = document.getElementById('search-input');

    if (input) {
        input.addEventListener('input', function () {
            clearTimeout(typingTimer);
            typingTimer = setTimeout(performSearch, doneTypingInterval);
        });

        if (input.value.length > 0) {
            input.focus();
            input.setSelectionRange(input.value.length, input.value.length);
        }
    }
});