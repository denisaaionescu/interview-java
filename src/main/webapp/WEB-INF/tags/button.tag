<%@ attribute name="text" required="true" %>
<%@ attribute name="link" required="true" %>
<%@ attribute name="type" required="false" %>
<%--type can be  default, delete and accept--%>
<a href="${pageContext.request.contextPath}/${link}" class="default-btn ${type}">
    ${text}
</a>