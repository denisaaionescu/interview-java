<%@ taglib prefix="fmt" uri="jakarta.tags.fmt" %>
<%@ taglib prefix="t" tagdir="/WEB-INF/tags" %>
<%@ attribute name="applicantName" %>
<%@ attribute name="applicationDate" type="java.util.Date" %>
<%@ attribute name="status" %>
<%@ attribute name="id" %>


<div class="application-card">
    <div class="app-info-group">
        <span class="student-name-link">
            ${applicantName}
        </span>
        <div class="application-meta">
           <span class="app-date">
               Applied on <fmt:formatDate value="${applicationDate}" pattern="dd MMM yyyy"/>
           </span>
            <span style="color: rgba(255,255,255,0.2); margin: 0 5px;">|</span>
            <span class="status-text status-${status}">
                ${status}
            </span>
        </div>
    </div>

    <t:button text="View Application" href="ViewApplication?id=${id}"/>
</div>