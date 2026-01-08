<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@taglib prefix="t" tagdir="/WEB-INF/tags" %>
<%@taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt" %>

<t:pageTemplateWithMenu cssFilename="profile">
    <link rel="stylesheet" type="text/css" href="${pageContext.request.contextPath}/css/profile.css"/>

    <div class="container">
        <c:choose>
            <c:when test="${profile.student != null}">
                <div class="profile-header">
                    <h1 class="profile-title">${profile.user.firstname} ${profile.user.lastname}</h1>
                    <div class="profile-subtitle">${profile.user.email}</div>
                </div>
            </c:when>
            <c:otherwise>
                <div class="profile-header">
                    <h1 class="profile-title">${profile.user.companyProfile.name}</h1>
                    <div class="profile-subtitle">${profile.user.companyProfile.domain}</div>
                </div>
            </c:otherwise>
        </c:choose>

        <div class="content-grid">
            <div class="main-content">
                <c:choose>
                    <c:when test="${profile.student != null}">
                        <c:if test="${not empty profile.student.description}">
                            <div class="content-section">
                                <h2 class="section-title">About</h2>
                                <div class="section-content">
                                    <p>${profile.student.description}</p>
                                </div>
                            </div>
                        </c:if>

                        <div class="content-section">
                            <h2 class="section-title">Applications</h2>
                            <div class="section-content">
                                <c:choose>
                                    <c:when test="${empty profile.student.applications}">
                                        <p class="no-items">No applications yet.</p>
                                    </c:when>
                                    <c:otherwise>
                                        <div class="items-list">
                                            <c:forEach var="app" items="${profile.student.applications}">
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
                        <div class="content-section">
                            <h2 class="section-title">About</h2>
                            <div class="section-content">
                                <p><strong>Company:</strong> ${profile.user.companyProfile.name}</p>
                                <p><strong>Domain:</strong> ${profile.user.companyProfile.domain}</p>
                                <p><strong>Website:</strong>
                                    <a href="http://${profile.user.companyProfile.website}" target="_blank" class="website-link">
                                            ${profile.user.companyProfile.website}
                                    </a>
                                </p>
                                <p><strong>Contact:</strong> ${profile.user.firstname} ${profile.user.lastname}</p>
                                <p><strong>Email:</strong>
                                    <a href="mailto:${profile.user.email}" class="email-link">
                                            ${profile.user.email}
                                    </a>
                                </p>
                            </div>
                        </div>

                        <div class="content-section">
                            <h2 class="section-title">Posted Positions</h2>
                            <div class="section-content">
                                <c:choose>
                                    <c:when test="${empty profile.positions}">
                                        <p class="no-items">No positions posted yet.</p>
                                    </c:when>
                                    <c:otherwise>
                                        <div class="items-list">
                                            <c:forEach var="position" items="${profile.positions}">
                                                <div class="item-card">
                                                    <div class="item-header">
                                                        <a href="ViewInternship?id=${position.id}" class="item-title">
                                                                ${position.title}
                                                        </a>
                                                        <span class="status-badge status-${position.status}">${position.status}</span>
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
                    <c:when test="${profile.student != null}">
                        <div class="sidebar-card">
                            <h3 class="sidebar-title">Student Details</h3>

                            <div class="detail-item">
                                <span class="detail-label">Year</span>
                                <span class="detail-value">${profile.student.year}</span>
                            </div>

                            <div class="detail-item">
                                <span class="detail-label">Specialization</span>
                                <span class="detail-value">${profile.student.specialization}</span>
                            </div>

                            <c:if test="${profile.student.file != null}">
                                <div class="detail-item">
                                    <span class="detail-label">CV</span>
                                    <span class="detail-value">
                                        <a href="DownloadFile?id=${profile.student.file.id}" class="file-link">
                                                ${profile.student.file.filename}
                                        </a>
                                    </span>
                                </div>
                            </c:if>

                            <div class="detail-item">
                                <span class="detail-label">Status</span>
                                <span class="detail-value status-badge status-${profile.user.status}">
                                        ${profile.user.status}
                                </span>
                            </div>

                            <div class="detail-item">
                                <span class="detail-label">Total Applications</span>
                                <span class="detail-value">${profile.student.applications.size()}</span>
                            </div>
                        </div>
                    </c:when>
                    <c:otherwise>
                        <div class="sidebar-card">
                            <h3 class="sidebar-title">Company Details</h3>

                            <div class="detail-item">
                                <span class="detail-label">Company Name</span>
                                <span class="detail-value">${profile.user.companyProfile.name}</span>
                            </div>

                            <div class="detail-item">
                                <span class="detail-label">Domain</span>
                                <span class="detail-value">${profile.user.companyProfile.domain}</span>
                            </div>

                            <div class="detail-item">
                                <span class="detail-label">Website</span>
                                <span class="detail-value">
                                    <a href="http://${profile.user.companyProfile.website}" target="_blank" class="website-link">
                                            ${profile.user.companyProfile.website}
                                    </a>
                                </span>
                            </div>

                            <div class="detail-item">
                                <span class="detail-label">Contact Person</span>
                                <span class="detail-value">${profile.user.firstname} ${profile.user.lastname}</span>
                            </div>

                            <div class="detail-item">
                                <span class="detail-label">Email</span>
                                <span class="detail-value">
                                    <a href="mailto:${profile.user.email}" class="email-link">
                                            ${profile.user.email}
                                    </a>
                                </span>
                            </div>

                            <div class="detail-item">
                                <span class="detail-label">Status</span>
                                <span class="detail-value status-badge status-${profile.user.status}">
                                        ${profile.user.status}
                                </span>
                            </div>

                            <div class="detail-item">
                                <span class="detail-label">Posted Positions</span>
                                <span class="detail-value">${profile.positions.size()}</span>
                            </div>
                        </div>
                    </c:otherwise>
                </c:choose>
            </aside>
        </div>
    </div>
</t:pageTemplateWithMenu>