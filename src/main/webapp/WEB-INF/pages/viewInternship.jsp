<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@taglib prefix="t" tagdir="/WEB-INF/tags" %>
<%@taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt" %>
<jsp:useBean id="now" class="java.util.Date"/>

<t:pageTemplateWithMenu cssFilename="viewInternship">

    <div class="container">
        <div class="internship-header">
            <div class="title-buttons-container">
                <h1 class="internship-title">${internship.positionTitle}</h1>
                <c:if test="${pageContext.request.isUserInRole('ADMIN') || pageContext.request.isUserInRole('DEPARTMENT_REPRESENTATIVE')}">
                    <div class="accept-delete">
                        <c:if test="${internship.positionStatus == 'PENDING'}">
                            <form method="POST" action="${pageContext.request.contextPath}/ViewInternship" style="display: inline;">
                                <input type="hidden" name="action" value="approve">
                                <input type="hidden" name="positionId" value="${internship.positionId}">
                                <button type="submit" class="default-btn accept">Accept Position</button>
                            </form>
                            <form method="POST" action="${pageContext.request.contextPath}/ViewInternship" style="display: inline;">
                                <input type="hidden" name="action" value="reject">
                                <input type="hidden" name="positionId" value="${internship.positionId}">
                                <button type="submit" class="default-btn reject">Reject Position</button>
                            </form>
                        </c:if>
                        <c:if test="${internship.positionStatus == 'APPROVED' || internship.positionStatus == 'REJECTED'}">
                            <form method="POST" action="${pageContext.request.contextPath}/ViewInternship" style="display: inline;">
                                <input type="hidden" name="action" value="delete">
                                <input type="hidden" name="positionId" value="${internship.positionId}">
                                <button type="submit" class="default-btn delete">Delete Position</button>
                            </form>                        </c:if>
                    </div>
                </c:if>
            </div>
            <div class="company-name">
                at ${internship.companyName}
                <span class="position-status status-${internship.positionStatus}">${internship.positionStatus}</span>
            </div>
        </div>

        <div class="content-grid">
            <div class="main-content">
                <div class="content-section">
                    <h2 class="section-title">Description</h2>
                    <div class="section-content">
                        <p>${internship.positionDescription}</p>
                    </div>
                </div>

                <div class="content-section">
                    <h2 class="section-title">Requirements</h2>
                    <div class="section-content">
                        <p style="white-space: pre-line;">${internship.positionRequirements}</p>
                    </div>
                </div>

                <div class="content-section">
                    <h2 class="section-title">Applications</h2>
                    <div class="section-content">
                        <c:choose>
                            <c:when test="${empty internship.positionApplications}">
                                <p class="no-applications">No applications yet.</p>
                            </c:when>
                            <c:otherwise>
                                <div class="applications-list">
                                    <c:forEach var="app" items="${internship.positionApplications}">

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
                                                View Application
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
                        <span class="detail-value">${internship.positionNumberOfSlots}</span>
                    </div>

                    <div class="detail-item">
                        <span class="detail-label">Application Deadline</span>
                        <span class="detail-value">
                            <fmt:formatDate value="${internship.positionApplicationDeadline}" pattern="dd MMM yyyy"/>
                        </span>
                    </div>

                    <div class="detail-item">
                        <span class="detail-label">Company</span>
                        <span class="detail-value">${internship.companyName}</span>
                    </div>

                    <div class="detail-item">
                        <span class="detail-label">Contact Person</span>
                        <span class="detail-value">
                            ${internship.representativeFirstName} ${internship.representativeLastName}
                        </span>
                    </div>

                    <div class="detail-item">
                        <span class="detail-label">Contact Email</span>
                        <span class="detail-value">
                            <a href="mailto:${internship.representativeEmail}" class="email-link">
                                    ${internship.representativeEmail}
                            </a>
                        </span>
                    </div>
                    <c:if test="${pageContext.request.isUserInRole('STUDENT') && now.time < internship.positionApplicationDeadline.time}">
                        <a href="${pageContext.request.contextPath}/ApplyInternship?id=${internship.internshipDetails.id}" class="apply-btn">Apply Now</a>
                    </c:if>
                </div>
            </aside>
        </div>
    </div>
</t:pageTemplateWithMenu>
