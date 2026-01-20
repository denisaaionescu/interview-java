<%@taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt" %>
<%@taglib prefix="t" tagdir="/WEB-INF/tags" %>

<%@attribute name="positionId" required="true" %>
<%@attribute name="title" required="true" %>
<%@attribute name="status" required="true" %>
<%@attribute name="applicationDeadline" required="true" type="java.util.Date" %>

<div class="item-card">
    <div class="item-header">
        <a href="ViewInternship?id=${positionId}" class="item-title">${title}</a>
        <span class="status-badge status-${status}">${status}</span>
    </div>
    <div class="item-meta">
        <span class="item-deadline">
            Deadline: <fmt:formatDate value="${applicationDeadline}" pattern="dd MMM yyyy"/>
        </span>
    </div>
    <t:button text="View Position" cssClass="view-item-btn" href="ViewInternship?id=${positionId}"/>
</div>
