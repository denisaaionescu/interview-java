<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@taglib prefix="t" tagdir="/WEB-INF/tags" %>
<%@taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>

<t:pageTemplateWithMenu cssFilename="companies">
    <script src="${pageContext.request.contextPath}/scripts/search-companies.js"></script>

    <div class="table-wrapper">
        <div class="actions-container">
        <div class="search-container">
            <div class="search-box">
                <input type="text" id="company-search" placeholder="Search companies..." autocomplete="off">
                <img src="${pageContext.request.contextPath}/assets/search.png" alt="" class="search-icon">
            </div>
        </div>
        <c:if test="${pageContext.request.isUserInRole('ADMIN') || pageContext.request.isUserInRole('DEPARTMENT_REPRESENTATIVE')}">
            <form method="POST" action="${pageContext.request.contextPath}/Companies" class="delete-form">
                <button class="delete-btn" type="submit" name="action" value="deleteAll">
                    <div class="delete-btn-content">
                        <img src="${pageContext.request.contextPath}/assets/minus.png" alt="" class="minus-icon">
                        <span>Delete All Companies</span>
                    </div>
                </button>
            </form>
        </c:if>
        </div>
        <form>
            <div class="table-header">
                <div class="header-item">Company Name</div>
                <div class="header-item">Industry Domain</div>
                <div class="header-item">Representative Name</div>
                <div class="header-item">Representative Email</div>
            </div>

            <div class="table-body">
                <c:forEach var="companyRepresentative" items="${companiesRepresentatives}">
                    <c:set var="isPending" value="${internship.status == 'PENDING'}"/>
                    <c:set var="canSeePending"
                           value="${pageContext.request.isUserInRole('ADMIN') || pageContext.request.isUserInRole('DEPARTMENT_REPRESENTATIVE')}"/>
                    <c:if test="${canSeePending || !isPending}">
                        <div class="table-row ${companyRepresentative.status == 'PENDING' ? 'row-pending' : ''}">
                            <div class="company-name">
                                <a href="${pageContext.request.contextPath}/Profile?id=${companyRepresentative.id}">
                                        ${companyRepresentative.companyProfile.name}
                                </a>
                                <c:if test="${companyRepresentative.status == 'PENDING'}">
                                    <span class="pending-mini-tag">Pending</span>
                                </c:if>
                            </div>

                            <div class="company-domain">
                                <span class="domain-text">${companyRepresentative.companyProfile.domain}</span>
                            </div>

                            <div class="representative-name">
                                <span>${companyRepresentative.firstName} ${companyRepresentative.lastName}</span>
                            </div>

                            <div class="representative-email">
                                <span>${companyRepresentative.email}</span>
                            </div>
                        </div>
                    </c:if>
                </c:forEach>
            </div>
        </form>

        <t:paginationButtons currentPage="${currentPage}" totalPages="${totalPages}" />
    </div>
</t:pageTemplateWithMenu>