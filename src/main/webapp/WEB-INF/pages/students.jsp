<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@taglib prefix="t" tagdir="/WEB-INF/tags" %>
<%@taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>

<t:pageTemplateWithMenu pageTitle="Students">
    <link rel="stylesheet" type="text/css" href="${pageContext.request.contextPath}/css/students.css"/>
    <script src="${pageContext.request.contextPath}/scripts/search-students.js"></script>

    <div class="table-wrapper">
        <div class="actions-container">
            <div class="search-box">
                <svg class="search-icon" xmlns="http://www.w3.org/2000/svg" width="20" height="20" viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="2" stroke-linecap="round" stroke-linejoin="round"><circle cx="11" cy="11" r="8"></circle><line x1="21" y1="21" x2="16.65" y2="16.65"></line></svg>
                <input type="text" id="student-search" placeholder="Search by student name..." autocomplete="off">
            </div>
        </div>

        <div class="filter-options">
            <span class="filter-label">Filter by internship status:</span>
            <div class="filter-buttons-group">
                <button class="filter-btn active" data-filter="all">All</button>
                <button class="filter-btn" data-filter="true">Assigned</button>
                <button class="filter-btn" data-filter="false">Unassigned</button>
            </div>
        </div>

        <div class="table-header">
            <div class="header-item">Full Name</div>
            <div class="header-item">Email Address</div>
            <div class="header-item">Major</div>
            <div class="header-item">Internship Status</div>
        </div>

        <div class="table-body">
            <c:forEach var="student" items="${students}">
                <div class="table-row" data-status="${student.hasInternship}">
                    <div class="student-name">
                        <a href="${pageContext.request.contextPath}/Profile?id=${student.userId}">
                            ${student.firstName} ${student.lastName}
                        </a>
                    </div>
                    <div class="student-email">${student.email}</div>
                    <div class="student-major">${student.major}</div>
                    <div class="student-internship-status">
                        <span class="status-badge ${student.hasInternship ? 'assigned' : 'unassigned'}">
                                ${student.hasInternship ? 'Assigned' : 'Unassigned'}
                        </span>
                    </div>
                </div>
            </c:forEach>
        </div>
    </div>
</t:pageTemplateWithMenu>