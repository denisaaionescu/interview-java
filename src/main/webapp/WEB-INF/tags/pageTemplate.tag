<%@ tag description="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@attribute name="pageTitle"%>
<!DOCTYPE html>
<html>
    <head>
        <title>${pageTitle}</title>
        <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.8/dist/css/bootstrap.min.css" rel="stylesheet" integrity="sha384-sRIl4kxILFvY47J16cr9ZwB07vP4J8+LH7qKQnuqkuIAvNWLzeN8tE5YBujZqJLB" crossorigin="anonymous">
        <script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.8/dist/js/bootstrap.bundle.min.js" integrity="sha384-FKyoEForCGlyvwx9Hj09JcYn3nv7wiPVlz7YYwJrWVcXK/BmnVDxM+D2scQbITxI" crossorigin="anonymous"></script>
    </head>
    <body>
        <jsp:include page="/WEB-INF/pages/menu.jsp"/>
        <main class="container-fluid mt-5">
            <jsp:doBody/>
        </main>
    </body>
    <script src="${pageContext.request.contextPath}/scripts/form-validation.js"></script>
</html>
<%--CE FACE jsp:doBODY--%>
<%--Avantajul arhitectural: Acest lucru îți permite să ai "un singur loc pentru a modifica structura de bază a unei pagini" (template-ul), lăsând paginile --%>
<%--individuale (index.jsp, about.jsp) să descrie doar conținutul lor propriu, fără să repeți codul HTML de bază. Este o formă a Decorator Pattern--%>