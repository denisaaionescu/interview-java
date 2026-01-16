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
                <svg class="search-icon" xmlns="http://www.w3.org/2000/svg" width="20" height="20" viewBox="0 0 24 24"
                     fill="none" stroke="currentColor" stroke-width="2" stroke-linecap="round" stroke-linejoin="round">
                    <circle cx="11" cy="11" r="8"></circle>
                    <line x1="21" y1="21" x2="16.65" y2="16.65"></line>
                </svg>
            </div>
            <c:if test="${pageContext.request.isUserInRole('ADMIN') || pageContext.request.isUserInRole('DEPARTMENT_REPRESENTATIVE')}">
                <a href="${pageContext.request.contextPath}/AddInternship" class="add-btn">
                    <div class="add-btn-content">
                        <svg xmlns="http://www.w3.org/2000/svg" width="18" height="18" viewBox="0 0 24 24" fill="none"
                             stroke="currentColor" stroke-width="2" stroke-linecap="round" stroke-linejoin="round">
                            <line x1="12" y1="5" x2="12" y2="19"></line>
                            <line x1="5" y1="12" x2="19" y2="12"></line>
                        </svg>
                        <span>Add Internship</span>
                    </div>
                </a>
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
                                <c:if test="${pageContext.request.isUserInRole('ADMIN') || pageContext.request.isUserInRole('DEPARTMENT_REPRESENTATIVE')}">
                                    <input type="checkbox" name="selectedInternshipIds" value="${internship.id}">
                                </c:if>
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

            <c:if test="${pageContext.request.isUserInRole('ADMIN') || pageContext.request.isUserInRole('DEPARTMENT_REPRESENTATIVE')}">
                <button class="default-btn" type="submit" name="action" value="delete">Delete Internships</button>
            </c:if>
        </form>

        <t:paginationButtons currentPage="${currentPage}" totalPages="${totalPages}"/>
    </div>
</t:pageTemplateWithMenu>