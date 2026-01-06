<%@ tag description="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@attribute name="pageTitle"%>
<!DOCTYPE html>
<html>
<head>
    <title>${pageTitle}</title>
    <link rel="stylesheet" href="https://cdnjs.cloudflare.com/ajax/libs/font-awesome/6.5.1/css/all.min.css">
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/${pageTitle}.css">
</head>
<body>
    <jsp:include page="/WEB-INF/pages/menu.jsp"/>
    <main class="container-fluid mt-5">
        <jsp:doBody/>
    </main>
</body>
</html>