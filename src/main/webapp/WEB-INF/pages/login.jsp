<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@taglib prefix="t" tagdir="/WEB-INF/tags" %>
<%@taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>

<t:pageTemplate pageTitle="Login">

    <link rel="stylesheet" type="text/css" href="${pageContext.request.contextPath}/css/login-style.css">

    <div class="split-screen-container">

        <div class="left-panel">
            <span class="subtext">Let's explore some internships </span>
            <h1>LOGIN TO YOUR ACCOUNT </h1>
            <form class="form-signin" method="POST" action="j_security_check">
                <div style="display: flex; flex-direction: column;gap:5px ">
                <label for="username" style="color: white;">Email</label>
                <input type="text" id="username" name="j_username" class="custom-input" placeholder="Enter your email" required autofocus />
                </div>
                <div style="display: flex; flex-direction: column;gap:5px ">
                <label for="password" style="color: white; margin-bottom: 4px">Password</label>
                <input type="password" id="password" name="j_password" class="custom-input" placeholder="Enter your password" required />
                </div>
                <button class="btn-submit" type="submit" style="border: 1px solid #fff;">Log In</button>
            </form>

            <div class="company-section">
                <span style="color: #ccc; font-size: 24px">Are you a company?</span>
                <a href="${pageContext.request.contextPath}/SignUp">
                    <button class="btn-link" type="button" style="color: white;">Sign up</button>
                </a>
            </div>
        </div>

        <div class="right-panel">
            <img src="${pageContext.request.contextPath}/assets/4.png" alt="Abstract">
        </div>

    </div>

</t:pageTemplate>