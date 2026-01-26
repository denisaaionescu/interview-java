<%@page contentType="text/html" pageEncoding="UTF-8" %>
<%@taglib prefix="t" tagdir="/WEB-INF/tags" %>
<%@taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>

<t:pageTemplateWithMenu cssFilename="students">
    <script src="${pageContext.request.contextPath}/scripts/students.js"></script>

    <div class="table-wrapper">
        <div class="actions-container">
            <t:searchBox placeholder="Search students by name or major..." searchValue="${param.searchValue}"/>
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
                    <button type="button"
                            class="filter-btn ${empty param.internshipStatus ? 'active' : ''}"
                            onclick="applyFilter('all')">All
                    </button>
                    <button type="button"
                            class="filter-btn ${param.internshipStatus == 'assigned' ? 'active' : ''}"
                            onclick="applyFilter('assigned')">Assigned
                    </button>
                    <button type="button"
                            class="filter-btn ${param.internshipStatus == 'unassigned' ? 'active' : ''}"
                            onclick="applyFilter('unassigned')">Unassigned
                    </button>
                </div>
                <c:if test="${pageContext.request.isUserInRole('ADMIN') || pageContext.request.isUserInRole('DEPARTMENT_REPRESENTATIVE')}">
                    <div class="buttons-group">
                        <form action="${pageContext.request.contextPath}/ImportStudents" method="POST"
                              enctype="multipart/form-data"
                              class="import-form">
                            <t:button text="Import Students" icon="import" targetId="excel-upload"/>
                            <input type="file" id="excel-upload" name="excelFile" accept=".xlsx, .xls"
                                   onchange="this.form.submit()" style="display: none;">
                        </form>
                        <a href="${pageContext.request.contextPath}/ExportStudentsGrades" class="default-btn"
                           onclick="Swal.fire({title:'Info', text:'Exporting grades...', icon:'info', timer:2000, showConfirmButton:false, customClass:{popup:'glass-popup',title:'glass-title',htmlContainer:'glass-text'}, buttonsStyling:false, background:'transparent', backdrop:'rgba(0,0,0,0.6)'});">
                            <img src="${pageContext.request.contextPath}/assets/export.png" alt="" class="icon"> Export Grades
                        </a>
                    </div>
                </c:if>
            </div>
        </div>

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

        <t:paginationButtons currentPage="${studentListView.pagination.currentPage}"
                             totalPages="${studentListView.pagination.totalPages}"/>

    </div>


</t:pageTemplateWithMenu>