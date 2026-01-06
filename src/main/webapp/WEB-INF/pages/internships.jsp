<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@taglib prefix="t" tagdir="/WEB-INF/tags" %>
<%@taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt" %>

<t:pageTemplateWithMenu pageTitle="Internships">
    <link rel="stylesheet" type="text/css" href="${pageContext.request.contextPath}/css/internships.css"/>
    <script src="${pageContext.request.contextPath}/scripts/search-internships.js"></script>

    <div class="table-wrapper">
        <div class="search-container">
            <div class="search-box">
                <input type="text" id="internship-search" placeholder="Search by title or company..." autocomplete="off">
                <svg class="search-icon" xmlns="http://www.w3.org/2000/svg" width="20" height="20" viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="2" stroke-linecap="round" stroke-linejoin="round"><circle cx="11" cy="11" r="8"></circle><line x1="21" y1="21" x2="16.65" y2="16.65"></line></svg>
            </div>
        </div>

        <div class="table-header">
            <div class="header-item">Position Title</div>
            <div class="header-item">Company</div>
            <div class="header-item">Deadline</div>
            <div class="header-item">Status</div>
        </div>

        <div class="table-body">
            <c:forEach var="internship" items="${internships}">
                <div class="table-row">
                    <div class="internship-title">
                        <a href="${pageContext.request.contextPath}/ViewInternship?id=${internship.id}">${internship.title}</a>
                    </div>
                    <%--TODO CHANGE WITH COMPANY--%>
                    <div class="internship-company">${internship.description}</div>
                    <div class="internship-date">
                        <fmt:formatDate value="${internship.applicationDeadline}" pattern="dd.MM.yyyy" />
                    </div>
                    <div class="internship-status">
                        <span class="status-badge ${internship.status.toString().toLowerCase()}">
                                ${internship.status}
                        </span>
                    </div>
                </div>
            </c:forEach>
        </div>
    </div>
</t:pageTemplateWithMenu>