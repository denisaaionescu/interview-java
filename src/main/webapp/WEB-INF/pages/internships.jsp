<%@page contentType="text/html" pageEncoding="UTF-8" %>
<%@taglib prefix="t" tagdir="/WEB-INF/tags" %>
<%@taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt" %>

<t:pageTemplateWithMenu cssFilename="internships">

    <div class="table-wrapper">
        <div class="actions-container">
            <t:searchBox placeholder="Search internships by title..." searchValue="${param.searchValue}"/>
            <c:if test="${pageContext.request.isUserInRole('ADMIN') || pageContext.request.isUserInRole('DEPARTMENT_REPRESENTATIVE') || pageContext.request.isUserInRole('COMPANY_REPRESENTATIVE')}">
                <div class="add-delete-buttons">
                    <t:button text="Add Internship" icon="plus" href="AddInternship"/>
                    <form method="POST" action="${pageContext.request.contextPath}/ViewInternships" class="delete-form">
                        <input type="hidden" name="action" value="deleteAll">
                        <t:button text="Delete All Internships" icon="minus"/>
                    </form>
                </div>
            </c:if>
        </div>

        <form method="POST" action="${pageContext.request.contextPath}/ViewInternships">
            <div class="table-header">
                <div class="header-item">Position Title</div>
                <div class="header-item">Company</div>
                <div class="header-item">Applications Deadline</div>
            </div>

            <div class="table-body">
                <c:forEach var="internship" items="${positionListView.positions}">
                    <c:set var="isPending" value="${internship.status == 'PENDING'}"/>
                    <c:set var="canSeePending"
                           value="${pageContext.request.isUserInRole('ADMIN') || pageContext.request.isUserInRole('DEPARTMENT_REPRESENTATIVE')}"/>
                    <c:if test="${canSeePending || !isPending}">
                        <div class="table-row ${internship.status == 'PENDING' ? 'row-pending' : ''}">
                            <div class="internship-title">
                                <a href="${pageContext.request.contextPath}/ViewInternship?id=${internship.id}">${internship.title}</a>
                                <c:if test="${internship.status == 'PENDING'}">
                                    <span class="pending-mini-tag">Pending</span>
                                </c:if>
                            </div>
                            <div class="internship-company">${internship.companyName}</div>
                            <div class="internship-date">
                                <fmt:formatDate value="${internship.applicationDeadline}" pattern="dd.MM.yyyy"/>
                            </div>
                        </div>
                    </c:if>
                </c:forEach>
            </div>
        </form>

        <t:paginationButtons currentPage="${positionListView.pagination.currentPage}" totalPages="${positionListView.pagination.totalPages}"/>
    </div>
</t:pageTemplateWithMenu>