<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>

<%@ attribute name="href" required="false" %>
<%-- Styles: accept, reject, default --%>
<%@ attribute name="style" required="false" %>
<%-- Icons: plus, minus, import, export --%>
<%@ attribute name="icon" required="false" %>
<%@ attribute name="text" required="true" %>

<c:set var="iconButton">
    <c:choose>
        <c:when test="${icon == 'minus'}">
            <img src="${pageContext.request.contextPath}/assets/minus.png" alt="" class="minus-icon">
        </c:when>
        <c:when test="${icon == 'plus'}">
            <img src="${pageContext.request.contextPath}/assets/plus.png" alt="" class="plus-icon">
        </c:when>
        <c:when test="${icon == 'import'}">
            <svg xmlns="http://www.w3.org/2000/svg" width="20" height="20" viewBox="0 0 24 24" fill="none"
                 stroke="currentColor" stroke-width="2">
                <path d="M21 15v4a2 2 0 0 1-2 2H5a2 2 0 0 1-2-2v-4"></path>
                <polyline points="7 10 12 15 17 10"></polyline>
                <line x1="12" y1="15" x2="12" y2="3"></line>
            </svg>
        </c:when>
        <c:when test="${icon == 'export'}">
            <svg xmlns="http://www.w3.org/2000/svg" width="20" height="20" viewBox="0 0 24 24" fill="none"
                 stroke="currentColor" stroke-width="2">
                <path d="M21 15v4a2 2 0 0 1-2 2H5a2 2 0 0 1-2-2v-4"></path>
                <polyline points="17 8 12 3 7 8"></polyline>
                <line x1="12" y1="3" x2="12" y2="15"></line>
            </svg>
        </c:when>
    </c:choose>
</c:set>

<c:set var="cssClass">
    <c:choose>
        <c:when test="${style == 'accept'}">
            accept
        </c:when>
        <c:when test="${style == 'reject'}">
            reject
        </c:when>
    </c:choose>
</c:set>

<c:choose>
    <c:when test="${href != null}">
        <a href="${pageContext.request.contextPath}/${href}" class="default-btn ${cssClass}">${iconButton} ${text}</a>
    </c:when>
    <c:otherwise>
        <button type="submit" class="default-btn ${cssClass}">${iconButton} ${text}</button>
    </c:otherwise>
</c:choose>