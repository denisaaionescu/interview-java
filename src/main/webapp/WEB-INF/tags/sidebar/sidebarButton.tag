<%@taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@attribute name="name" required="true" %>
<%@attribute name="href" required="false" %>
<%@attribute name="type" required="false" %>
<%@attribute name="text" required="false" %>

<c:choose>
    <c:when test="${type == 'form-submit'}">
        <div>
            <button name="${name}" type="submit" class="sidebar-button">${text}</button>
        </div>
    </c:when>
    <c:when test="${type == 'link'}">
        <div>
            <a type="submit" class="sidebar-button" href="${href}">${text}</a>
        </div>
    </c:when>
</c:choose>
