<%@ tag description="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@attribute name="pageTitle"%>
<!DOCTYPE html>
<html>
    <head>
        <title>${pageTitle}</title>
        <link rel="stylesheet" href="${pageContext.request.contextPath}/css/${pageTitle}.css">
    </head>
    <body>
        <main class="container-fluid mt-5">
            <jsp:doBody/>
        </main>
    </body>
    <script src="${pageContext.request.contextPath}/scripts/form-validation.js"></script>
</html>