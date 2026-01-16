<%@page contentType="text/html" pageEncoding="UTF-8" %>
<%@taglib prefix="t" tagdir="/WEB-INF/tags" %>
<%@taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>

<t:pageTemplateWithMenu cssFilename="students">
    <script src="${pageContext.request.contextPath}/scripts/search-students.js"></script>

    <div class="table-wrapper">
        <div class="actions-container">
            <div class="search-box">
                <svg class="search-icon" xmlns="http://www.w3.org/2000/svg" width="20" height="20" viewBox="0 0 24 24"
                     fill="none" stroke="currentColor" stroke-width="2" stroke-linecap="round" stroke-linejoin="round">
                    <circle cx="11" cy="11" r="8"></circle>
                    <line x1="21" y1="21" x2="16.65" y2="16.65"></line>
                </svg>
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

        <form method="POST" action="${pageContext.request.contextPath}/Students">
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
                            <c:if test="${!pageContext.request.isUserInRole('COMPANY_REPRESENTATIVE')}">
                            <input type="checkbox" name="selectedStudentIds" value="${student.userId}">
                            </c:if>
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
            <c:if test="${!pageContext.request.isUserInRole('COMPANY_REPRESENTATIVE')}">
            <div class="assign-delete">

                <select name="internshipId" class="default-select">

                    <option value="" disabled selected>Choose Internship...</option>

                    <c:forEach var="internship" items="${internships}">
                        <option value="${internship.id}">${internship.title}</option>
                    </c:forEach>
                </select>
                </c:if>
                <c:if test="${!pageContext.request.isUserInRole('COMPANY_REPRESENTATIVE')}">
                <button type="submit" name="action" class="default-btn" value="assign">Assign to Internship</button>
                <button type="submit" name="action" class="default-btn" value="delete">Delete selected</button>
                </c:if>
            </div>
        </form>

        <t:paginationButtons currentPage="${currentPage}" totalPages="${totalPages}"/>

        <div class="actions-buttons">
            <form action="${pageContext.request.contextPath}/ImportStudents" method="POST" enctype="multipart/form-data"
                  class="import-form">
                <div class="import-button">
                    <label for="excel-upload" class="default-btn import-label">
                        <svg xmlns="http://www.w3.org/2000/svg" width="16" height="16" viewBox="0 0 24 24" fill="none"
                             stroke="currentColor" stroke-width="2" style="margin-right: 8px;">
                            <path d="M21 15v4a2 2 0 0 1-2 2H5a2 2 0 0 1-2-2v-4"></path>
                            <polyline points="17 8 12 3 7 8"></polyline>
                            <line x1="12" y1="3" x2="12" y2="15"></line>
                        </svg>
                        Import Students
                    </label>
                    <input type="file" id="excel-upload" name="excelFile" accept=".xlsx, .xls"
                           onchange="this.form.submit()" style="display: none;">
                </div>
            </form>
            <t:button text="Export Grades" link="ExportStudentsGrades"/>
        </div>

    </div>


</t:pageTemplateWithMenu>