<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@taglib prefix="t" tagdir="/WEB-INF/tags" %>
<%@taglib prefix="s" tagdir="/WEB-INF/tags/sidebar" %>
<%@taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt" %>
<jsp:useBean id="now" class="java.util.Date"/>

<t:pageTemplateWithMenu cssFilename="viewInternship">

    <div class="container">
        <div class="internship-header">
            <div class="title-buttons-container">
                <h1 class="internship-title">${internship.title}</h1>
                <c:if test="${pageContext.request.isUserInRole('ADMIN') || pageContext.request.isUserInRole('DEPARTMENT_REPRESENTATIVE')}">
                    <div class="accept-delete">
                        <c:if test="${internship.status == 'PENDING'}">
                            <form method="POST" action="${pageContext.request.contextPath}/ViewInternship" style="display: inline;">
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
                        <c:if test="${internship.status == 'APPROVED' || internship.status == 'REJECTED'}">
                            <t:button text="Delete Position" cssClass="default-btn delete" href="ViewInternships" icon="delete"/>
                        </c:if>
                    </div>
                </c:if>
            </div>
            <div class="company-name">
                at ${internship.company.companyName}
                <span class="position-status status-${internship.status}">${internship.status}</span>
            </div>
        </div>

        <div class="content-grid">
            <div class="main-content">
                <div class="content-section">
                    <h2 class="section-title">Description</h2>
                    <div class="section-content">
                        <p>${internship.description}</p>
                    </div>
                </div>

                <div class="content-section">
                    <h2 class="section-title">Requirements</h2>
                    <div class="section-content">
                        <p style="white-space: pre-line;">${internship.requirements}</p>
                    </div>
                </div>

                <div class="content-section">
                    <h2 class="section-title">Applications</h2>
                    <div class="section-content">
                        <c:choose>
                            <c:when test="${empty internship.applications}">
                                <p class="no-applications">No applications yet.</p>
                            </c:when>
                            <c:otherwise>
                                <div class="applications-list">
                                    <c:forEach var="app" items="${internship.applications}">

                                        <div class="application-card">
                                            <div class="app-info-group">
                                                <span class="student-name-link">
                                                        ${app.applicantName}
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
                <s:sidebar title="Position Details">
                    <s:sidebarItem label="available slots" value="${internship.numberOfSlots}"/>
                    <s:sidebarItem label="location">
                        <fmt:formatDate value="${internship.applicationDeadline}"
                                        pattern="dd MMM yyyy"/>
                    </s:sidebarItem>
                    <s:sidebarItem label="company" value="${internship.company.companyName}"/>
                    <s:sidebarItem
                            label="contact person"
                            value="${internship.company.representativeFirstName} ${internship.company.representativeLastName}"/>
                    <s:sidebarItem
                            label="contact email"
                            value="${internship.company.email}"
                            href="mailto:${internship.company.email}"/>
                    <%--Only students can apply to internships--%>
                    <c:if test="${pageContext.request.isUserInRole('STUDENT') && now.time < internship.applicationDeadline.time}">
                        <s:sidebarButton
                                text="Apply Now"
                                type="link"
                                href="${pageContext.request.contextPath}/ApplyInternship?id=${internship.id}"/>
                    </c:if>
                </s:sidebar>
            </aside>

        </div>
    </div>
</t:pageTemplateWithMenu>
