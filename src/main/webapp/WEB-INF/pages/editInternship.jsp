<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@taglib prefix="t" tagdir="/WEB-INF/tags" %>
<%@taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ taglib prefix="fmt" uri="jakarta.tags.fmt" %>

<t:pageTemplateWithMenu cssFilename="editInternship">

    <div class="form-wrapper">
        <div class="form-header">
            <h2>Edit Position Profile</h2>
            <p>Update your position information below.</p>
        </div>

        <form action="${pageContext.request.contextPath}/EditInternship" method="POST" class="styled-form">
            <input type="hidden" name="id" value="${internship.id}"/>
            <div class="form-group">
                <label for="title">Title</label>
                <input type="text" id="title" name="title" value="${internship.title}" required>
            </div>
            <div class="form-group">
                <label for="description">Description</label>
                <textarea id="description" name="description" rows="4" placeholder="Tell students about your company..." style="resize: none;">${internship.description} </textarea>
            </div>
            <div class="form-group">
                <label for="requirements">Requirements</label>
                <textarea id="requirements" name="requirements" rows="4" placeholder="Requirements..." style="resize: none;">${internship.requirements}</textarea>
            </div>

            <div class="form-row">
                <div class="form-group">
                    <label for="slots">Number of slots</label>
                    <input type="text" id="slots" name="slots" value="${internship.slots}" required>
                </div>
                <div class="form-group">
                    <label for="applicationDeadline">Application Deadline</label>
                    <fmt:formatDate value="${internship.applicationDeadline}" pattern="yyyy-MM-dd" var="formattedDeadline" />
                    <input type="date" id="applicationDeadline" name="applicationDeadline" value="${formattedDeadline}" required>
                </div>
            </div>
            <div class="form-actions">
                <t:button text="Cancel" href="ViewInternship?id=${internship.id}"/>
                <t:button text="Save Changes"/>
            </div>
        </form>
    </div>
</t:pageTemplateWithMenu>
