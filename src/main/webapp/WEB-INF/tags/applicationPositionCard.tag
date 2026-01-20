<%@ attribute name="applicantName" %>
<%@ attribute name="applicationDate" %>
<%@ attribute name="status" %>
<%@ attribute name="id" %>


<div class="application-card">
    <div class="app-info-group">
        <span class="student-name-link">
            ${app.applicantName}
        </span>
        <div class="application-meta">
                                                    <span class="app-date">
                                                        Applied on <fmt:formatDate value="${app.applicationDate}"
                                                                                   pattern="dd MMM yyyy"/>
                                                    </span>
            <span style="color: rgba(255,255,255,0.2); margin: 0 5px;">|</span>
            <span class="status-text status-${app.status}">
                ${app.status}
            </span>
        </div>
    </div>

    <a href="ViewApplication?id=${app.id}" class="view-app-btn">
        View Application
    </a>
</div>