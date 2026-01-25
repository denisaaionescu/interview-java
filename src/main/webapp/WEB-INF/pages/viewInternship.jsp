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
                <div class="accept-delete">
                        <%-- SECȚIUNEA DE APPROVE / REJECT --%>
                    <c:if test="${(pageContext.request.isUserInRole('ADMIN') || pageContext.request.isUserInRole('DEPARTMENT_REPRESENTATIVE')) && internship.status == 'PENDING'}">
                        <form method="POST" action="${pageContext.request.contextPath}/AcceptOrRejectInternship" style="display: inline;">
                            <input type="hidden" name="action" value="approve">
                            <input type="hidden" name="positionId" value="${internship.id}">
                            <t:button text="Accept Position" style="approve"/>
                        </form>
                        <form method="POST" action="${pageContext.request.contextPath}/AcceptOrRejectInternship" style="display: inline;">
                            <input type="hidden" name="action" value="reject">
                            <input type="hidden" name="positionId" value="${internship.id}">
                            <t:button text="Reject Position" style="reject"/>
                        </form>
                    </c:if>

                        <%-- SECȚIUNEA DE DELETE / EDIT --%>
                    <c:if test="${(pageContext.request.isUserInRole('ADMIN') || pageContext.request.isUserInRole('DEPARTMENT_REPRESENTATIVE') || pageContext.request.isUserInRole('COMPANY_REPRESENTATIVE')) && (internship.status == 'APPROVED' || internship.status == 'REJECTED')}">

                        <form method="POST" action="${pageContext.request.contextPath}/ViewInternship" style="display: inline;" onsubmit="return confirm('Are you sure you want to delete this position?');">
                            <input type="hidden" name="action" value="delete">
                            <input type="hidden" name="positionId" value="${internship.id}">
                            <t:button text="Delete Position" style="reject" icon="minus"/>
                        </form>

                        <t:button text="Edit Position"  href="EditInternship?id=${internship.id}"/>
                    </c:if>
                </div>
            </div>
            <div class="company-name">
                at ${internship.company.companyName}
                <c:if test="${!pageContext.request.isUserInRole('STUDENT')}">
                    <span class="position-status status-${internship.status}">${internship.status}</span>
                </c:if>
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
                                        <t:applicationPositionCard
                                                applicantName="${app.applicantName}"
                                                applicationDate="${app.applicationDate}"
                                                status="${app.status}"
                                                id="${app.id}"/>
                                    </c:forEach>
                                </div>
                            </c:otherwise>
                        </c:choose>
                    </div>
                </div>
            </div>

            <aside class="sidebar">
                <s:sidebar title="Position Details">
                    <s:sidebarItem label="available slots" text="${internship.numberOfSlots}"/>
                    <s:sidebarItem label="applications deadline">
                        <fmt:formatDate value="${internship.applicationDeadline}" pattern="dd MMM yyyy"/>
                    </s:sidebarItem>
                    <s:sidebarItem label="company" text="${internship.company.companyName}"/>
                    <s:sidebarItem
                            label="contact person"
                            text="${internship.company.representativeFirstName} ${internship.company.representativeLastName}"/>
                    <s:sidebarItem
                            label="contact email"
                            text="${internship.company.representativeEmail}"
                            href="mailto:${internship.company.representativeEmail}"/>

                    <fmt:formatDate var="todayDate" value="${now}" pattern="yyyyMMdd"/>
                    <fmt:formatDate var="deadlineDate" value="${internship.applicationDeadline}" pattern="yyyyMMdd"/>

                    <c:if test="${pageContext.request.isUserInRole('STUDENT') && todayDate <= deadlineDate }">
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