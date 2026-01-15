<%@page contentType="text/html" pageEncoding="UTF-8" %>
<%@taglib prefix="t" tagdir="/WEB-INF/tags" %>
<%@taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>

<t:pageTemplate cssFilename="signup">

    <div class="split-screen-container">

        <div class="left-panel">
            <span class="subtext">Let's explore some internships</span>
            <h1>SIGN UP</h1>
            <form class="form-signin" method="POST" action="${pageContext.request.contextPath}/SignUp">

                <div class="signup-item">
                    <label for="accountType" style="color: white;">Select Account Type</label>
                    <select class="custom-input select-input" name="accountType" id="accountType" required>
                        <option>Department</option>
                        <option>Company</option>
                    </select>
                </div>

                <div class="signup-item">
                    <label for="companyName" style="color: white;">Company Name</label>
                    <input type="text" id="companyName" name="companyName" class="custom-input"
                           placeholder="Enter company name" required/>
                </div>

                <div class="signup-item">
                    <label for="domain" style="color: white;">Domain</label>
                    <input type="text" id="domain" name="domain" class="custom-input" placeholder="Enter domain"
                           required/>
                </div>

                <div class="signup-item">
                    <label for="companyWebsite" style="color: white;">Company website</label>
                    <input type="text" id="companyWebsite" name="companyWebsite" class="custom-input"
                           placeholder="Enter company website" required/>
                </div>

                <div class="signup-item">
                    <label for="companyDescription" style="color: white;">Company Description</label>
                    <input type="text" id="companyDescription" name="companyDescription" class="custom-input"
                           placeholder="Enter company description" required/>
                </div>

                <div class="signup-item">
                    <label for="representativeFirstName" style="color: white;">Representative First Name</label>
                    <input type="text" id="representativeFirstName" name="representativeFirstName" class="custom-input"
                           placeholder="Enter representative first name" required/>
                </div>

                <div class="signup-item">
                    <label for="representativeLastName" style="color: white;">Representative Last Name</label>
                    <input type="text" id="representativeLastName" name="representativeLastName" class="custom-input"
                           placeholder="Enter representative last name" required/>
                </div>

                <div class="signup-item">
                    <label for="email" style="color: white;">Representative Email</label>
                    <input type="email" id="email" name="email" class="custom-input" placeholder="Enter email"
                           required/>
                </div>

                <div class="signup-item">
                    <label for="password" style="color: white;">Password</label>
                    <input type="password" id="password" name="password" class="custom-input"
                           placeholder="Enter password" required/>
                </div>

                <button class="btn-submit" type="submit" style="border: 1px solid #fff;">Sign Up</button>
            </form>

            <div class="company-section">
                <span style="color: #ccc; font-size: 24px">Already have an account?</span>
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