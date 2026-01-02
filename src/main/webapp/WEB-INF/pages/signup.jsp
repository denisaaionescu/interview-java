<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@taglib prefix="t" tagdir="/WEB-INF/tags" %>
<%@taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>

<t:pageTemplate pageTitle="SignUp">

  <link rel="stylesheet" type="text/css" href="${pageContext.request.contextPath}/css/signup-style.css">

  <div class="split-screen-container">

    <div class="left-panel">
      <span class="subtext">Let's explore some internships</span>
      <h1>SIGN UP</h1>
      <form class="form-signin" method="POST" action="${pageContext.request.contextPath}/SignUp">

        <div style="display: flex; flex-direction: column; gap: 5px">
          <label for="companyName" style="color: white;">Company Name</label>
          <input type="text" id="companyName" name="companyName" class="custom-input" placeholder="Enter company name" required />
        </div>

        <div style="display: flex; flex-direction: column; gap: 5px">
          <label for="representativeName" style="color: white;">Representative Name</label>
          <input type="text" id="representativeName" name="representativeName" class="custom-input" placeholder="Enter representative name" required />
        </div>

        <div style="display: flex; flex-direction: column; gap: 5px">
          <label for="email" style="color: white;">Representative Email</label>
          <input type="email" id="email" name="email" class="custom-input" placeholder="Enter email" required />
        </div>

        <div style="display: flex; flex-direction: column; gap: 5px">
          <label for="phone" style="color: white;">Phone Number</label>
          <input type="tel" id="phone" name="phone" class="custom-input" placeholder="Enter phone number" required />
        </div>

        <div style="display: flex; flex-direction: column; gap: 5px">
          <label for="password" style="color: white;">Password</label>
          <input type="password" id="password" name="password" class="custom-input" placeholder="Enter password" required />
        </div>

        <button class="btn-submit" type="submit" style="border: 1px solid #fff;">Sign Up</button>
      </form>

      <div class="company-section">
        <span style="color: #ccc; font-size: 18px">Already have an account?</span>
        <a href="${pageContext.request.contextPath}/Login">
          <button class="btn-link" type="button" style="color: white;">Log In</button>
        </a>
      </div>
    </div>

    <div class="right-panel">
      <img src="${pageContext.request.contextPath}/assets/4.png" alt="Abstract">
    </div>

  </div>

</t:pageTemplate>