document.addEventListener("DOMContentLoaded", function() {
    const searchInput = document.getElementById('student-search');
    const filterButtons = document.querySelectorAll('.filter-btn');
    const rows = document.querySelectorAll('.table-row');

    let currentFilter = 'all';

    function applyFilters() {
        const searchTerm = searchInput.value.toLowerCase().trim();

        rows.forEach(row => {
            const name = row.querySelector('.student-name').textContent.toLowerCase();
            const studentStatus = String(row.getAttribute('data-status')).toLowerCase().trim();
            const matchesSearch = name.includes(searchTerm);
            const matchesFilter = (currentFilter === 'all') || (studentStatus === currentFilter);

            if (matchesSearch && matchesFilter) {
                row.style.display = "grid";
            } else {
                row.style.display = "none";
            }
        });
    }

    if (searchInput) {
        searchInput.addEventListener('input', applyFilters);
    }

    filterButtons.forEach(btn => {
        btn.addEventListener('click', function() {
            filterButtons.forEach(b => b.classList.remove('active'));
            this.classList.add('active');

            currentFilter = this.getAttribute('data-filter');
            applyFilters();
        });
    });
});