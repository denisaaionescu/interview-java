<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@taglib prefix="t" tagdir="/WEB-INF/tags" %>
<%@taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>

<t:pageTemplateWithMenu cssFilename="companies">
    <script src="${pageContext.request.contextPath}/scripts/search-companies.js"></script>

    <div class="table-wrapper">
        <div class="search-container">
            <div class="search-box">
                <input type="text" id="company-search" placeholder="Search companies..." autocomplete="off">
                <svg class="search-icon" xmlns="http://www.w3.org/2000/svg" width="20" height="20" viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="2" stroke-linecap="round" stroke-linejoin="round"><circle cx="11" cy="11" r="8"></circle><line x1="21" y1="21" x2="16.65" y2="16.65"></line></svg>
            </div>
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
                    <div class="table-row ${companies.companyStatus == 'PENDING' ? 'row-pending' : ''}">
                        <div class="company-name">
                            <c:if test="${pageContext.request.isUserInRole('ADMIN') || pageContext.request.isUserInRole('DEPARTMENT_REPRESENTATIVE')}">
                                <input type="checkbox" name="selectedCompaniesIds"
                                       value="${companies.representativeId}">
                            </c:if>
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

        <c:if test="${pageContext.request.isUserInRole('ADMIN') || pageContext.request.isUserInRole('DEPARTMENT_REPRESENTATIVE')}">
            <button class="default-btn" type="submit">Delete Companies</button>
        </c:if>
    </form>

        <t:paginationButtons currentPage="${companyListView.currentPage}" totalPages="${companyListView.totalPages}" />
    </div>
</t:pageTemplateWithMenu>