<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@taglib prefix="t" tagdir="/WEB-INF/tags" %>
<%@taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>

<t:pageTemplateWithMenu pageTitle="Companies">
    <link rel="stylesheet" type="text/css" href="${pageContext.request.contextPath}/css/companies.css"/>
    <script src="${pageContext.request.contextPath}/scripts/search-companies.js"></script>

    <div class="table-wrapper">
        <div class="search-container">
            <div class="search-box">
                <input type="text" id="company-search" placeholder="Search companies..." autocomplete="off">
                <svg class="search-icon" xmlns="http://www.w3.org/2000/svg" width="20" height="20" viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="2" stroke-linecap="round" stroke-linejoin="round"><circle cx="11" cy="11" r="8"></circle><line x1="21" y1="21" x2="16.65" y2="16.65"></line></svg>
            </div>
        </div>

        <div class="table-header">
            <div class="header-item">Company Name</div>
            <div class="header-item">Industry Domain</div>
            <div class="header-item">Official Website</div>
        </div>

        <div class="table-body">
            <c:forEach var="company" items="${companies}">
                <div class="table-row ${company.status == 'PENDING' ? 'row-pending' : ''}">
                    <div class="company-name">
                        <a href="${pageContext.request.contextPath}/Profile?id=${company.representativeId}">
                                ${company.name}
                        </a>
                        <c:if test="${company.status == 'PENDING'}">
                            <span class="pending-mini-tag">Pending</span>
                        </c:if>
                    </div>

                    <div class="company-domain">
                        <span class="domain-text">${company.domain}</span>
                    </div>

                    <div class="company-website">
                        <a href="${company.website}" target="_blank" class="external-link">
                                ${company.website}
                            <svg xmlns="http://www.w3.org/2000/svg" width="12" height="12" viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="2" stroke-linecap="round" stroke-linejoin="round" style="margin-left: 5px;"><path d="M18 13v6a2 2 0 0 1-2 2H5a2 2 0 0 1-2-2V8a2 2 0 0 1 2-2h6"></path><polyline points="15 3 21 3 21 9"></polyline><line x1="10" y1="14" x2="21" y2="3"></line></svg>
                        </a>
                    </div>
                </div>
            </c:forEach>
        </div>
    </div>
</t:pageTemplateWithMenu>