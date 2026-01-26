<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@taglib prefix="t" tagdir="/WEB-INF/tags" %>
<%@taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>

<t:pageTemplateWithMenu cssFilename="editCompanyProfile">

    <div class="form-wrapper">
        <div class="form-header">
            <h2>Edit Company Profile</h2>
            <p>Update your company information below.</p>
        </div>

        <form action="${pageContext.request.contextPath}/EditCompanyProfile" method="POST" class="styled-form">
            <input type="hidden" name="userId" value="${profile.representativeId}">
            <input type="hidden" name="companyId" value="${profile.companyId}">

            <div class="form-group">
                <label for="companyName">Company Name</label>
                <input type="text" id="companyName" name="companyName" value="${profile.companyName}" required>
            </div>

            <div class="form-row">
                <div class="form-group">
                    <label for="domain">Domain</label>
                    <input type="text" id="domain" name="domain" value="${profile.domain}" placeholder="e.g. Software Development" required>
                </div>
                <div class="form-group">
                    <label for="website">Website</label>
                    <input type="text" id="website" name="website" value="${profile.website}" placeholder="e.g. www.company.com" required>
                </div>
            </div>

            <div class="form-group">
                <label for="description">Description</label>
                <textarea id="description" name="description" rows="4" placeholder="Tell students about your company..." style="resize: none;">${profile.description}</textarea>
            </div>

            <div class="form-row">
                <div class="form-group">
                    <label for="firstName">Contact Person First Name</label>
                    <input type="text" id="firstName" name="firstName" value="${profile.representativeFirstName}" required>
                </div>
                <div class="form-group">
                    <label for="lastName">Contact Person Last Name</label>
                    <input type="text" id="lastName" name="lastName" value="${profile.representativeLastName}" required>
                </div>
            </div>

            <div class="form-group">
                <label for="email">Email</label>
                <input type="email" id="email" name="email" value="${profile.representativeEmail}" required>
            </div>

            <div class="form-actions">
                <t:button text="Cancel" href="Profile?id=${profile.representativeId}"/>
                <t:button text="Save Changes"/>
            </div>
        </form>
    </div>
</t:pageTemplateWithMenu>