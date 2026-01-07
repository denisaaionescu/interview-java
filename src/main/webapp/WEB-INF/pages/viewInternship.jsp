<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@taglib prefix="t" tagdir="/WEB-INF/tags" %>
<%@taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ taglib prefix="fmt" uri="jakarta.tags.fmt" %>

<t:pageTemplateWithMenu pageTitle="Internship Details">
    <link rel="stylesheet" type="text/css" href="${pageContext.request.contextPath}/css/view-internship.css"/>

    <div class="view-wrapper">
        <div class="view-header">
            <div class="title-section">
                <h1>${internship.title}</h1>
                <c:if test="${user.role == 'ADMIN' || user.role == 'COMPANY-REPRESENTATIVE'}">
                    <span class="status-badge ${internship.status.toString().toLowerCase()}">
                            ${internship.status}
                    </span>
                </c:if>
            </div>
            <div class="action-buttons">
                <a href="${pageContext.request.contextPath}/Internships" class="back-btn">
                    <svg xmlns="http://www.w3.org/2000/svg" width="18" height="18" viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="2" stroke-linecap="round" stroke-linejoin="round"><line x1="19" y1="12" x2="5" y2="12"></line><polyline points="12 19 5 12 12 5"></polyline></svg>
                    Back to List
                </a>
                <c:if test="${user.role == 'STUDENT' && internship.status == 'APPROVED'}">
                    <button class="apply-btn">Apply Now</button>
                </c:if>
            </div>
        </div>

        <div class="view-content">
            <div class="info-grid">
                <div class="info-card">
                    <label>Application Deadline</label>
                    <div class="value date-value">
                        <fmt:formatDate value="${internship.applicationDeadline}" pattern="dd MMMM yyyy" />
                    </div>
                </div>
                <div class="info-card">
                    <label>Available Slots</label>
                    <div class="value">${internship.numberOfSlots} positions</div>
                </div>
            </div>

            <div class="detail-section">
                <h3>Internship Description</h3>
                <p>${internship.description}</p>
            </div>

            <div class="detail-section">
                <h3>Requirements</h3>
                <div class="requirements-box">
                        ${internship.requirements}
                </div>
            </div>
        </div>
    </div>
</t:pageTemplateWithMenu>