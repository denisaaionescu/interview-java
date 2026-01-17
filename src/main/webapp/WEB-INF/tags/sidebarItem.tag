<%@taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@attribute name="label" required="true" %>
<%@attribute name="value" required="false" %>

<div class="sidebar-item">
    <label class="item-label">${label}</label>
    <span class="item-value">
        ${value}
        <jsp:doBody/>
    </span>
</div>