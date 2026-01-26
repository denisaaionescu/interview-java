<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@taglib prefix="t" tagdir="/WEB-INF/tags" %>
<%@taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>

<t:pageTemplateWithMenu cssFilename="editStudentProfile">

    <div class="form-wrapper">

        <form action="${pageContext.request.contextPath}/EditStudentProfile" method="POST" enctype="multipart/form-data" class="styled-form">

            <input type="hidden" name="studentId" value="${student.id}">

            <div class="profile-photo-container">
                <div class="profile-photo-form">
                    <label class="profile-photo" for="photoInput">
                        <c:choose>
                            <c:when test="${student.profilePicture != null}">
                                <img src="${pageContext.request.contextPath}/UserPhoto?id=${student.profilePicture.id}" alt="Profile Photo">
                            </c:when>
                            <c:otherwise>
                                <div class="profile-photo-placeholder">
                                    <i class="fas fa-user"></i>
                                </div>
                            </c:otherwise>
                        </c:choose>

                        <span class="photo-overlay">+</span>
                    </label>

                    <input type="file" name="photo" accept=".jpg,.jpeg,.png" class="photo-input" id="photoInput">
                </div>
            </div>

            <div class="form-header">
                <h2>Edit Student Profile</h2>
                <p>Update your personal details and CV.</p>
            </div>

            <div class="form-row">
                <div class="form-group">
                    <label for="firstName">First Name</label>
                    <input type="text" id="firstName" name="firstName" value="${student.firstName}"
                        ${!canEditFull ? 'readonly' : ''} required>
                </div>
                <div class="form-group">
                    <label for="lastName">Last Name</label>
                    <input type="text" id="lastName" name="lastName" value="${student.lastName}"
                        ${!canEditFull ? 'readonly' : ''} required>
                </div>
            </div>

            <div class="form-row">
                <div class="form-group">
                    <label for="email">Email Address</label>
                    <input type="email" id="email" name="email" value="${student.email}"
                        ${!canEditFull ? 'readonly' : ''} required>
                </div>

                <c:if test="${canEditFull}">
                    <div class="form-group">
                        <label for="password">Password</label>
                        <input type="password" id="password" name="password" placeholder="Leave empty to keep current">
                    </div>
                </c:if>
            </div>

            <div class="form-row">
                <div class="form-group">
                    <label for="major">Major / Specialization</label>
                    <input type="text" id="major" name="major" value="${student.major}" placeholder="e.g. Computer Science"
                        ${!canEditFull ? 'readonly' : ''} required>
                </div>
                <div class="form-group">
                    <label for="year">Year of Study</label>
                    <input type="number" id="year" name="year" value="${student.year}" min="1" max="6"
                        ${!canEditFull ? 'readonly' : ''} required>
                </div>
            </div>

            <div class="form-group">
                <label for="description">Description</label>
                <textarea id="description" name="description" rows="4" placeholder="Tell us about yourself..." style="resize: none;">${student.description}</textarea>
            </div>

            <div class="form-group">
                <label for="cv">Curriculum Vitae (PDF)</label>
                <div class="file-upload-wrapper">
                    <input type="file" id="cv" name="cv" accept=".pdf,.doc,.docx" style="padding: 10px; background-color: #1a1a1a; border: 1px dashed #444; width: 100%; box-sizing: border-box;">
                </div>

                <c:if test="${student.cv != null}">
                    <span class="cv-current-status">
                        Current CV: ${student.cv.fileName} (Uploaded)
                    </span>
                </c:if>
                <p style="font-size: 0.8rem; color: #666; margin-top: 5px;">Upload a new file to replace the existing one.</p>
            </div>

            <div class="form-actions">
                <t:button text="Cancel" href="Profile?id=${student.id}"/>
                <t:button text="Save Changes"/>
            </div>
        </form>
    </div>
<script src="${pageContext.request.contextPath}/scripts/editStudentProfile.js"></script>
</t:pageTemplateWithMenu>