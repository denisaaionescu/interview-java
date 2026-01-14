<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@taglib prefix="t" tagdir="/WEB-INF/tags" %>
<%@taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>

<t:pageTemplateWithMenu cssFilename="addDepartmentRepresentitive">

  <div class="form-wrapper">
    <div class="form-header">
      <h2>Add Department Representative</h2>
      <p>Fill in the details below to create a new department representative account.</p>
    </div>

    <form action="${pageContext.request.contextPath}/AddDepartmentRepresentitive" method="POST" class="styled-form">

      <h3 class="section-heading">Contact Person Information</h3>

      <div class="form-row">
        <div class="form-group">
          <label for="firstName">First Name</label>
          <input type="text" id="firstName" name="firstName" placeholder="e.g. John" required>
        </div>
        <div class="form-group">
          <label for="lastName">Last Name</label>
          <input type="text" id="lastName" name="lastName" placeholder="e.g. Doe" required>
        </div>
      </div>

      <div class="form-group">
        <label for="email">Email Address</label>
        <input type="email" id="email" name="email" placeholder="e.g. john.doe@company.com" required>
      </div>

      <h3 class="section-heading">Department Information</h3>

      <div class="form-group">
        <label for="companyName">Department Name</label>
        <input type="text" id="companyName" name="companyName" placeholder="e.g. Lucian Blaga University " required>
      </div>

      <div class="form-row">
        <div class="form-group">
          <label for="domain">Department Domain</label>
          <input type="text" id="domain" name="domain" placeholder="e.g. Computer Science" required>
        </div>
        <div class="form-group">
          <label for="website">Website</label>
          <input type="url" id="website" name="website" placeholder="e.g. https://www.company.com">
        </div>
      </div>

      <div class="form-group">
        <label for="description">Department Description</label>
        <textarea id="description" name="description" rows="4" placeholder="Describe the department ....."></textarea>
      </div>

      <div class="form-actions">
        <a href="${pageContext.request.contextPath}/Companies" class="cancel-btn">Cancel</a>
        <button type="submit" class="submit-btn">Create Account</button>
      </div>
    </form>
  </div>
</t:pageTemplateWithMenu>