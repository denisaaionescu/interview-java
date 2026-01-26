<%@page contentType="text/html" pageEncoding="UTF-8" %>
<%@taglib prefix="t" tagdir="/WEB-INF/tags" %>
<%@taglib prefix="s" tagdir="/WEB-INF/tags/sidebar" %>
<%@taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt" %>

<t:pageTemplateWithMenu cssFilename="viewApplication">
    <div class="view-wrapper">
        <header class="application-header">
            <a href="${pageContext.request.contextPath}/Profile?id=${application.student.id}"
               class="student-name">${application.student.firstName} ${application.student.lastName}</a>
            <p class="at-company">applying for <strong>${application.positionTitle}</strong></p>
        </header>

        <div class="application-layout">

            <c:set var="currentUser" value="${pageContext.request.remoteUser}"/>
            <c:set var="canSeeChat"
                   value="${currentUser == application.student.email || currentUser == application.company.email}"/>

            <main class="chat-area">
                <section class="messages-container">
                    <h2 class="section-title">Conversation</h2>
                    <div class="messages-list">
                        <c:if test="${canSeeChat}">
                            <c:forEach var="msg" items="${application.messages}">
                                <div class="message-wrapper ${msg.senderId == sessionUser.id ? 'sent' : 'received'}">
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
                            <button type="submit" class="send-btn">Send</button>
                        </c:if>
                    </form>
                </section>
            </main>

            <aside class="sidebar">
                <c:choose>
                    <%--Application Sidebar (for companies)--%>
                    <c:when test="${currentUser != application.student.email}">

                        <s:sidebar title="Application Details">
                            <s:sidebarItem label="status">
                                <t:statusBadge status="${application.status}"/>
                            </s:sidebarItem>
                            <s:sidebarItem
                                    label="student email"
                                    text="${application.student.email}"
                                    href="mailto:${application.student.email}"/>
                            <s:sidebarItem label="student major" text="${application.student.major}"/>
                            <s:sidebarItem label="student year" text="${application.student.year}"/>
                            <s:sidebarItem label="cv" text="${application.student.cv.fileName}"
                                           href="${pageContext.request.contextPath}/ViewCv?id=${application.student.cv.id}"/>
                            <s:sidebarItem label="application date">
                                <fmt:formatDate value="${application.applicationDate}" pattern="dd MMM yyyy"/>
                            </s:sidebarItem>

                            <%-- You can accept/reject/grade a student only if you are the owner of the posted internship --%>
                            <c:choose>
                                <c:when test="${sessionUser.id == application.company.id}">
                                    <c:choose>
                                        <c:when test="${application.status == 'PENDING'}">
                                            <c:if test="${application.interviewSummary != null}">
                                                <s:sidebarItem label="interview summary"
                                                               text="${application.interviewSummary}"/>
                                            </c:if>

                                            <c:if test="${application.interviewSummary == null}">
                                                <form method="POST"
                                                      action="${pageContext.request.contextPath}/EditApplication">
                                                    <input type="hidden" name="applicationId" value="${application.id}">
                                                    <label for="interviewSummary" class="item-label">
                                                        Interview Summary
                                                        <textarea name="interviewSummary" id="interviewSummary"
                                                                  class="dark-textarea"
                                                                  placeholder="Type interview notes..." required
                                                                  style="resize: none;"></textarea>
                                                    </label>
                                                    <s:sidebarButton name="action" type="form-submit" text="Accept"
                                                                     value="Accept"/>
                                                    <s:sidebarButton name="action" type="form-submit" text="Reject"
                                                                     value="Reject"/>
                                                </form>
                                            </c:if>
                                        </c:when>

                                        <c:when test="${application.status == 'APPROVED'}">
                                            <s:sidebarItem label="interview summary"
                                                           text="${application.interviewSummary}"/>
                                            <c:choose>
                                                <c:when test="${application.finalGrade != null}">
                                                    <s:sidebarItem label="final grade"
                                                                   text="${application.finalGrade}"/>
                                                </c:when>
                                                <c:otherwise>
                                                    <form method="POST"
                                                          action="${pageContext.request.contextPath}/GradeStudent">
                                                        <input type="hidden" name="applicationId"
                                                               value="${application.id}">
                                                        <label for="finalGrade" class="item-label">
                                                            Final Grade
                                                            <input type="number" name="finalGrade" id="finalGrade"
                                                                   class="dark-input"
                                                                   placeholder="Enter grade (1-10)" min="1" max="10">
                                                        </label>
                                                        <s:sidebarButton name="grade" type="form-submit"
                                                                         text="Grade Student"/>
                                                    </form>
                                                </c:otherwise>
                                            </c:choose>
                                        </c:when>
                                    </c:choose>
                                </c:when>

                                <%-- Otherwise you are able to see only the results--%>
                                <c:otherwise>
                                    <s:sidebarItem label="interview summary" text="${application.interviewSummary}"/>
                                    <s:sidebarItem label="final grade" text="${application.finalGrade}"/>
                                </c:otherwise>
                            </c:choose>

                        </s:sidebar>

                    </c:when>

                    <%--Company Details Sidebar (for student)--%>
                    <c:otherwise>

                        <s:sidebar title="Application Details">
                            <s:sidebarItem label="status">
                                <t:statusBadge status="${application.status}"/>
                            </s:sidebarItem>
                            <s:sidebarItem label="application date">
                                <fmt:formatDate value="${application.applicationDate}" pattern="dd.MM.yyyy"/>
                            </s:sidebarItem>
                            <s:sidebarItem label="interview summary" text="${application.interviewSummary}"/>
                            <s:sidebarItem label="final grade" text="${application.finalGrade}"/>
                            <s:sidebarItem
                                    label="company name"
                                    href="${pageContext.request.contextPath}/Profile?id=${application.company.id}"
                                    text="${application.company.companyName}"/>
                            <s:sidebarItem label="company representative"
                                           text="${application.company.firstName} ${application.company.lastName}"/>
                            <s:sidebarItem label="representative email" text="${application.company.email}"
                                           href="mailto:${application.company.email}"/>
                        </s:sidebar>

                    </c:otherwise>
                </c:choose>
            </aside>
        </div>
    </div>
</t:pageTemplateWithMenu>
