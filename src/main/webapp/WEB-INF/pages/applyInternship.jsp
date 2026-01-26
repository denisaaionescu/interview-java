<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@taglib prefix="t" tagdir="/WEB-INF/tags" %>
<%@taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>

<t:pageTemplateWithMenu cssFilename="applyInternship">

    <div class="form-wrapper">
        <div class="form-header">
            <h2>Apply for Internship</h2>
            <p>Review your information and submit your application.</p>
        </div>

        <form action="${pageContext.request.contextPath}/ApplyInternship" method="POST" enctype="multipart/form-data" class="styled-form">
            <input type="hidden" name="internshipId" value="${internshipId}">
            <input type="hidden" name="studentId" value="${student.id}">

            <div class="form-row">
                <div class="form-group">
                    <label for="name">Full Name</label>
                    <input type="text" id="name" name="name" value="${student.firstName} ${student.lastName}" readonly class="readonly-field">
                </div>
                <div class="form-group">
                    <label for="email">Email</label>
                    <input type="email" id="email" name="email" value="${student.email}" readonly class="readonly-field">
                </div>
            </div>

            <div class="form-row">
                <div class="form-group">
                    <label for="specialization">Major</label>
                    <input type="text" id="specialization" name="specialization" value="${student.major}" readonly class="readonly-field">
                </div>
                <div class="form-group">
                    <label for="year">Year</label>
                    <input type="text" id="year" name="year" value="${student.year}" readonly class="readonly-field">
                </div>
            </div>

            <div class="form-group">
                <label for="messageContent">About Me</label>
                <textarea id="messageContent" name="messageContent" rows="4" placeholder="Tell us about yourself, your skills and why you're interested in this position..." style="resize: none;">${student.description}</textarea>
            </div>

            <div class="form-group">
                <label for="cvFile">CV / Resume</label>
                <c:if test="${not empty student.cv}">
                    <div class="current-file">
                        <span class="file-icon">📄</span>
                        <span class="file-name">${student.cv.fileName}</span>
                    </div>
                </c:if>
                <input type="file" id="cvFile" name="cvFile" accept=".pdf,.doc,.docx" class="file-input">
                <span class="file-hint">Upload a new CV to replace the existing one (PDF, DOC, DOCX)</span>
            </div>

            <div class="form-actions">
                <t:button text="Cancel" href="ViewInternship?id=${internshipId}"/>
                <t:button text="Submit Application"/>
            </div>
        </form>
    </div>
</t:pageTemplateWithMenu>