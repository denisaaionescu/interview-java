<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>

<%@ attribute name="href" required="false" %>
<%-- Styles: accept, reject, default --%>
<%@ attribute name="style" required="false" %>
<%-- Icons: plus, minus, import, export --%>
<%@ attribute name="icon" required="false" %>
<%@ attribute name="text" required="true" %>
<%-- For label (import button) --%>
<%@ attribute name="targetId" required="false" %>
<%@ attribute name="name" required="false" %>
<%@ attribute name="value" required="false" %>

<c:set var="iconButton">
    <c:choose>
        <c:when test="${icon == 'minus'}">
            <img src="${pageContext.request.contextPath}/assets/minus.png" alt="" class="icon">
        </c:when>
        <c:when test="${icon == 'plus'}">
            <img src="${pageContext.request.contextPath}/assets/plus.png" alt="" class="icon">
        </c:when>
        <c:when test="${icon == 'import'}">
            <img src="${pageContext.request.contextPath}/assets/import.png" alt="" class="icon">
        </c:when>
        <c:when test="${icon == 'export'}">
            <img src="${pageContext.request.contextPath}/assets/export.png" alt="" class="icon">
        </c:when>
    </c:choose>
</c:set>

<c:set var="cssClass">
    <c:choose>
        <c:when test="${style == 'approve'}">
            approve
        </c:when>
        <c:when test="${style == 'reject'}">
            reject
        </c:when>
    </c:choose>
</c:set>

<c:set var="onClickDialog" value="return confirm('Are you sure?');"/>

<c:choose>
    <%-- 1. If href is present => it's a link --%>
    <c:when test="${not empty href}">
        <a href="${pageContext.request.contextPath}/${href}" class="default-btn ${cssClass}">${iconButton} ${text}</a>
    </c:when>

    <%-- 2. If for is present => it's a label --%>
    <c:when test="${not empty targetId}">
        <label for="${targetId}" class="default-btn ${cssClass}">
                ${iconButton} ${text}
        </label>
    </c:when>

    <%-- 3. Otherwise is a basic submit button--%>
    <c:otherwise>
        <button name="${name}" value="${value}" type="submit" class="default-btn ${cssClass}"
                onclick="return confirm('Are you sure?');">
                ${iconButton} ${text}
        </button>
    </c:otherwise>
</c:choose>