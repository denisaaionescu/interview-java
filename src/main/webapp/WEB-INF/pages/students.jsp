<%@page contentType="text/html" pageEncoding="UTF-8" %>
<%@taglib prefix="t" tagdir="/WEB-INF/tags" %>
<%@taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>

<t:pageTemplateWithMenu cssFilename="students">
    <script src="${pageContext.request.contextPath}/scripts/search-students.js"></script>

    <div class="table-wrapper">
        <div class="actions-container">
            <div class="search-box">
                <img src="${pageContext.request.contextPath}/assets/search.png" alt="" class="search-icon">
                <input type="text" id="student-search" placeholder="Search by student name..." autocomplete="off">
            </div>
    <c:if test="${pageContext.request.isUserInRole('ADMIN')||pageContext.request.isUserInRole('DEPARTMENT_REPRESENTATIVE')}">
            <form method="POST" action="${pageContext.request.contextPath}/Students" class="delete-form">
                    <button class="delete-btn" type="submit" name="action" value="deleteAll">
                        <div class="delete-btn-content">
                            <img src="${pageContext.request.contextPath}/assets/minus.png" alt="" class="minus-icon">
                            <span>Delete All Students</span>
                        </div>
                    </button>
                </form>
            </c:if>
        </div>

        <div class="filter-options">
            <span class="filter-label">Filter by internship status:</span>
            <div class="filter-row">
                <div class="filter-buttons-group">
                    <button class="filter-btn active" data-filter="all">All</button>
                    <button class="filter-btn" data-filter="true">Assigned</button>
                    <button class="filter-btn" data-filter="false">Unassigned</button>
                </div>
                <c:if test="${pageContext.request.isUserInRole('ADMIN') || pageContext.request.isUserInRole('DEPARTMENT_REPRESENTATIVE')}">
                    <div class="buttons-group">
                        <form action="${pageContext.request.contextPath}/ImportStudents" method="POST" enctype="multipart/form-data"
                              class="import-form">
                            <label for="excel-upload" class="action-btn">
                                <div class="action-btn-content">
                                    <svg xmlns="http://www.w3.org/2000/svg" width="20" height="20" viewBox="0 0 24 24" fill="none"
                                         stroke="currentColor" stroke-width="2">
                                        <path d="M21 15v4a2 2 0 0 1-2 2H5a2 2 0 0 1-2-2v-4"></path>
                                        <polyline points="17 8 12 3 7 8"></polyline>
                                        <line x1="12" y1="3" x2="12" y2="15"></line>
                                    </svg>
                                    <span>Import Students</span>
                                </div>
                            </label>
                            <input type="file" id="excel-upload" name="excelFile" accept=".xlsx, .xls"
                                   onchange="this.form.submit()" style="display: none;">
                        </form>
                        <a href="${pageContext.request.contextPath}/ExportStudentsGrades" class="action-btn">
                            <div class="action-btn-content">
                                <svg xmlns="http://www.w3.org/2000/svg" width="20" height="20" viewBox="0 0 24 24" fill="none"
                                     stroke="currentColor" stroke-width="2">
                                    <path d="M21 15v4a2 2 0 0 1-2 2H5a2 2 0 0 1-2-2v-4"></path>
                                    <polyline points="7 10 12 15 17 10"></polyline>
                                    <line x1="12" y1="15" x2="12" y2="3"></line>
                                </svg>
                                <span>Export Grades</span>
                            </div>
                        </a>
                    </div>
                </c:if>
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
        </form>

        <t:paginationButtons currentPage="${currentPage}" totalPages="${totalPages}"/>

    </div>


</t:pageTemplateWithMenu>