document.addEventListener("DOMContentLoaded", function() {
    const searchInput = document.getElementById('internship-search');
    const rows = document.querySelectorAll('.table-row');

    if (searchInput) {
        searchInput.addEventListener('input', function() {
            const query = searchInput.value.toLowerCase().trim();

            rows.forEach(row => {
                const title = row.querySelector('.internship-title').textContent.toLowerCase();
                const reqs = row.querySelector('.internship-reqs').textContent.toLowerCase();

                if (title.includes(query) || reqs.includes(query)) {
                    row.style.display = "grid";
                } else {
                    row.style.display = "none";
                }
            });
        });
    }
});