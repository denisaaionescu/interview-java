<%@taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@attribute name="value" required="true" %>
<%@attribute name="href" required="true" %>

<div >
    <a class="sidebar-button" href="${href}" class="button-link">${value}</a>
</div>
