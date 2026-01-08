<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@taglib prefix="t" tagdir="/WEB-INF/tags" %>
<%@taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt" %>

<t:pageTemplateWithMenu cssFilename="viewApplication">
    <div class="view-wrapper">
        <header class="application-header">
            <h1>${application.student.firstName} ${application.student.lastName}</h1>
            <p class="at-company">applying for <strong>${application.positionTitle}</strong></p>
        </header>

        <div class="application-layout">

            <main class="chat-area">
                <section class="messages-container">
                    <h2 class="section-title">Conversation</h2>
                    <div class="messages-list">
                        <c:forEach var="msg" items="${application.messages}">
                            <div class="message-wrapper ${msg.senderId == application.student.userId ? 'received' : 'sent'}">
                                <div class="message-bubble">
                                    <p>${msg.content}</p>
                                    <span class="message-time">
                                    <fmt:formatDate value="${msg.sentDate}" pattern="HH:mm"/>
                                </span>
                                </div>
                            </div>
                        </c:forEach>
                    </div>

                    <form class="chat-input-area" method="POST" action="${pageContext.request.contextPath}/SendMessage">
                        <input type="hidden" name="applicationId" value="${application.id}">
                        <textarea name="messageContent" placeholder="Write a message..." required></textarea>
                        <button type="submit" class="send-btn">Trimite</button>
                    </form>
                </section>
            </main>

            <aside class="sidebar">
                <div class="sidebar-card">
                    <h3>Application Details</h3>
                    <div class="detail-item">
                        <label>STATUS</label>
                        <span class="detail-value ${application.applicationStatus.toString().toLowerCase()}">
                                ${application.applicationStatus}
                        </span>
                    </div>

                    <div class="detail-item">
                        <label>APPLICATION DATE</label>
                        <p class="detail-value"><fmt:formatDate value="${application.applicationDate}" pattern="dd MMM yyyy"/></p>
                    </div>

                    <div class="detail-item">
                        <label>FINAL GRADE</label>
                        <p class="detail-value">${application.finalGrade} / 10</p>
                    </div>

                    <div class="detail-item">
                        <label>INTERVIEW SUMMARY</label>
                        <p class="detail-value">${application.interviewSummary}</p>
                    </div>

                    <div class="detail-item">
                        <label>STUDENT EMAIL</label>
                        <p class="detail-value">${application.student.email}</p>
                    </div>

                    <form class="decision-actions" method="POST" action="${pageContext.request.contextPath}/ViewApplication">
                        <input type="hidden" name="applicationId" value="${application.id}">
                        <button type="submit" name="action" value="APPROVE" class="btn-approve">Approve</button>
                        <button type="submit" name="action" value="REJECT" class="btn-reject">Reject</button>
                    </form>
                </div>
            </aside>

        </div>
    </div>
</t:pageTemplateWithMenu>