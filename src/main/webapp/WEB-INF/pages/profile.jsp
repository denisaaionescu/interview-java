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
                            <div class="profile-subtitle">${student.email}</div>
                        </div>
                        <div class="profile-actions">
                            <c:if test="${pageContext.request.isUserInRole('DEPARTMENT_REPRESENTATIVE')}">
                                <form action="${pageContext.request.contextPath}/Profile" method="post" class="assign-form">
                                    <input type="hidden" name="action" value="assign"/>
                                    <input type="hidden" name="studentId" value="${student.id}"/>
                                    <select name="positionId" class="position-select">
                                        <%-- TODO: Replace mock data with real positions from departmentPositions --%>
                                        <%--
                                        <c:forEach var="position" items="${departmentPositions}">
                                            <option value="${position.id}">${position.title}</option>
                                        </c:forEach>
                                        --%>
                                        <option value="1">Software Developer Intern</option>
                                        <option value="2">Data Analyst Intern</option>
                                        <option value="3">QA Engineer Intern</option>
                                    </select>
                                    <button type="submit" class="default-btn">Assign</button>
                                </form>
                            </c:if>
                            <c:if test="${pageContext.request.isUserInRole('ADMIN') || pageContext.request.isUserInRole('DEPARTMENT_REPRESENTATIVE') || pageContext.request.isUserInRole('STUDENT')}">
                                <t:button text="Edit profile" href="EditStudentProfile" cssClass="default-btn"/>
                            </c:if>

                        </div>
                    </div>
                </div>
            </c:when>
            <c:otherwise>
                <div class="profile-header profile-header-company">
                    <div class="profile-header-left">
                        <div class="title-button">
                            <h1 class="profile-title">${user.firstName} ${user.lastName}</h1>
                            <div class="profile-actions">
                                <c:if test="${(pageContext.request.isUserInRole('ADMIN') || pageContext.request.isUserInRole('DEPARTMENT_REPRESENTATIVE')) && user.status == 'PENDING'}">
                                    <form method="POST" action="${pageContext.request.contextPath}/Profile" style="display: inline;">
                                        <input type="hidden" name="action" value="approve">
                                        <input type="hidden" name="userId" value="${user.id}">
                                        <button type="submit" class="default-btn accept">Accept</button>
                                    </form>
                                    <form method="POST" action="${pageContext.request.contextPath}/Profile" style="display: inline;">
                                        <input type="hidden" name="action" value="reject">
                                        <input type="hidden" name="userId" value="${user.id}">
                                        <button type="submit" class="default-btn reject">Reject</button>
                                    </form>
                                </c:if>
                                <c:if test="${pageContext.request.isUserInRole('COMPANY_REPRESENTATIVE') || pageContext.request.isUserInRole('ADMIN') || pageContext.request.isUserInRole('DEPARTMENT_REPRESENTITIVE')}">
                                    <t:button icon="delete" text="Delete" href="Companies"/>
                                    <t:button text="Edit profile" href="EditCompanyProfile" icon="edit"/>
                                </c:if>
                            </div>
                        </div>
                        <div class="profile-subtitle">${user.companyProfile.domain}</div>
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
                                                <t:application positionTitle="${app.positionTitle}"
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
                                                <div class="item-card">
                                                    <div class="item-header">
                                                        <a href="ViewInternship?id=${position.id}" class="item-title">
                                                                ${position.title}
                                                        </a>
                                                        <span class="status-badge status-${position.status}">
                                                                ${position.status}
                                                        </span>
                                                    </div>
                                                    <div class="item-meta">
                                                        <span class="item-deadline">
                                                            Deadline: <fmt:formatDate
                                                                value="${position.applicationDeadline}"
                                                                pattern="dd MMM yyyy"/>
                                                        </span>
                                                    </div>
                                                    <a href="ViewInternship?id=${position.id}" class="view-item-btn">
                                                        View Position
                                                    </a>
                                                </div>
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
                            <s:sidebarItem label="year" value="${student.year}"/>
                            <s:sidebarItem label="major" value="${student.major}"/>
                            <s:sidebarItem
                                    label="cv"
                                    value="${student.cv.fileName}"
                                    href="${pageContext.request.contextPath}/ViewCv?id=${student.cv.id}">
                            </s:sidebarItem>
                            <s:sidebarItem label="total applications" value="${student.applications.size()}"/>
                        </s:sidebar>

                    </c:when>
                    <c:otherwise>

                        <s:sidebar title="Company Details">
                            <s:sidebarItem label="company name" value="${user.companyProfile.name}"/>
                            <s:sidebarItem label="domain" value="${user.companyProfile.domain}"/>
                            <s:sidebarItem
                                    label="website"
                                    value="${user.companyProfile.website}"
                                    href="http://${user.companyProfile.website}">
                            </s:sidebarItem>
                            <s:sidebarItem label="contact person" value="${user.firstName} ${user.lastName}"/>
                            <s:sidebarItem
                                    label="email"
                                    value="${user.email}"
                                    href="mailto:${user.email}"/>
                            <s:sidebarItem label="status">
                                <t:statusBadge status="${user.status}"/>
                            </s:sidebarItem>
                            <s:sidebarItem label="posted positions" value="${positions.size()}"/>
                        </s:sidebar>

                    </c:otherwise>
                </c:choose>
            </aside>
        </div>
    </div>
</t:pageTemplateWithMenu>