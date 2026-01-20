<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@taglib prefix="t" tagdir="/WEB-INF/tags" %>
<%@taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>

<t:pageTemplateWithMenu cssFilename="editStudentProfile">

    <div class="form-wrapper">

        <div class="profile-photo-container">
            <form action="${pageContext.request.contextPath}/Profile" method="post"
                  enctype="multipart/form-data" class="profile-photo-form" id="photoForm">

                <label class="profile-photo" for="photoInput">
                    <c:choose>
                        <c:when test="${student.profilePicture != null}">
                            <img src="UserPhoto?id=${student.profilePicture.id}" alt="Profile Photo">
                        </c:when>
                        <c:otherwise>
                            <div class="profile-photo-placeholder">
                                <i class="fas fa-user"></i> </div>
                        </c:otherwise>
                    </c:choose>

                    <span class="photo-overlay">+</span>
                </label>

                <input type="file" name="photo" accept=".jpg,.jpeg,.png" class="photo-input" id="photoInput"
                       onchange="document.getElementById('photoForm').submit();">
            </form>
        </div>

        <div class="form-header">
            <h2>Edit Student Profile</h2>
            <p>Update your personal details and CV.</p>
        </div>

        <form action="${pageContext.request.contextPath}/EditStudentProfile" method="POST" enctype="multipart/form-data" class="styled-form">

            <input type="hidden" name="userId" value="${student.userId}">

            <div class="form-row">
                <div class="form-group">
                    <label for="firstName">First Name</label>
                    <input type="text" id="firstName" name="firstName" value="${student.firstName}" required>
                </div>
                <div class="form-group">
                    <label for="lastName">Last Name</label>
                    <input type="text" id="lastName" name="lastName" value="${student.lastName}" required>
                </div>
            </div>

            <div class="form-row">
                <div class="form-group">
                    <label for="email">Email Address</label>
                    <input type="email" id="email" name="email" value="${student.email}" required>
                </div>
                <div class="form-group">
                    <label for="password">Password</label>
                    <input type="password" id="password" name="password" value="${student.password}" required>
                </div>
            </div>

            <div class="form-row">
                <div class="form-group">
                    <label for="major">Major / Specialization</label>
                    <input type="text" id="major" name="major" value="${student.major}" placeholder="e.g. Computer Science" required>
                </div>
                <div class="form-group">
                    <label for="year">Year of Study</label>
                    <input type="number" id="year" name="year" value="${student.year}" min="1" max="6" required>
                </div>
            </div>

            <div class="form-group">
                <label for="cv">Curriculum Vitae (PDF)</label>
                <input type="file" id="cv" name="cv" accept=".pdf,.doc,.docx" style="padding: 10px; background-color: #1a1a1a; border: 1px dashed #444;">

                <c:if test="${student.cv != null}">
                    <span class="cv-current-status">
                        Current CV: ${student.cv.fileName} (Uploaded)
                    </span>
                </c:if>
                <p style="font-size: 0.8rem; color: #666; margin-top: 5px;">Upload a new file to replace the existing one.</p>
            </div>

            <div class="form-actions">
                <t:button text="Cancel" cssClass="cancel-btn" href="Profile?id=${student.userId}"/>
                <t:button text="Save Changes" cssClass="submit-btn"/>
            </div>
        </form>
    </div>
</t:pageTemplateWithMenu>