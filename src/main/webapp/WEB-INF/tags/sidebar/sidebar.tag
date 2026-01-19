<%@taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>

<%@attribute name="title" required="true" %>

<div class="sidebar-container">
    <div class="sidebar-title">${title}</div>
    <jsp:doBody/>
</div>