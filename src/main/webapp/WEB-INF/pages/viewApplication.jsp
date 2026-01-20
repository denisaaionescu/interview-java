<%@page contentType="text/html" pageEncoding="UTF-8" %>
<%@taglib prefix="t" tagdir="/WEB-INF/tags" %>
<%@taglib prefix="s" tagdir="/WEB-INF/tags/sidebar" %>
<%@taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt" %>

<t:pageTemplateWithMenu cssFilename="viewApplication">
    <div class="view-wrapper">
        <header class="application-header">
            <h1 class="student-name">${user.firstName} ${user.lastName}</h1>
            <p class="at-company">applying for <strong>${application.positionTitle}</strong></p>
        </header>

        <div class="application-layout">

            <c:set var="currentUser" value="${pageContext.request.remoteUser}" />
            <c:set var="canSeeChat" value="${currentUser == application.student.email || currentUser == application.company.email}" />

            <main class="chat-area">
                <section class="messages-container">
                    <h2 class="section-title">Conversation</h2>
                    <div class="messages-list">
                        <c:if test="${canSeeChat}">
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
                        <c:if test="${canSeeChat}">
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

                        <s:sidebar title="Application Details">
                            <s:sidebarItem label="status">
                                <t:statusBadge status="${application.status}"/>
                            </s:sidebarItem>
                            <s:sidebarItem
                                    label="student email"
                                    value="${application.student.email}"
                                    href="mailto:${application.student.email}"/>
                            <s:sidebarItem label="student major" value="${application.student.major}"/>
                            <s:sidebarItem label="student year" value="${application.student.year}"/>
                            <s:sidebarItem label="student description" value="${application.student.description}"/>
                            <s:sidebarItem label="cv" value="${application.student.cv.fileName}"
                                           href="${pageContext.request.contextPath}/ViewCv?id=${application.student.cv.id}"/>
                            <s:sidebarItem label="application date">
                                <fmt:formatDate value="${application.applicationDate}" pattern="dd MMM yyyy"/>
                            </s:sidebarItem>
                            <c:choose>

                                <c:when test="${application.applicationStatus == 'PENDING'}">
                                    <c:if test="${application.interviewSummary != null}">
                                        <s:sidebarItem label="interview summary"
                                                       value="${application.interviewSummary}"/>
                                    </c:if>
                                    <c:if test="${application.interviewSummary == null}">
                                        <form method="POST" action="${pageContext.request.contextPath}/EditApplication">
                                            <input type="hidden" name="applicationId" value="${application.id}">
                                            <textarea name="interviewSummary" class="dark-textarea"
                                                      placeholder="Type interview notes..." required>
                                            </textarea>
                                            <s:sidebarButton name="accept" type="form-submit" text="Accept"/>
                                            <s:sidebarButton name="reject" type="form-submit" text="Reject"/>
                                        </form>
                                    </c:if>
                                </c:when>

                                <c:when test="${application.applicationStatus == 'APPROVED'}">
                                    <s:sidebarItem label="interview summary" value="${application.interviewSummary}"/>
                                    <form metho="POST" action="${pageContext.request.contextPath}/EditApplication">
                                        <input type="hidden" name="applicationId" value="${application.id}">
                                        <input type="number" name="finalGrade" class="dark-input"
                                               placeholder="Enter grade (1-10)" min="1" max="10">
                                        <s:sidebarButton name="grade" type="form-submit" text="Grade Student"/>
                                    </form>
                                </c:when>

                            </c:choose>
                        </s:sidebar>

                    </c:when>

                    <%--Company Details Sidebar (for students)--%>
                    <c:otherwise>

                        <s:sidebar title="Application Details">
                            <s:sidebarItem label="status">
                                <t:statusBadge status="${application.status}"/>
                            </s:sidebarItem>
                            <s:sidebarItem label="application date">
                                <fmt:formatDate value="${application.applicationDate}" pattern="dd MMM yyyy"/>
                            </s:sidebarItem>
                            <s:sidebarItem label="interview summary" value="${application.interviewSummary}"/>
                            <s:sidebarItem label="final grade" value="${application.finalGrade}"/>
                            <s:sidebarItem label="company name" value="${user.company.name}"/>
                            <s:sidebarItem label="company domain" value="${user.company.domain}"/>
                            <s:sidebarItem label="company representative" value="${user.firstName} ${user.lastName}"/>
                            <s:sidebarItem label="representative email" value="${user.email}"
                                           href="mailto:${user.email}"/>
                        </s:sidebar>

                    </c:otherwise>
                </c:choose>
            </aside>
        </div>
    </div>
</t:pageTemplateWithMenu>
