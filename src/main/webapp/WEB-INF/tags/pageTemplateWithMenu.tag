<%@ tag description="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="t" tagdir="/WEB-INF/tags" %>
<%@attribute name="cssFilename"%>
<!DOCTYPE html>
<html>
<head>
    <link rel="stylesheet" href="https://cdnjs.cloudflare.com/ajax/libs/font-awesome/6.5.1/css/all.min.css">
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/tags/template.css">
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/tags/button.css">
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/tags/sidebar.css">
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/tags/statusBadge.css">
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/tags/applicationProfileCard.css">
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/tags/applicationPositionCard.css">
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/tags/searchBox.css">
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/tags/paginationButtons.css">
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/tags/messageBox.css">
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/${cssFilename}.css">
</head>
<body>
    <t:messageBox />
    <jsp:include page="/WEB-INF/pages/menu.jsp"/>
    <main class="container-fluid mt-5">
        <jsp:doBody/>
    </main>
</body>
</html>