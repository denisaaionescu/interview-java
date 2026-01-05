<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@taglib prefix="t" tagdir="/WEB-INF/tags" %>
<%@taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>

<t:pageTemplateWithMenu pageTitle="Students">
    <link rel="stylesheet" type="text/css" href="${pageContext.request.contextPath}/css/students.css"/>

    <div class="table-wrapper">
        <div class="table-header">
            <div class="header-item">Full Name</div>
            <div class="header-item">Email Address</div>
            <div class="header-item">Major</div>
        </div>

        <div class="table-body">
            <c:forEach var="student" items="${students}">
                <div class="table-row">
                    <div class="student-name">
                        <a href="${pageContext.request.contextPath}/Profile?id=${student.id}">
                            ${student.firstname} ${student.lastname}
                        </a>
                    </div>
                    <div class="student-email">${student.email}</div>
                    <div class="student-major">${student.major}</div>
                </div>
            </c:forEach>
        </div>
    </div>
</t:pageTemplateWithMenu>