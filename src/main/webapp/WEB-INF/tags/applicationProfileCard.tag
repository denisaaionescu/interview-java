<%@taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt" %>
<%@taglib prefix="t" tagdir="/WEB-INF/tags" %>

<%@attribute name="positionTitle" required="true" %>
<%@attribute name="companyName" required="true" %>
<%@attribute name="applicationDate" required="true" type="java.util.Date" %>
<%@attribute name="status" required="true" %>
<%@attribute name="applicationId" required="true" %>

<div class="item-card">
    <div class="item-header">
        <div class="item-title">${positionTitle}</div>
        <span class="status-badge status-${status}">${status}</span>
    </div>
    <div class="item-meta">
        <span class="item-name">${companyName}</span>
        <span class="item-date">
            Applied: <fmt:formatDate value="${applicationDate}" pattern="dd MMM yyyy"/>
        </span>
    </div>
    <t:button text="View Application" cssClass="view-item-btn" href="ViewApplication?id=${applicationId}"/>
</div>

