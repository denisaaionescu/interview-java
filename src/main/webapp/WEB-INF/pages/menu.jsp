<%@taglib prefix="t" tagdir="/WEB-INF/tags" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>

<link rel="stylesheet" type="text/css" href="${pageContext.request.contextPath}/css/navbar.css">

<nav class="navbar-container">
    <div class="nav-title">Internships</div>
    <ul class="nav-links">
        <li class="nav-item">
            <a href="${pageContext.request.contextPath}/Profile">Profile</a>
        </li>
        <li class="nav-item">
            <a href="${pageContext.request.contextPath}/Internships">Internships</a>
        </li>
        <li class="nav-item">
            <a href="${pageContext.request.contextPath}/Students">Students</a>
        </li>
        <li class="nav-item">
            <a href="${pageContext.request.contextPath}/Companies">Companies</a>
        </li>
        <li class="nav-item">
            <a href="${pageContext.request.contextPath}/Logout">Logout</a>
        </li>
    </ul>
</nav>