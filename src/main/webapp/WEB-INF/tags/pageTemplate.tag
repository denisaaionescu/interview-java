<%@ tag description="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@attribute name="cssFilename"%>
<!DOCTYPE html>
<html>
    <head>
        <title>${cssFilename}</title>
        <link rel="stylesheet" href="${pageContext.request.contextPath}/css/tags/button.css">
        <link rel="stylesheet" href="${pageContext.request.contextPath}/css/${cssFilename}.css">
    </head>
    <body>
        <main class="container-fluid mt-5">
            <t:messageBox />
            <jsp:doBody/>
        </main>
    </body>
    <script src="${pageContext.request.contextPath}/scripts/form-validation.js"></script>
</html>