<%@taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@attribute name="currentPage" required="true" type="java.lang.Integer" %>
<%@attribute name="totalPages" required="true" type="java.lang.Integer" %>

<%-- Create a dynamic url with existing parameters (excluding page)--%>
<c:set var="dynamicParams" value="" />
<c:forEach items="${param}" var="entry">
    <c:if test="${entry.key != 'page'}">
        <c:set var="dynamicParams" value="${dynamicParams}&${entry.key}=${entry.value}" />
    </c:if>
</c:forEach>

<nav aria-label="Simple Pagination">
    <ul class="pagination">
        <%-- Previous --%>
        <li class="page-item ${currentPage <= 1 ? 'disabled' : ''}">
            <a class="page-link" href="?page=${currentPage - 1}${dynamicParams}">Previous</a>
        </li>

        <%-- Page 1 --%>
        <li class="page-item ${currentPage == 1 ? 'active' : ''}">
            <a class="page-link" href="?page=1${dynamicParams}">1</a>
        </li>

        <c:if test="${currentPage > 2}">
            <li class="page-item disabled"><span class="page-link">...</span></li>
        </c:if>

        <%-- Middle Page --%>
        <c:if test="${currentPage > 1 && currentPage < totalPages}">
            <li class="page-item active">
                <a class="page-link" href="?page=${currentPage}${dynamicParams}">${currentPage}</a>
            </li>
        </c:if>

        <c:if test="${currentPage < totalPages - 1}">
            <li class="page-item disabled"><span class="page-link">...</span></li>
        </c:if>

        <%-- Last Page --%>
        <c:if test="${totalPages > 1}">
            <li class="page-item ${currentPage == totalPages ? 'active' : ''}">
                <a class="page-link" href="?page=${totalPages}${dynamicParams}">${totalPages}</a>
            </li>
        </c:if>

        <%-- Next --%>
        <li class="page-item ${currentPage >= totalPages ? 'disabled' : ''}">
            <a class="page-link" href="?page=${currentPage + 1}${dynamicParams}">Next</a>
        </li>
    </ul>
</nav>