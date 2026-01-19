<%@taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@attribute name="label" required="true" %>
<%@attribute name="value" required="false" %>
<%@attribute name="href" required="false"%>

<div class="sidebar-item">
    <label class="item-label">${label}</label>
    <c:choose>
        <c:when test="${not empty href}">
            <div >
                <a class="item-link" href="${href}">${value}</a>
            </div>
            <jsp:doBody/>
        </c:when>
        <c:otherwise>
            <div class="item-value">
                ${value}
                <jsp:doBody/>
            </div>
        </c:otherwise>
    </c:choose>
</div>