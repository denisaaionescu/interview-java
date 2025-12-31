<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@taglib prefix="t" tagdir="/WEB-INF/tags" %>
<%@taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>

<t:pageTemplate pageTitle="Login">

    <link rel="stylesheet" type="text/css" href="${pageContext.request.contextPath}/css/style.css">

    <div class="split-screen-container">

        <div class="left-panel">
            <span class="subtext">Let’s explore with zikuya for discover</span>
            <h1>LOGIN TO YOUR ACCOUNT </h1>
            <form class="form-signin" method="POST" action="j_security_check">

                <label for="username" style="color: white;">Email</label>
                <input type="text" id="username" name="j_username" class="custom-input" placeholder="Enter your email" required autofocus />

                <label for="password" style="color: white;">Password</label>
                <input type="password" id="password" name="j_password" class="custom-input" placeholder="Enter your password" required />

                <button class="btn-submit" type="submit" style="border: 1px solid #fff;">Sign in</button>
            </form>

            <div class="company-section">
                <span style="color: #ccc;">Don't have an account?</span>
                <a href="register.jsp">
                    <button class="btn-link" type="button" style="color: white;">Sign up for free</button>
                </a>
            </div>
        </div>

        <div class="right-panel">
            <img src="${pageContext.request.contextPath}/assets/4.png" alt="Abstract">
        </div>

    </div>

</t:pageTemplate>