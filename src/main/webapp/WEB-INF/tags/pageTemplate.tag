<%@ tag description="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="t" tagdir="/WEB-INF/tags" %>
<%@attribute name="cssFilename"%>
<!DOCTYPE html>
<html>
    <head>
        <title>${cssFilename}</title>
        <link rel="stylesheet" href="${pageContext.request.contextPath}/css/tags/button.css">
        <link rel="stylesheet" href="${pageContext.request.contextPath}/css/tags/messageBox.css">
        <link rel="stylesheet" href="${pageContext.request.contextPath}/css/${cssFilename}.css">

    </head>
    <body>
    <t:messageBox />
        <main class="container-fluid mt-5">
            <jsp:doBody/>
        </main>
    </body>
    <script src="${pageContext.request.contextPath}/scripts/form-validation.js"></script>
</html>