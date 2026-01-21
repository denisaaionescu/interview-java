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
                <form method="POST" action="${pageContext.request.contextPath}/ViewCompanies" class="delete-form">
                    <input type="hidden" name="action" value="deleteAll">
                    <t:button text="Delete All Companies" icon="minus"/>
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
                <c:forEach var="companies" items="${companyListView.companies}">
                    <c:set var="isPending" value="${companies.companyStatus == 'PENDING'}"/>
                    <c:set var="canSeePending"
                           value="${pageContext.request.isUserInRole('ADMIN') || pageContext.request.isUserInRole('DEPARTMENT_REPRESENTATIVE')}"/>
                    <c:if test="${canSeePending || !isPending}">
                        <div class="table-row ${companies.companyStatus  == 'PENDING' ? 'row-pending' : ''}">
                            <div class="company-name">
                                <a href="${pageContext.request.contextPath}/Profile?id=${companies.representativeId}">
                                        ${companies.companyName}
                                </a>
                                <c:if test="${companies.companyStatus == 'PENDING'}">
                                    <span class="pending-mini-tag">Pending</span>
                                </c:if>
                            </div>

                            <div class="company-domain">
                                <span class="domain-text">${companies.companyDomain}</span>
                            </div>

                            <div class="representative-name">
                                <span>${companies.representativeFirstName} ${companies.representativeLastName}</span>
                            </div>

                            <div class="representative-email">
                                <span>${companies.representativeEmail}</span>
                            </div>
                        </div>
                    </c:if>
                </c:forEach>
            </div>
        </form>

        <t:paginationButtons currentPage="${companyListView.currentPage}" totalPages="${companyListView.totalPages}" />
    </div>
</t:pageTemplateWithMenu>