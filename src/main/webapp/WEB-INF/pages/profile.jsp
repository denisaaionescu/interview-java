<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@taglib prefix="t" tagdir="/WEB-INF/tags" %>
<%@taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>

<t:pageTemplateWithMenu cssFilename="profile">
    <div class="profile-container">
        <div class="profile-header">
            <div class="avatar">ID</div>
            <div class="user-details">
                <h2>Ionescu Denisa Andreea</h2>
                <div class="user-meta">
                    <div class="meta-item">
                        <i class="fa-solid fa-graduation-cap"></i>
                        <span>Calculatoare</span>
                    </div>
                    <div class="meta-item">
                        <i class="fa-solid fa-graduation-cap"></i>
                        <span>An III</span>
                    </div>
                    <div class="meta-item">
                        <i class="fa-solid fa-envelope"></i>
                        <span>denisaandreea.ionescu@ulbsibiu.ro</span>
                    </div>
                </div>
            </div>
        </div>
        <div class="content-grid">
            <div class="card">
                <h3>Aplicații</h3>

                <div class="applications-list">
                    <div class="application-item">
                        <div class="app-header">
                            <h4>Backend Developer</h4>
                            <span class="badge pending">Pending</span>
                        </div>
                        <p class="company">Visma</p>
                    </div>

                    <div class="application-item">
                        <div class="app-header">
                            <h4>Java Developer</h4>
                            <span class="badge interview">Interview</span>
                        </div>
                        <p class="company">Agile Freaks</p>
                    </div>
                    <div class="application-item">
                        <div class="app-header">
                            <h4>Full Stack Developer</h4>
                            <span class="badge rejected">Rejected</span>
                        </div>
                        <p class="company">NXP</p>
                    </div>
                </div>
            </div>
            <div class="card documents-card">
                <h3>Documente</h3>
                <div class="documents-list">
                    <div class="document-item">
                        <i class="fa-solid fa-download"></i>
                        <span>CV_Ionescu Denisa</span>
                    </div>
                    <label for="file-upload" class="upload-area">
                        <i class="fa-solid fa-download"></i>
                        <span>Upload a document</span>
                    </label>
                    <input id="file-upload" type="file" style="display: none;" accept=".pdf,.doc,.docx">
                </div>
            </div>
        </div>
    </div>
</t:pageTemplateWithMenu>