<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@taglib prefix="t" tagdir="/WEB-INF/tags" %>
<%
    if (request.getUserPrincipal() == null) {
        response.sendRedirect(request.getContextPath() + "/Login");
        return;
    }
%>

<t:pageTemplateWithMenu cssFilename="index">
    <div>
        <t:button text="students" href="Students" icon="add" />
        <t:button text="import students" type="form-submit" icon="import" />
        <t:button text="import students" type="form-submit" icon="import" />
        <t:button text="import students" type="form-submit" icon="import" />
        <t:button text="students" href="Students" icon="delete" style="accept" />
    </div>
    <div class="hero-section">
        <a href="${pageContext.request.contextPath}/Internships">
        <div class="badge">Internship Platform</div>
        </a>
        <h1 class="hero-title">
            Launch Your Future<br>
            With The Right Internship
        </h1>
    </div>

    <div class="scrolling-text-container">
        <div class="scrolling-text">
            LOOKING FOR AN INTERNSHIP ? YOU ARE IN THE RIGHT PLACE -
            LOOKING FOR AN INTERNSHIP ? YOU ARE IN THE RIGHT PLACE
        </div>
    </div>
</t:pageTemplateWithMenu>