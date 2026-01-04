<%@ tag description="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@attribute name="pageTitle"%>
<!DOCTYPE html>
<html>
<head>
    <title>${pageTitle}</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/template.css">
</head>
<body>
    <jsp:include page="/WEB-INF/pages/menu.jsp"/>
    <main class="container-fluid mt-5">
        <jsp:doBody/>
    </main>
</body>
</html>