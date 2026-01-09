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

            <div class="form-row">
                <div class="form-group">
                    <label for="name">Full Name</label>
                    <input type="text" id="name" name="name" value="${user.firstname} ${user.lastname}" readonly class="readonly-field">
                </div>
                <div class="form-group">
                    <label for="email">Email</label>
                    <input type="email" id="email" name="email" value="${user.email}" readonly class="readonly-field">
                </div>
            </div>

            <div class="form-row">
                <div class="form-group">
                    <label for="specialization">Major</label>
                    <input type="text" id="specialization" name="specialization" value="${student.specialization}" readonly class="readonly-field">
                </div>
                <div class="form-group">
                    <label for="year">Year</label>
                    <input type="text" id="year" name="year" value="${student.year}" readonly class="readonly-field">
                </div>
            </div>

            <div class="form-group">
                <label for="description">About Me</label>
                <textarea id="description" name="description" rows="4" placeholder="Tell us about yourself, your skills and why you're interested in this position...">${student.description}</textarea>
            </div>

            <div class="form-group">
                <label for="cvFile">CV / Resume</label>
                <c:if test="${not empty student.file}">
                    <div class="current-file">
                        <span class="file-icon">📄</span>
                        <span class="file-name">${student.file.filename}</span>
                        <span class="file-status">(Current)</span>
                    </div>
                </c:if>
                <input type="file" id="cvFile" name="cvFile" accept=".pdf,.doc,.docx" class="file-input">
                <span class="file-hint">Upload a new CV to replace the existing one (PDF, DOC, DOCX)</span>
            </div>

            <div class="form-actions">
                <a href="${pageContext.request.contextPath}/ViewInternship?id=${internshipId}" class="cancel-btn">Cancel</a>
                <button type="submit" class="submit-btn">Submit Application</button>
            </div>
        </form>
    </div>
</t:pageTemplateWithMenu>