<%@page contentType="text/html" pageEncoding="UTF-8" %>
<%@taglib prefix="t" tagdir="/WEB-INF/tags" %>
<%@taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt" %>
<jsp:useBean id="now" class="java.util.Date"/>

<t:pageTemplateWithMenu cssFilename="viewInternship">

    <div class="container">
        <div class="internship-header">
            <div class="title-buttons-container">
                <h1 class="internship-title">${internship.internshipDetails.title}</h1>
                <c:if test="${pageContext.request.isUserInRole('ADMIN') || pageContext.request.isUserInRole('DEPARTMENT_REPRESENTATIVE')}">
                    <div class="accept-delete">
                        <c:if test="${internship.internshipDetails.status == 'PENDING'}">
                            <form method="POST" action="${pageContext.request.contextPath}/ViewInternship"
                                  style="display: inline;">
                                <input type="hidden" name="action" value="approve">
                                <input type="hidden" name="positionId" value="${internship.internshipDetails.id}">
                                <button type="submit" class="default-btn accept">Accept Position</button>
                            </form>
                            <form method="POST" action="${pageContext.request.contextPath}/ViewInternship"
                                  style="display: inline;">
                                <input type="hidden" name="action" value="reject">
                                <input type="hidden" name="positionId" value="${internship.internshipDetails.id}">
                                <button type="submit" class="default-btn reject">Reject Position</button>
                            </form>
                        </c:if>
                        <c:if test="${internship.internshipDetails.status == 'APPROVED' || internship.internshipDetails.status == 'REJECTED'}">
                            <t:button type="delete" text="Delete Position" link="Internships"/>
                        </c:if>
                    </div>
                </c:if>
            </div>
            <div class="company-name">
                at ${internship.companyRepresentative.companyProfile.name}
                <span class="position-status status-${internship.internshipDetails.status}">${internship.internshipDetails.status}</span>
            </div>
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
                                                        Applied on <fmt:formatDate value="${app.applicationDate}"
                                                                                   pattern="dd MMM yyyy"/>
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
                <t:sidebar title="Position Details">
                    <t:sidebarItem label="available slots" value="${internship.internshipDetails.numberOfSlots}"/>
                    <t:sidebarItem label="location">
                        <fmt:formatDate value="${internship.internshipDetails.applicationDeadline}"
                                        pattern="dd MMM yyyy"/>
                    </t:sidebarItem>
                    <t:sidebarItem label="company" value="${internship.companyRepresentative.companyProfile.name}"/>
                    <t:sidebarItem label="domain" value="${internship.companyRepresentative.companyProfile.domain}"/>
                    <t:sidebarItem
                            label="website"
                            value="${internship.companyRepresentative.companyProfile.website}"
                            href="https://${internship.companyRepresentative.companyProfile.website}"/>
                    <t:sidebarItem
                            label="contanct person"
                            value="${internship.companyRepresentative.firstName} ${internship.companyRepresentative.lastName}"/>
                    <t:sidebarItem
                            label="contact email"
                            value="${internship.companyRepresentative.email}"
                            href="mailto:${internship.companyRepresentative.email}"/>
                    <%--Only students can apply to internships--%>
                    <c:if test="${pageContext.request.isUserInRole('STUDENT') && now.time < internship.internshipDetails.applicationDeadline.time}">
                        <t:sidebarButton
                                value="Apply Now"
                                type="link"
                                href="${pageContext.request.contextPath}/ApplyInternship?id=${internship.internshipDetails.id}"/>
                    </c:if>
                </t:sidebar>
            </aside>

        </div>
    </div>
</t:pageTemplateWithMenu>
