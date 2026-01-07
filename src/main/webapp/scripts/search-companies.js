document.addEventListener("DOMContentLoaded", function() {
    const searchInput = document.getElementById('company-search');
    const rows = document.querySelectorAll('.table-row');

    if (searchInput) {
        searchInput.addEventListener('input', function() {
            const query = this.value.toLowerCase().trim();

            rows.forEach(row => {
                const name = row.querySelector('.company-name').textContent.toLowerCase();
                const domain = row.querySelector('.company-domain').textContent.toLowerCase();

                if (name.includes(query) || domain.includes(query)) {
                    row.style.display = "grid";
                } else {
                    row.style.display = "none";
                }
            });
        });
    }
});