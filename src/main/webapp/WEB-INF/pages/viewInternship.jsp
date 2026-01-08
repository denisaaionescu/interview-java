<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@taglib prefix="t" tagdir="/WEB-INF/tags" %>
<%@taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt" %>

<t:pageTemplateWithMenu pageTitle="${internship.internshipDetails.title}">
    <link rel="stylesheet" type="text/css" href="${pageContext.request.contextPath}/css/viewInternship.css"/>

    <div class="container">
        <div class="internship-header">
            <h1 class="internship-title">${internship.internshipDetails.title}</h1>
            <div class="company-name">at ${internship.companyRepresentative.companyProfile.name}</div>
        </div>

        <div class="content-grid">
            <div class="main-content">
                <div class="content-section">
                    <h2 class="section-title">Description</h2>
                    <div class="section-content">
                        <p>${internship.internshipDetails.description}</p>
                    </div>
                </div>

                <div class="content-section">
                    <h2 class="section-title">Requirements</h2>
                    <div class="section-content">
                        <p style="white-space: pre-line;">${internship.internshipDetails.requirements}</p>
                    </div>
                </div>

                <div class="content-section">
                    <h2 class="section-title">Applications</h2>
                    <div class="section-content">
                        <c:choose>
                            <c:when test="${empty internship.internshipDetails.applications}">
                                <p class="no-applications">No applications yet.</p>
                            </c:when>
                            <c:otherwise>
                                <div class="applications-list">
                                    <c:forEach var="app" items="${internship.internshipDetails.applications}">

                                        <div class="application-card">
                                            <div class="app-info-group">
                                                <span class="student-name-link">
                                                    ${app.fullName}
                                                </span>
                                                <div class="application-meta">
                                                    <span class="app-date">
                                                        Applied on <fmt:formatDate value="${app.applicationDate}" pattern="dd MMM yyyy"/>
                                                    </span>
                                                    <span style="color: rgba(255,255,255,0.2); margin: 0 5px;">|</span>
                                                    <span class="status-text status-${app.status}">
                                                            ${app.status}
                                                    </span>
                                                </div>
                                            </div>

                                            <a href="ViewApplication?id=${app.id}" class="view-app-btn">
                                                View Details
                                            </a>
                                        </div>

                                    </c:forEach>
                                </div>
                            </c:otherwise>
                        </c:choose>
                    </div>
                </div>
            </div>

            <aside class="sidebar">
                <div class="sidebar-card">
                    <h3 class="sidebar-title">Position Details</h3>

                    <div class="detail-item">
                        <span class="detail-label">Available Slots</span>
                        <span class="detail-value">${internship.internshipDetails.numberOfSlots}</span>
                    </div>

                    <div class="detail-item">
                        <span class="detail-label">Application Deadline</span>
                        <span class="detail-value">
                            <fmt:formatDate value="${internship.internshipDetails.applicationDeadline}" pattern="dd MMM yyyy"/>
                        </span>
                    </div>

                    <div class="detail-item">
                        <span class="detail-label">Company</span>
                        <span class="detail-value">${internship.companyRepresentative.companyProfile.name}</span>
                    </div>

                    <div class="detail-item">
                        <span class="detail-label">Domain</span>
                        <span class="detail-value">${internship.companyRepresentative.companyProfile.domain}</span>
                    </div>

                    <div class="detail-item">
                        <span class="detail-label">Website</span>
                        <span class="detail-value">
                            <a href="http://${internship.companyRepresentative.companyProfile.website}" target="_blank" class="website-link">
                                    ${internship.companyRepresentative.companyProfile.website}
                            </a>
                        </span>
                    </div>

                    <div class="detail-item">
                        <span class="detail-label">Contact Person</span>
                        <span class="detail-value">
                            ${internship.companyRepresentative.firstname} ${internship.companyRepresentative.lastname}
                        </span>
                    </div>

                    <div class="detail-item">
                        <span class="detail-label">Contact Email</span>
                        <span class="detail-value">
                            <a href="mailto:${internship.companyRepresentative.email}" class="email-link">
                                    ${internship.companyRepresentative.email}
                            </a>
                        </span>
                    </div>

                    <button class="apply-btn">Apply Now</button>
                </div>
            </aside>
        </div>
    </div>
</t:pageTemplateWithMenu>