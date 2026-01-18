<%@taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@attribute name="value" required="true" %>
<%@attribute name="href" required="false" %>
<%@attribute name="type" required="false" %>

<c:choose>
    <c:when test="${type == 'form-submit'}">
        <div>
            <button value="${value}" type="submit" class="sidebar-button">${value}</button>
        </div>
    </c:when>
    <c:when test="${type == 'link'}">
        <div>
            <a type="submit" class="sidebar-button" href="${href}">${value}</a>
        </div>
    </c:when>
</c:choose>
