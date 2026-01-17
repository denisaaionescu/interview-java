<%@page contentType="text/html" pageEncoding="UTF-8" %>
<%@taglib prefix="t" tagdir="/WEB-INF/tags" %>
<%@taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt" %>

<t:pageTemplateWithMenu cssFilename="internships">
    <script src="${pageContext.request.contextPath}/scripts/search-internships.js"></script>

    <div class="table-wrapper">
        <div class="actions-container">
            <div class="search-box">
                <input type="text" id="internship-search" placeholder="Search by title or company..."
                       autocomplete="off">
                <img src="${pageContext.request.contextPath}/assets/search.png" alt="" class="search-icon">
            </div>
            <c:if test="${pageContext.request.isUserInRole('ADMIN') || pageContext.request.isUserInRole('DEPARTMENT_REPRESENTATIVE')}">
                <div class="add-delete-buttons">
                <a href="${pageContext.request.contextPath}/AddInternship" class="add-btn">
                    <div class="add-btn-content">
                        <img src="${pageContext.request.contextPath}/assets/plus.png" alt="" class="plus-icon">
                        <span>Add Internship</span>
                    </div>
                </a>
                    <form method="POST" action="${pageContext.request.contextPath}/Internships" class="delete-form">
                        <button class="delete-btn" type="submit" name="action" value="deleteAll">
                            <div class="delete-btn-content">
                                <img src="${pageContext.request.contextPath}/assets/minus.png" alt="" class="minus-icon">
                                <span>Delete All Internships</span>
                            </div>
                        </button>
                    </form>
                </div>
            </c:if>
        </div>

        <form method="POST" action="${pageContext.request.contextPath}/Internships">
            <div class="table-header">
                <div class="header-item">Position Title</div>
                <div class="header-item">Company</div>
                <div class="header-item">Applications Deadline</div>
            </div>

            <div class="table-body">
                <c:forEach var="internship" items="${internships}">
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

        <t:paginationButtons currentPage="${currentPage}" totalPages="${totalPages}"/>
    </div>
</t:pageTemplateWithMenu>