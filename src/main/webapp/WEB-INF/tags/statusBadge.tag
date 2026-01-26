<%@taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%--STATUS cand be: approved, rejected, pending--%>
<%@attribute name="status" required="true" %>

<div>
    <c:choose>
        <c:when test="${status.toLowerCase() == 'approved'}">
            <span class="badge badge-approved">Approved</span>
        </c:when>
        <c:when test="${status.toLowerCase() == 'rejected'}">
            <span class="badge badge-rejected">Rejected</span>
        </c:when>
        <c:when test="${status.toLowerCase() == 'pending'}">
            <span class="badge badge-pending">Pending</span>
        </c:when>
        <c:otherwise>
            <span class="badge badge-secondary">Unknown</span>
        </c:otherwise>
    </c:choose>
</div>