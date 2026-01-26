<%@page contentType="text/html" pageEncoding="UTF-8" %>
<%@taglib prefix="t" tagdir="/WEB-INF/tags" %>
<%@taglib prefix="s" tagdir="/WEB-INF/tags/sidebar" %>
<%@taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt" %>
<c:set var="student" value="${profileDto.studentProfile}"/>
<c:set var="user" value="${profileDto.userProfile}"/>
<t:pageTemplateWithMenu cssFilename="profile">
    <link rel="stylesheet" type="text/css" href="${pageContext.request.contextPath}/css/profile.css"/>
    <div class="container">
        <c:choose>
            <c:when test="${profileDto.isStudent}">
                <div class="profile-header profile-header-student">
                    <div class="profile-photo">
                        <c:if test="${student.profilePicture != null}">
                            <img src="UserPhoto?id=${student.profilePicture.id}" alt="Profile Photo">
                        </c:if>
                    </div>
                    <div class="den">
                        <div class="profile-info">
                            <h1 class="profile-title">${student.firstName} ${student.lastName}</h1>
                            <div class="email-status">
                                <span class="profile-subtitle">${student.email}</span>
                                <c:if test="${pageContext.request.isUserInRole('ADMIN') || pageContext.request.isUserInRole('DEPARTMENT_REPRESENTATIVE')}">
                                <span class="status-badge ${student.hasInternship ? 'assigned' : 'unassigned'}">
                                    ${student.hasInternship ? 'Assigned' : 'Unassigned'}
                                </span>
                                </c:if>
                            </div>
                        </div>
                        <div class="profile-actions">
                            <c:if test="${pageContext.request.isUserInRole('DEPARTMENT_REPRESENTATIVE' ) && !student.hasInternship}">
                                <c:if test="${not empty student.departmentPositions}">
                                    <form action="${pageContext.request.contextPath}/ApplyInternship" method="post" class="assign-form" enctype="multipart/form-data">
                                        <input type="hidden" name="action" value="assign"/>
                                        <input type="hidden" name="studentId" value="${student.id}"/>
                                        <input type="hidden" name="messageContent" value="The department representative has assigned you to this internship."/>
                                        <input type="hidden" name="status" value="APPROVED"/>
                                        <select name="internshipId" class="position-select">
                                            <c:forEach var="position" items="${student.departmentPositions}">
                                                <option value="${position.id}">${position.title}</option>
                                            </c:forEach>
                                        </select>
                                        <t:button text="Assign"/>
                                    </form>
                                </c:if>
                            </c:if>
                            <c:if test="${pageContext.request.isUserInRole('ADMIN') || pageContext.request.isUserInRole('DEPARTMENT_REPRESENTATIVE') || pageContext.request.isUserInRole('STUDENT')}">
                                <t:button text="Edit profile" href="EditStudentProfile?id=${student.id}"/>
                            </c:if>
                        </div>
                    </div>
                </div>
            </c:when>
            <c:otherwise>
                <div class="profile-header profile-header-company">
                    <div class="title-button">
                        <div class="profile-header-left">
                            <h1 class="profile-title">${user.firstName} ${user.lastName}</h1>
                            <div class="profile-subtitle">${user.email}</div>
                        </div>
                        <div class="profile-actions">
                            <c:if test="${(pageContext.request.isUserInRole('ADMIN') || pageContext.request.isUserInRole('DEPARTMENT_REPRESENTATIVE')) && user.status == 'PENDING'}">
                                <form method="POST" action="${pageContext.request.contextPath}/ApproveRejectProfile" style="display: inline;">
                                    <input type="hidden" name="userId" value="${user.id}">
                                    <t:button name="action" value="approve" text="Approve" style="approve"/>
                                    <t:button name="action" value="reject" text="Reject" style="reject"/>
                                </form>
                            </c:if>
                            <c:if test="${pageContext.request.isUserInRole('COMPANY_REPRESENTATIVE') || pageContext.request.isUserInRole('ADMIN') || pageContext.request.isUserInRole('DEPARTMENT_REPRESENTATIVE')}">

                                <form method="POST" action="${pageContext.request.contextPath}/Profile"
                                      style="display: inline;"
                                      onsubmit="return confirm('Are you sure you want to delete this profile? All associated data (positions, applications) will be removed.');">

                                    <input type="hidden" name="userId" value="${user.id}">
                                    <input type="hidden" name="action" value="delete">
                                    <t:button name="action" value="delete" text="Delete" style="delete"/>
                                </form>

                                <t:button text="Edit profile" href="EditCompanyProfile?id=${user.id}"/>
                            </c:if>
                        </div>
                    </div>
                </div>
            </c:otherwise>
        </c:choose>

        <div class="content-grid">
            <div class="main-content">
                <c:choose>
                    <c:when test="${profileDto.isStudent}">
                        <c:choose>
                            <c:when test="${empty student.description}">
                                <p class="no-items">No description posted yet.</p>
                            </c:when>
                            <c:otherwise>
                                <div class="content-section">
                                    <h2 class="section-title">About</h2>
                                    <div class="section-content">
                                        <p>${student.description}</p>
                                    </div>
                                </div>
                            </c:otherwise>
                        </c:choose>
                        <div class="content-section">
                            <h2 class="section-title">Applications</h2>
                            <div class="section-content">
                                <c:choose>
                                    <c:when test="${empty student.applications}">
                                        <p class="no-items">No applications yet.</p>
                                    </c:when>
                                    <c:otherwise>
                                        <div class="items-list">
                                            <c:forEach var="app" items="${student.applications}">
                                                <t:applicationProfileCard positionTitle="${app.positionTitle}"
                                                                          companyName="${app.companyName}"
                                                                          applicationDate="${app.applicationDate}"
                                                                          status="${app.status}"
                                                                          applicationId="${app.id}"/>
                                            </c:forEach>
                                        </div>
                                    </c:otherwise>
                                </c:choose>
                            </div>
                        </div>
                    </c:when>
                    <c:otherwise>
                        <c:if test="${not empty user.companyProfile.description}">
                            <div class="content-section">
                                <h2 class="section-title">About</h2>
                                <div class="section-content">
                                    <p>${user.companyProfile.description}</p>
                                </div>
                            </div>
                        </c:if>

                        <div class="content-section">
                            <h2 class="section-title">Posted Positions</h2>
                            <div class="section-content">
                                <c:choose>
                                    <c:when test="${empty user.positions}">
                                        <p class="no-items">No positions posted yet.</p>
                                    </c:when>
                                    <c:otherwise>
                                        <div class="items-list">
                                            <c:forEach var="position" items="${user.positions}">
                                                <t:positionCard
                                                    positionId="${position.id}"
                                                    title="${position.title}"
                                                    status="${position.status}"
                                                    applicationDeadline="${position.applicationDeadline}"/>
                                            </c:forEach>
                                        </div>
                                    </c:otherwise>
                                </c:choose>
                            </div>
                        </div>
                    </c:otherwise>
                </c:choose>
            </div>

            <aside class="sidebar">
                <c:choose>
                    <c:when test="${profileDto.isStudent}">

                        <s:sidebar title="Student Details">
                            <s:sidebarItem label="year" text="${student.year}"/>
                            <s:sidebarItem label="major" text="${student.major}"/>
                            <s:sidebarItem
                                    label="cv"
                                    text="${student.cv.fileName}"
                                    href="${pageContext.request.contextPath}/ViewCv?id=${student.cv.id}">
                            </s:sidebarItem>
                            <s:sidebarItem label="total applications" text="${student.applications.size()}"/>
                        </s:sidebar>

                    </c:when>
                    <c:otherwise>

                        <s:sidebar title="Company Details">
                            <s:sidebarItem label="company name" text="${user.companyProfile.name}"/>
                            <s:sidebarItem label="domain" text="${user.companyProfile.domain}"/>
                            <s:sidebarItem
                                    label="website"
                                    text="${user.companyProfile.website}"
                                    href="http://${user.companyProfile.website}">
                            </s:sidebarItem>
                            <s:sidebarItem label="contact person" text="${user.firstName} ${user.lastName}"/>
                            <s:sidebarItem
                                    label="email"
                                    text="${user.email}"
                                    href="mailto:${user.email}"/>
                            <s:sidebarItem label="status">
                                <t:statusBadge status="${user.status}"/>
                            </s:sidebarItem>
                           <s:sidebarItem label="posted positions" text="${user.acceptedPositions.size()}"/>
                        </s:sidebar>

                    </c:otherwise>
                </c:choose>
            </aside>
        </div>
    </div>
</t:pageTemplateWithMenu>