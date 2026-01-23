function applyFilter(status) {
    const urlParams = new URLSearchParams(window.location.search);

    if (status === 'all') {
        urlParams.delete('internshipStatus');
    } else if (status === "assigned") {
        urlParams.set('internshipStatus', "assigned");
    } else if (status === "unassigned") {
        urlParams.set('internshipStatus', "unassigned");
    }

    // Always reset to page 1 when changing filters
    urlParams.set('page', '1');

    window.location.href = window.location.pathname + '?' + urlParams.toString();
}