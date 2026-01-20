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
                <form method="POST" action="${pageContext.request.contextPath}/ViewStudents" class="delete-form">
                    <input type="hidden" name="action" value="deleteAll">
                    <t:button text="Delete All Students" icon="minus"/>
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
<%--                            TODO: change with t:button--%>
                            <label for="excel-upload" class="default-btn">
                                <svg xmlns="http://www.w3.org/2000/svg" width="20" height="20" viewBox="0 0 24 24" fill="none"
                                     stroke="currentColor" stroke-width="2">
                                    <path d="M21 15v4a2 2 0 0 1-2 2H5a2 2 0 0 1-2-2v-4"></path>
                                    <polyline points="7 10 12 15 17 10"></polyline>
                                    <line x1="12" y1="15" x2="12" y2="3"></line>
                                </svg>
                                Import Students
                            </label>
                            <input type="file" id="excel-upload" name="excelFile" accept=".xlsx, .xls"
                                   onchange="this.form.submit()" style="display: none;">
                        </form>
                        <t:button text="Export Grades" icon="export" href="ExportStudentsGrades"/>
                    </div>
                </c:if>
            </div>
        </div>


        <form method="POST" action="${pageContext.request.contextPath}/ViewStudents">
            <div class="table-header">
                <div class="header-item">Full Name</div>
                <div class="header-item">Email Address</div>
                <div class="header-item">Major</div>
                <div class="header-item">Internship Status</div>
            </div>

            <div class="table-body">
                <c:forEach var="student" items="${studentListView.students}">
                    <div class="table-row" data-status="${student.hasInternship}">
                        <div class="student-name">
                            <a href="${pageContext.request.contextPath}/Profile?id=${student.id}">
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

        <t:paginationButtons currentPage="${studentListViewcurrentPage}" totalPages="${studentListViewtotalPages}"/>

    </div>


</t:pageTemplateWithMenu>