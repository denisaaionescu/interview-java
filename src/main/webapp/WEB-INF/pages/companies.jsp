<%@page contentType="text/html" pageEncoding="UTF-8" %>
<%@taglib prefix="t" tagdir="/WEB-INF/tags" %>
<%@taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>

<t:pageTemplateWithMenu cssFilename="companies">
    <script src="${pageContext.request.contextPath}/scripts/search-companies.js"></script>

    <div class="table-wrapper">
        <div class="search-container">
            <div class="search-box">
                <input type="text" id="company-search" placeholder="Search companies..." autocomplete="off">
                <svg class="search-icon" xmlns="http://www.w3.org/2000/svg" width="20" height="20" viewBox="0 0 24 24"
                     fill="none" stroke="currentColor" stroke-width="2" stroke-linecap="round" stroke-linejoin="round">
                    <circle cx="11" cy="11" r="8"></circle>
                    <line x1="21" y1="21" x2="16.65" y2="16.65"></line>
                </svg>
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
                <c:forEach var="companyRepresentative" items="${companiesRepresentatives}">
                    <c:set var="isPending" value="${internship.status == 'PENDING'}"/>
                    <c:set var="canSeePending"
                           value="${pageContext.request.isUserInRole('ADMIN') || pageContext.request.isUserInRole('DEPARTMENT_REPRESENTATIVE')}"/>
                    <c:if test="${canSeePending || !isPending}">
                        <div class="table-row ${companyRepresentative.status == 'PENDING' ? 'row-pending' : ''}">
                            <div class="company-name">
                                <c:if test="${pageContext.request.isUserInRole('ADMIN') || pageContext.request.isUserInRole('DEPARTMENT_REPRESENTATIVE')}">
                                    <input type="checkbox" name="selectedCompaniesIds"
                                           value="${companyRepresentative.id}">
                                </c:if>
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

            <c:if test="${pageContext.request.isUserInRole('ADMIN') || pageContext.request.isUserInRole('DEPARTMENT_REPRESENTATIVE')}">
                <button class="default-btn" type="submit">Delete Companies</button>
            </c:if>
        </form>

        <t:paginationButtons currentPage="${currentPage}" totalPages="${totalPages}"/>

        <c:if test="${pageContext.request.isUserInRole('ADMIN')}">
            <div class="admin-actions">
                <t:button text="Add Department Representitive  Account" link="AddDepartmentRepresentitive" type="de"/>
            </div>
        </c:if>
    </div>
</t:pageTemplateWithMenu>