<%@page contentType="text/html" pageEncoding="UTF-8" %>
<%@taglib prefix="t" tagdir="/WEB-INF/tags" %>
<%@taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt" %>

<t:pageTemplateWithMenu cssFilename="viewApplication">
    <div class="view-wrapper">
        <header class="application-header">
            <h1 class="student-name">${user.firstName} ${user.lastName}</h1>
            <p class="at-company">applying for <strong>${application.positionTitle}</strong></p>
        </header>

        <div class="application-layout">

            <main class="chat-area">
                <section class="messages-container">
                    <h2 class="section-title">Conversation</h2>
                    <div class="messages-list">
                        <c:if test="${!pageContext.request.isUserInRole('DEPARTMENT_REPRESENTATIVE')}">
                            <c:forEach var="msg" items="${application.messages}">
                                <div class="message-wrapper ${msg.senderId == user.id ? 'received' : 'sent'}">
                                    <div class="message-bubble">
                                        <p>${msg.content}</p>
                                        <span class="message-time">
                                            <fmt:formatDate value="${msg.sentDate}" pattern="HH:mm"/>
                                        </span>
                                    </div>
                                </div>
                            </c:forEach>
                        </c:if>
                    </div>

                    <form class="chat-input-area" method="POST" action="${pageContext.request.contextPath}/SendMessage">
                        <input type="hidden" name="applicationId" value="${application.id}">
                        <c:if test="${!pageContext.request.isUserInRole('DEPARTMENT_REPRESENTATIVE')}">
                            <textarea name="messageContent" placeholder="Write a message..." required></textarea>
                            <button type="submit" class="send-btn"
                                    <c:if test="${pageContext.request.isUserInRole('STUDENT') && empty application.messages}">
                                        disabled title="Students cannot start the conversation"
                                    </c:if>
                            >
                                Send
                            </button>
                        </c:if>
                    </form>
                </section>
            </main>

            <aside class="sidebar">
                <c:choose>
                    <%--Application Sidebar (for companies)--%>
                    <c:when test="${!pageContext.request.isUserInRole('STUDENT')}">

                        <t:sidebar title="Application Details">
                            <t:sidebarItem label="status">
                                <t:statusBadge status="${application.applicationStatus}"/>
                            </t:sidebarItem>
                            <t:sidebarItem
                                    label="student email"
                                    value="${user.email}"
                                    href="mailto:${user.email}"/>
                            <t:sidebarItem label="student major" value="${application.student.major}"/>
                            <t:sidebarItem label="student year" value="${application.student.year}"/>
                            <t:sidebarItem label="student description" value="${application.student.description}"/>
                            <t:sidebarItem label="cv" value="${application.student.cv.fileName}"
                                           href="${pageContext.request.contextPath}/ViewCv?id=${application.student.cv.id}"/>
                            <t:sidebarItem label="application date">
                                <fmt:formatDate value="${application.applicationDate}" pattern="dd MMM yyyy"/>
                            </t:sidebarItem>

                            <c:choose>

                                <c:when test="${application.applicationStatus == 'PENDING'}">
                                    <c:if test="${application.interviewSummary != null}">
                                        <t:sidebarItem label="interview summary"
                                                       value="${application.interviewSummary}"/>
                                    </c:if>
                                    <c:if test="${application.interviewSummary == null}}">
                                        <form method="POST" action="${pageContext.request.contextPath}/EditApplication">
                                            <input type="hidden" name="applicationId" value="${application.id}">
                                            <textarea name="interviewSummary" class="dark-textarea"
                                                      placeholder="Type interview notes..." required>
                                                        </textarea>
                                            <t:sidebarButton value="form-submit"/>
                                            <t:sidebarButton value="Reject" type="form-submit"/>
                                        </form>
                                    </c:if>
                                </c:when>

                                <c:when test="${application.applicationStatus == 'APPROVED'}">
                                    <t:sidebarItem label="interview summary" value="${application.interviewSummary}"/>
                                    <form metho="POST" action="${pageContext.request.contextPath}/EditApplication">
                                        <input type="hidden" name="applicationId" value="${application.id}">
                                        <input type="number" name="finalGrade" class="dark-input"
                                               placeholder="Enter grade (1-10)" min="1" max="10">
                                        <t:sidebarButton value="Submit Grade" type="form-submit"/>
                                    </form>
                                </c:when>

                            </c:choose>
                        </t:sidebar>
                    </c:when>
                    <%--Company Details Sidebar (for students)--%>
                    <c:otherwise>

                        <t:sidebar title="Application Details">
                            <t:sidebarItem label="status">
                                <t:statusBadge status="${application.applicationStatus}"/>
                            </t:sidebarItem>
                            <t:sidebarItem label="application date">
                                <fmt:formatDate value="${application.applicationDate}" pattern="dd MMM yyyy"/>
                            </t:sidebarItem>
                            <t:sidebarItem label="interview summary" value="${application.interviewSummary}"/>
                            <t:sidebarItem label="final grade" value="${application.finalGrade}"/>
                            <t:sidebarItem label="company name" value="${user.companyProfile.name}"/>
                            <t:sidebarItem label="company domain" value="${user.companyProfile.domain}"/>
                            <t:sidebarItem label="company representative" value="${user.firstName} ${user.lastName}"/>
                            <t:sidebarItem label="representative email" value="${user.email}"
                                           href="mailto:${user.email}"/>
                        </t:sidebar>

                    </c:otherwise>
                </c:choose>
            </aside>
        </div>
    </div>
</t:pageTemplateWithMenu>
