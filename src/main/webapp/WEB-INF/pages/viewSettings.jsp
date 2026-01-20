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
                        <%-- Dacă cheia conține 'Deadline', afișăm un calendar --%>
                        <c:when test="${setting.key.contains('Deadline')}">
                            <input type="date"
                                   id="${setting.key}"
                                   name="${setting.key}"
                                   value="${setting.value}"
                                   class="description-input">
                        </c:when>
                        <%-- Altfel, afișăm un input text normal --%>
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
                <button type="submit" class="save-btn accept">Update All Settings</button>
            </div>
        </form>

    </div>
</t:pageTemplateWithMenu>