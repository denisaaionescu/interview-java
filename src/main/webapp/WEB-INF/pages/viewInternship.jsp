<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@taglib prefix="t" tagdir="/WEB-INF/tags" %>
<%@taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt" %>

<t:pageTemplateWithMenu pageTitle="${internship.title}">
    <link rel="stylesheet" type="text/css" href="${pageContext.request.contextPath}/css/viewInternship.css"/>

    <div class="container">
        <div class="internship-header">
            <h1 class="internship-title">${internship.title}</h1>
            <div class="company-name">at ${companyName}</div>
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
                        <p>${internship.requirements}</p>
                    </div>
                </div>
            </div>
            <aside class="sidebar">
                <div class="sidebar-card">
                    <h3 class="sidebar-title">Position Details</h3>

                    <div class="detail-item">
                        <span class="detail-label">Available Slots</span>
                        <span class="detail-value">${internship.numberOfSlots}</span>
                    </div>

                    <div class="detail-item">
                        <span class="detail-label">Application Deadline</span>
                        <span class="detail-value">
                            <fmt:formatDate value="${internship.applicationDeadline}" pattern="dd MMM yyyy"/>
                        </span>
                    </div>

                    <button class="apply-btn">Apply Now</button>
                </div>
            </aside>
        </div>
    </div>
</t:pageTemplateWithMenu>
