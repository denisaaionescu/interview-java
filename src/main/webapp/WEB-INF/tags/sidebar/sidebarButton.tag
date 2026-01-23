<%@taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@attribute name="name" required="false" %>
<%@attribute name="href" required="false" %>
<%@attribute name="type" required="true" %>
<%@attribute name="text" required="false" %>
<%@attribute name="value" required="false" %>

<c:choose>
    <c:when test="${type == 'form-submit'}">
        <div>
            <button name="${name}" type="submit" class="sidebar-button" value="${value}">${text}</button>
        </div>
    </c:when>
    <c:when test="${type == 'link'}">
        <div>
            <a class="sidebar-button" href="${href}">${text}</a>
        </div>
    </c:when>
</c:choose>
