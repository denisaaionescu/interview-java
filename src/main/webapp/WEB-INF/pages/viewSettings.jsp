<%@page contentType="text/html" pageEncoding="UTF-8" %>
<%@taglib prefix="t" tagdir="/WEB-INF/tags" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>

<t:pageTemplateWithMenu cssFilename="viewSettings">
    <div class="settings-container">
        <h1 class="section-title">System Settings</h1>

        <form action="${pageContext.request.contextPath}/Settings" method="POST" class="settings-form">
            <c:forEach var="setting" items="${settings}">
                <div class="setting-row">
                    <label for="${setting.key}">${setting.key}:</label>

                    <c:choose>
                        <%-- If key contains 'deadline', text input with date pattern is shown --%>
                        <c:when test="${setting.key.toLowerCase().contains('deadline')}">
                            <input type="text"
                                   id="${setting.key}"
                                   name="${setting.key}"
                                   value="${setting.value}"
                                   placeholder="dd-mm-yyyy"
                                   pattern="\d{2}-\d{2}-\d{4}"
                                   title="Enter date in dd-mm-yyyy format"
                                   class="description-input">
                        </c:when>
                        <%-- Otherwise, normal text input is shown --%>
                        <c:otherwise>
                            <input type="text"
                                   id="${setting.key}"
                                   name="${setting.key}"
                                   value="${setting.value}"
                                   class="description-input">
                        </c:otherwise>
                    </c:choose>
                </div>
            </c:forEach>

            <div class="form-actions">
                <t:button text="Save Changes" cssClass="submit-btn"/>
            </div>
        </form>

    </div>
</t:pageTemplateWithMenu>