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
                    <t:button text="Delete All Students" cssClass="delete-btn" icon="delete" action="deleteAll"/>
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
                            <t:button text="Import Students" cssClass="action-btn" icon="import" forId="excel-upload"/>
                            <input type="file" id="excel-upload" name="excelFile" accept=".xlsx, .xls"
                                   onchange="this.form.submit()" style="display: none;">
                        </form>
                        <t:button text="Export Grades" cssClass="action-btn" icon="export" href="ExportStudentsGrades"/>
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

        <t:paginationButtons currentPage="${studentListView.currentPage}" totalPages="${studentListView.totalPages}"/>

    </div>


</t:pageTemplateWithMenu>