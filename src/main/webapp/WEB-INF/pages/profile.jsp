<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@taglib prefix="t" tagdir="/WEB-INF/tags" %>
<%@taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt" %>

<t:pageTemplateWithMenu cssFilename="profile">
    <link rel="stylesheet" type="text/css" href="${pageContext.request.contextPath}/css/profile.css"/>

    <div class="container">
        <c:choose>
<%--            TODO: --%>
            <c:when test="${isStudent}">
                <div class="profile-header profile-header-student">
                    <form action="${pageContext.request.contextPath}/Profile" method="post" enctype="multipart/form-data" class="profile-photo-form" id="photoForm">
                        <label class="profile-photo" for="photoInput">
                            <c:if test="${student.profilePicture != null}">
                                <img src="UserPhoto?id=${student.profilePicture.id}" alt="Profile Photo">
                            </c:if>
                            <span class="photo-overlay">+</span>
                        </label>
                        <input type="file" name="photo" accept=".jpg,.jpeg" class="photo-input" id="photoInput" onchange="document.getElementById('photoForm').submit();">
                    </form>
                    <div class="den">
                    <div class="profile-info">
                        <h1 class="profile-title">${student.firstName} ${student.lastName}</h1>
                        <div class="profile-subtitle">${student.email}</div>
                    </div>
                        <c:if test="${pageContext.request.isUserInRole('ADMIN')|| pageContext.request.isUserInRole('DEPARTMENT_REPRESENTITIVE')}">
                            <t:button type="delete" text="Delete" link="Students"/>
                        </c:if>
                    </div>
                </div>
            </c:when>
            <c:otherwise>
                <div class="profile-header profile-header-company">
                    <div class="profile-header-left">
                        <div class="title-button">
                            <h1 class="profile-title">${user.firstNname} ${user.lastName}</h1>
                            <div class="profile-actions">
                                <c:if test="${(pageContext.request.isUserInRole('ADMIN') || pageContext.request.isUserInRole('DEPARTMENT_REPRESENTATIVE')) && profile.user.status == 'PENDING'}">
                                    <form method="POST" action="${pageContext.request.contextPath}/Profile" style="display: inline;">
                                        <input type="hidden" name="action" value="approve">
                                        <input type="hidden" name="userId" value="${user.id}">
                                        <button type="submit" class="default-btn accept">Accept</button>
                                    </form>
                                    <form method="POST" action="${pageContext.request.contextPath}/Profile" style="display: inline;">
                                        <input type="hidden" name="action" value="reject">
                                        <input type="hidden" name="userId" value="${user.id}">
                                        <button type="submit" class="default-btn reject">Reject</button>
                                    </form>
                                </c:if>
                                <c:if test="${pageContext.request.isUserInRole('COMPANY_REPRESENTATIVE') || pageContext.request.isUserInRole('ADMIN')|| pageContext.request.isUserInRole('DEPARTMENT_REPRESENTITIVE')}">
                                    <t:button type="delete" text="Delete" link="Companies"/>
                                    <t:button text="Edit profile" link="EditCompanyProfile" type="edit"/>
                                </c:if>
                            </div>
                        </div>
                        <div class="profile-subtitle">${user.companyProfile.domain}</div>
                    </div>
                </div>
            </c:otherwise>
        </c:choose>

        <div class="content-grid">
            <div class="main-content">
                <c:choose>
                    <c:when test="${isStudent}">
                        <div class="content-section">
                            <h2 class="section-title">About</h2>
                            <form action="${pageContext.request.contextPath}/Profile" method="post" class="inline-form">
                                <textarea name="description" class="description-input" placeholder="Tell us about yourself, your skills, and what you're looking for...">${profile.student.description}</textarea>
                                <button type="submit" class="save-btn">Save</button>
                            </form>
                        </div>

                        <div class="content-section">
                            <h2 class="section-title">Applications</h2>
                            <div class="section-content">
                                <c:choose>
                                    <c:when test="${empty student.applications}">
                                        <p class="no-items">No applications yet.</p>
                                    </c:when>
                                    <c:otherwise>
                                        <div class="items-list">
                                            <c:forEach var="app" items="${student.applications}">
                                                <div class="item-card">
                                                    <div class="item-header">
                                                        <div class="item-title">${app.positionTitle}</div>
                                                        <span class="status-badge status-${app.status}">${app.status}</span>
                                                    </div>
                                                    <div class="item-meta">
                                                        <span class="item-company">${app.companyName}</span>

                                                        <span class="item-date">
                                                            Applied: <fmt:formatDate value="${app.applicationDate}" pattern="dd MMM yyyy"/>
                                                        </span>
                                                    </div>
                                                    <a href="ViewApplication?id=${app.id}" class="view-item-btn">
                                                        View Application
                                                    </a>
                                                </div>
                                            </c:forEach>
                                        </div>
                                    </c:otherwise>
                                </c:choose>
                            </div>
                        </div>
                    </c:when>
                    <c:otherwise>
                        <c:if test="${not empty user.company.description}">
                            <div class="content-section">
                                <h2 class="section-title">About</h2>
                                <div class="section-content">
                                    <p>${user.company.description}</p>
                                </div>
                            </div>
                        </c:if>

                        <div class="content-section">
                            <h2 class="section-title">Posted Positions</h2>
                            <div class="section-content">
                                <c:choose>
                                    <c:when test="${empty user.positions}">
                                        <p class="no-items">No positions posted yet.</p>
                                    </c:when>
                                    <c:otherwise>
                                        <div class="items-list">
                                            <c:forEach var="position" items="${user.positions}">
                                                <div class="item-card">
                                                    <div class="item-header">
                                                        <a href="ViewInternship?id=${position.id}" class="item-title">
                                                                ${position.title}
                                                        </a>
                                                        <span class="status-badge status-${position.status}">
                                                                ${position.status}
                                                        </span>
                                                    </div>
                                                    <div class="item-meta">
                                                        <span class="item-deadline">
                                                            Deadline: <fmt:formatDate value="${position.applicationDeadline}" pattern="dd MMM yyyy"/>
                                                        </span>
                                                    </div>
                                                    <a href="ViewInternship?id=${position.id}" class="view-item-btn">
                                                        View Position
                                                    </a>
                                                </div>
                                            </c:forEach>
                                        </div>
                                    </c:otherwise>
                                </c:choose>
                            </div>
                        </div>
                    </c:otherwise>
                </c:choose>
            </div>

            <aside class="sidebar">
                <c:choose>
                    <c:when test="${isStudent}">
                        <div class="sidebar-card">
                            <h3 class="sidebar-title">Student Details</h3>

                            <div class="detail-item">
                                <span class="detail-label">Year</span>
                                <span class="detail-value">${profilestudent.year}</span>
                            </div>

                            <div class="detail-item">
                                <span class="detail-label">Major</span>
                                <span class="detail-value">${student.major}</span>
                            </div>

                            <div class="detail-item">
                                <span class="detail-label">CV</span>
                                <c:if test="${student.cv != null}">
                                    <span class="detail-value">
                                        <a href="ViewCv?id=${student.cv.id}" class="file-link" target="_blank">
                                                ${student.cv.fileName}
                                        </a>
                                    </span>
                                </c:if>
                                <form action="${pageContext.request.contextPath}/Profile" method="post" enctype="multipart/form-data" class="cv-upload-form">
                                    <input type="file" name="cvFile" accept=".pdf,.doc,.docx" class="cv-file-input">
                                    <button type="submit" class="save-btn">Upload</button>
                                </form>
                            </div>

                            <div class="detail-item">
                                <span class="detail-label">Total Applications</span>
                                <span class="detail-value">${student.applications.size()}</span>
                            </div>
                        </div>
                    </c:when>
                    <c:otherwise>
                        <div class="sidebar-card">
                            <h3 class="sidebar-title">Company Details</h3>

                            <div class="detail-item">
                                <span class="detail-label">Company Name</span>
                                <span class="detail-value">${user.company.name}</span>
                            </div>

                            <div class="detail-item">
                                <span class="detail-label">Domain</span>
                                <span class="detail-value">${user.company.domain}</span>
                            </div>

                            <div class="detail-item">
                                <span class="detail-label">Website</span>
                                <span class="detail-value">
                                    <a href="http://${user.company.website}" target="_blank" class="website-link">
                                            ${user.company.website}
                                    </a>
                                </span>
                            </div>

                            <div class="detail-item">
                                <span class="detail-label">Contact Person</span>
                                <span class="detail-value">${user.firstName} ${user.lastName}</span>
                            </div>

                            <div class="detail-item">
                                <span class="detail-label">Email</span>
                                <span class="detail-value">
                                    <a href="mailto:${user.email}" class="email-link">
                                            ${user.email}
                                    </a>
                                </span>
                            </div>

                            <div class="detail-item">
                                <span class="detail-label">Status</span>
                                <span class="detail-value status-badge status-${user.status}">
                                        ${user.status}
                                </span>
                            </div>

                            <div class="detail-item">
                                <span class="detail-label">Posted Positions</span>
                                <span class="detail-value">${user.positions.size()}</span>
                            </div>
                        </div>
                    </c:otherwise>
                </c:choose>
            </aside>
        </div>
    </div>
</t:pageTemplateWithMenu>