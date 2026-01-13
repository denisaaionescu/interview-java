<%@ attribute name="text" required="true" %>
<%@ attribute name="link" required="true" %>

<a href="${pageContext.request.contextPath}/${link}" class="default-btn">
    ${text}
</a>