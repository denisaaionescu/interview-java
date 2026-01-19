<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@taglib prefix="t" tagdir="/WEB-INF/tags" %>
<%@taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt" %>

<t:pageTemplateWithMenu cssFilename="profile">
    <link rel="stylesheet" type="text/css" href="${pageContext.request.contextPath}/css/profile.css"/>

    <div class="container">
        <c:choose>
            <c:when test="${profileDto.studentProfile != null}">
                <div class="profile-header profile-header-student">
                    <form action="${pageContext.request.contextPath}/Profile" method="post" enctype="multipart/form-data" class="profile-photo-form" id="photoForm">
                        <label class="profile-photo" for="photoInput">
                            <c:if test="${profileDto.studentProfile.profilePicture != null}">
                                <img src="UserPhoto?id=${profileDto.studentProfile.profilePicture.id}" alt="Profile Photo">
                            </c:if>
                            <span class="photo-overlay">+</span>
                        </label>
                        <input type="file" name="photo" accept=".jpg,.jpeg" class="photo-input" id="photoInput" onchange="document.getElementById('photoForm').submit();">
                    </form>
                    <div class="den">
                        <div class="profile-info">
                            <h1 class="profile-title">${profileDto.userProfile.firstName} ${profileDto.userProfile.lastName}</h1>
                            <div class="profile-subtitle">${profileDto.userProfile.email}</div>
                        </div>
                        <c:if test="${pageContext.request.isUserInRole('ADMIN')|| pageContext.request.isUserInRole('DEPARTMENT_REPRESENTATIVE')}">
                            <t:button text="Delete" cssClass="default-btn delete" href="Students"/>
                        </c:if>
                    </div>
                </div>
            </c:when>
            <c:otherwise>
                <div class="profile-header profile-header-company">
                    <div class="profile-header-left">
                        <div class="title-button">
                            <h1 class="profile-title">${profileDto.userProfile.companyProfile.name}</h1>
                            <div class="profile-actions">
                                <c:if test="${(pageContext.request.isUserInRole('ADMIN') || pageContext.request.isUserInRole('DEPARTMENT_REPRESENTATIVE')) && profileDto.userProfile.status == 'PENDING'}">
                                    <form method="POST" action="${pageContext.request.contextPath}/Profile" style="display: inline;">
                                        <input type="hidden" name="userId" value="${profileDto.userProfile.id}">
                                        <t:button text="Accept" cssClass="default-btn accept" action="approve"/>
                                    </form>
                                    <form method="POST" action="${pageContext.request.contextPath}/Profile" style="display: inline;">
                                        <input type="hidden" name="userId" value="${profileDto.userProfile.id}">
                                        <t:button text="Reject" cssClass="default-btn reject" action="reject"/>
                                    </form>
                                </c:if>
                                <c:if test="${pageContext.request.isUserInRole('COMPANY_REPRESENTATIVE') || pageContext.request.isUserInRole('ADMIN')|| pageContext.request.isUserInRole('DEPARTMENT_REPRESENTATIVE')}">
                                    <t:button text="Delete" cssClass="default-btn delete" href="Companies"/>
                                    <t:button text="Edit profile" cssClass="default-btn edit" href="EditCompanyProfile"/>
                                </c:if>
                            </div>
                        </div>
                        <div class="profile-subtitle">${profileDto.userProfile.companyProfile.domain}</div>
                    </div>
                </div>
            </c:otherwise>
        </c:choose>

        <div class="content-grid">
            <div class="main-content">
                <c:choose>
                    <c:when test="${profileDto.studentProfile != null}">
                        <div class="content-section">
                            <h2 class="section-title">About</h2>
                            <form action="${pageContext.request.contextPath}/Profile" method="post" class="inline-form">
                                <textarea name="description" class="description-input" placeholder="Tell us about yourself, your skills, and what you're looking for...">${profileDto.studentProfile.description}</textarea>
                                <t:button text="Save" cssClass="save-btn"/>
                            </form>
                        </div>

                        <div class="content-section">
                            <h2 class="section-title">Applications</h2>
                            <div class="section-content">
                                <c:choose>
                                    <c:when test="${empty profileDto.studentProfile.applications}">
                                        <p class="no-items">No applications yet.</p>
                                    </c:when>
                                    <c:otherwise>
                                        <div class="items-list">
                                            <c:forEach var="app" items="${profileDto.studentProfile.applications}">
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
                                                    <t:button text="View Application" cssClass="view-item-btn" href="ViewApplication?id=${app.applicationId}"/>
                                                </div>
                                            </c:forEach>
                                        </div>
                                    </c:otherwise>
                                </c:choose>
                            </div>
                        </div>
                    </c:when>
                    <c:otherwise>
                        <c:if test="${not empty profileDto.userProfile.companyProfile.description}">
                            <div class="content-section">
                                <h2 class="section-title">About</h2>
                                <div class="section-content">
                                    <p>${profileDto.userProfile.companyProfile.description}</p>
                                </div>
                            </div>
                        </c:if>

                        <div class="content-section">
                            <h2 class="section-title">Posted Positions</h2>
                            <div class="section-content">
                                <c:choose>
                                    <c:when test="${empty profileDto.userProfile.positions}">
                                        <p class="no-items">No positions posted yet.</p>
                                    </c:when>
                                    <c:otherwise>
                                        <div class="items-list">
                                            <c:forEach var="position" items="${profileDto.userProfile.positions}">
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
                                                    <t:button text="View Position" cssClass="view-item-btn" href="ViewInternship?id=${position.id}"/>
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
                    <c:when test="${profileDto.studentProfile != null}">
                        <div class="sidebar-card">
                            <h3 class="sidebar-title">Student Details</h3>

                            <div class="detail-item">
                                <span class="detail-label">Year</span>
                                <span class="detail-value">${profileDto.studentProfile.year}</span>
                            </div>

                            <div class="detail-item">
                                <span class="detail-label">Major</span>
                                <span class="detail-value">${profileDto.studentProfile.major}</span>
                            </div>

                            <div class="detail-item">
                                <span class="detail-label">CV</span>
                                <c:if test="${profileDto.studentProfile.cv != null}">
                                    <span class="detail-value">
                                        <a href="ViewCv?id=${profileDto.studentProfile.cv.id}" class="file-link" target="_blank">
                                                ${profileDto.studentProfile.cv.fileName}
                                        </a>
                                    </span>
                                </c:if>
                                <form action="${pageContext.request.contextPath}/Profile" method="post" enctype="multipart/form-data" class="cv-upload-form">
                                    <input type="file" name="cvFile" accept=".pdf,.doc,.docx" class="cv-file-input">
                                    <t:button text="Upload" cssClass="save-btn"/>
                                </form>
                            </div>

                            <div class="detail-item">
                                <span class="detail-label">Total Applications</span>
                                <span class="detail-value">${profileDto.studentProfile.applications.size()}</span>
                            </div>
                        </div>
                    </c:when>
                    <c:otherwise>
                        <div class="sidebar-card">
                            <h3 class="sidebar-title">Company Details</h3>

                            <div class="detail-item">
                                <span class="detail-label">Company Name</span>
                                <span class="detail-value">${profileDto.userProfile.companyProfile.name}</span>
                            </div>

                            <div class="detail-item">
                                <span class="detail-label">Domain</span>
                                <span class="detail-value">${profileDto.userProfile.companyProfile.domain}</span>
                            </div>

                            <div class="detail-item">
                                <span class="detail-label">Website</span>
                                <span class="detail-value">
                                    <a href="http://${profileDto.userProfile.companyProfile.website}" target="_blank" class="website-link">
                                            ${profileDto.userProfile.companyProfile.website}
                                    </a>
                                </span>
                            </div>

                            <div class="detail-item">
                                <span class="detail-label">Contact Person</span>
                                <span class="detail-value">${profileDto.userProfile.firstName} ${profileDto.userProfile.lastName}</span>
                            </div>

                            <div class="detail-item">
                                <span class="detail-label">Email</span>
                                <span class="detail-value">
                                    <a href="mailto:${profileDto.userProfile.email}" class="email-link">
                                            ${profileDto.userProfile.email}
                                    </a>
                                </span>
                            </div>

                            <div class="detail-item">
                                <span class="detail-label">Status</span>
                                <span class="detail-value status-badge status-${profileDto.userProfile.status}">
                                        ${profileDto.userProfile.status}
                                </span>
                            </div>

                            <div class="detail-item">
                                <span class="detail-label">Posted Positions</span>
                                <span class="detail-value">${profileDto.userProfile.positions.size()}</span>
                            </div>
                        </div>
                    </c:otherwise>
                </c:choose>
            </aside>
        </div>
    </div>
</t:pageTemplateWithMenu>