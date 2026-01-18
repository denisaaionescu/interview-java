<%@taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@attribute name="currentPage" required="true" type="java.lang.Integer" %>
<%@attribute name="totalPages" required="true" type="java.lang.Integer" %>

<link rel="stylesheet" href="${pageContext.request.contextPath}/css/tags/paginationButtons.css">

<nav aria-label="Simple Pagination">
    <ul class="pagination">
        <li class="page-item ${(currentPage == 1 || currentPage == null) ? 'disabled' : ''}">
            <a class="page-link" href="?page=${currentPage - 1}">Previous</a>
        </li>

        <li class="page-item ${currentPage == 1 ? 'active' : ''}">
            <a class="page-link" href="?page=1">1</a>
        </li>

        <c:if test="${currentPage > 2}">
            <li class="page-item disabled"><span class="page-link">...</span></li>
        </c:if>

        <c:if test="${currentPage > 1 && currentPage < totalPages}">
            <li class="page-item active">
                <a class="page-link" href="?page=${currentPage}">${currentPage}</a>
            </li>
        </c:if>

        <c:if test="${currentPage < totalPages - 1}">
            <li class="page-item disabled"><span class="page-link">...</span></li>
        </c:if>

        <c:if test="${totalPages > 1}">
            <li class="page-item ${currentPage == totalPages ? 'active' : ''}">
                <a class="page-link" href="?page=${totalPages}">${totalPages}</a>
            </li>
        </c:if>

        <li class="page-item ${currentPage == totalPages ? 'disabled' : ''}">
            <a class="page-link" href="?page=${currentPage + 1}">Next</a>
        </li>
    </ul>
</nav>