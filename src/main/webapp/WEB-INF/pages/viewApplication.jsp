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

            <c:choose>
                <%--Application Sidebar (for companies)--%>
                <%--TODO--%>
                <c:when test="${!pageContext.request.isUserInRole('STUDENT')}">

                    <aside class="sidebar">
                        <div class="sidebar-card">
                            <h3>Application Details</h3>
                            <div class="detail-item">
                                <label>STATUS</label>
                                <span class="detail-value status-text ${application.applicationStatus.toString().toUpperCase()}">
                                        ${application.applicationStatus}
                                </span>
                            </div>

                            <div class="detail-item">
                                <label>STUDENT EMAIL</label>
                                <p class="detail-value">${user.email}</p>
                            </div>

                            <div class="detail-item">
                                <label>STUDENT MAJOR</label>
                                <p class="detail-value">${application.student.major}</p>
                            </div>

                            <div class="detail-item">
                                <label>STUDENT YEAR</label>
                                <p class="detail-value">${application.student.year}</p>
                            </div>

                            <div class="detail-item">
                                <label>STUDENT DESCRIPTION</label>
                                <p class="detail-value">${application.student.description}</p>
                            </div>

                                <%--TODO: link for cv--%>
                            <div class="detail-item">
                                <label>CV</label>
                                <p class="detail-value file-link"><a
                                        href="${pageContext.request.contextPath}/ViewCv?id=${user.id}">Download
                                    CV</a></p>
                            </div>

                            <div class="detail-item">
                                <label>APPLICATION DATE</label>
                                <p class="detail-value"><fmt:formatDate value="${application.applicationDate}"
                                                                        pattern="dd MMM yyyy"/></p>
                            </div>

                            <div class="detail-item">
                                <form class="decision-actions" method="POST"
                                      action="${pageContext.request.contextPath}/ViewApplication">
                                    <input type="hidden" name="applicationId" value="${application.id}">

                                    <div class="detail-item">
                                        <label>INTERVIEW SUMMARY</label>
                                        <c:choose>
                                            <c:when test="${application.interviewSummary != null}">
                                                <p class="summary-text">${application.interviewSummary}</p>
                                                <input type="hidden" name="interviewSummary"
                                                       value="${application.interviewSummary}">
                                            </c:when>
                                            <c:otherwise>
                                                <textarea name="interviewSummary" class="dark-textarea"
                                                          placeholder="Type interview notes..." required></textarea>
                                            </c:otherwise>
                                        </c:choose>
                                    </div>

                                    <div class="detail-item">
                                        <label>FINAL GRADE</label>
                                        <c:choose>
                                            <c:when test="${application.finalGrade != null}">
                                                <p class="grade-text">${application.finalGrade} / 10</p>
                                                <input type="hidden" name="finalGrade"
                                                       value="${application.finalGrade}">
                                            </c:when>
                                            <c:otherwise>
                                                <input type="number" name="finalGrade" class="dark-input"
                                                       placeholder="Enter grade (1-10)" min="1" max="10">
                                            </c:otherwise>
                                        </c:choose>
                                    </div>

                                    <div class="action-buttons-container">
                                        <button type="submit" name="action" value="APPROVE" class="btn">Approve</button>
                                        <button type="submit" name="action" value="REJECT" class="btn">Reject</button>
                                    </div>
                                </form>

                            </div>
                        </div>
                    </aside>

                </c:when>

                <%--Company Details Sidebar (for students)--%>
                <c:otherwise>
                    <aside class="sidebar">
                        <div class="sidebar-card">
                            <h3>Application Details</h3>

                            <div class="detail-item">
                                <label>STATUS</label>
                                <span class="detail-value status-text ${application.applicationStatus.toString().toUpperCase()}">
                                        ${application.applicationStatus}
                                </span>
                            </div>

                            <div class="detail-item">
                                <label>APPLICATION DATE</label>
                                <p class="detail-value"><fmt:formatDate value="${application.applicationDate}"
                                                                        pattern="dd MMM yyyy"/></p>
                            </div>

                            <div class="detail-item">
                                <label>INTERVIEW SUMMARY</label>
                                <span class="detail-value">${application.interviewSummary}</span>
                            </div>

                            <div class="detail-item">
                                <label>FINAL GRADE</label>
                                <span class="detail-value">${application.finalGrade}</span>
                            </div>

                            <div class="detail-item">
                                <label>COMPANY NAME</label>
                                <span class="detail-value">${user.company.representativeFirstName} ${user.company.representativeLastName}</span>
                            </div>

                            <div class="detail-item">
                                <label>COMPANY DOMAIN</label>
                                <span class="detail-value">${user.company.domain}</span>
                            </div>

                            <div class="detail-item">
                                <label>COMPANY REPRESENTATIVE</label>
                                <span class="detail-value">${user.firstName} ${user.lastName}</span>
                            </div>

                            <div class="detail-item">
                                <label>REPRESENTATIVE EMAIL</label>
                                <span class="detail-value">${user.email}</span>
                            </div>
                        </div>
                    </aside>
                </c:otherwise>

            </c:choose>

        </div>
    </div>
</t:pageTemplateWithMenu>
