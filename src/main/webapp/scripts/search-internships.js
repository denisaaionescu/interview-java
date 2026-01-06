document.addEventListener("DOMContentLoaded", function() {
    const searchInput = document.getElementById('internship-search');
    const rows = document.querySelectorAll('.table-row');

    if (searchInput) {
        searchInput.addEventListener('input', function() {
            const query = searchInput.value.toLowerCase().trim();

            rows.forEach(row => {
                const titleEl = row.querySelector('.internship-title');
                const companyEl = row.querySelector('.internship-company');

                const title = titleEl ? titleEl.textContent.toLowerCase() : "";
                const company = companyEl ? companyEl.textContent.toLowerCase() : "";

                if (title.includes(query) || company.includes(query)) {
                    row.style.display = "grid";
                } else {
                    row.style.display = "none";
                }
            });
        });
    }
});