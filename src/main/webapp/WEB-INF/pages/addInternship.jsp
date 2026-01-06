<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@taglib prefix="t" tagdir="/WEB-INF/tags" %>
<%@taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>

<t:pageTemplateWithMenu pageTitle="Add New Internship">
    <link rel="stylesheet" type="text/css" href="${pageContext.request.contextPath}/css/add-internship.css"/>

    <div class="form-wrapper">
        <div class="form-header">
            <h2>Create Internship Position</h2>
            <p>Fill in the details below to publish a new opportunity.</p>
        </div>

        <form action="${pageContext.request.contextPath}/AddInternship" method="POST" class="styled-form">
            <div class="form-group">
                <label for="title">Position Title</label>
                <input type="text" id="title" name="title" placeholder="e.g. Java Backend Developer" required>
            </div>

            <div class="form-row">
                <div class="form-group">
                    <label for="applicationDeadline">Application Deadline</label>
                    <input type="date" id="applicationDeadline" name="applicationDeadline" required>
                </div>
                <div class="form-group">
                    <label for="numberOfSlots">Number of Slots</label>
                    <input type="number" id="numberOfSlots" name="numberOfSlots" min="1" placeholder="e.g. 3" required>
                </div>
            </div>

            <div class="form-group">
                <label for="description">Company Description</label>
                <textarea id="description" name="description" rows="3" placeholder="Tell students about the company..." required></textarea>
            </div>

            <div class="form-group">
                <label for="requirements">Requirements</label>
                <textarea id="requirements" name="requirements" rows="4" placeholder="List technical skills, languages, etc." required></textarea>
            </div>

            <div class="form-actions">
                <a href="${pageContext.request.contextPath}/Internships" class="cancel-btn">Cancel</a>
                <button type="submit" class="submit-btn">Publish Internship</button>
            </div>
        </form>
    </div>
</t:pageTemplateWithMenu>