<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@taglib prefix="t" tagdir="/WEB-INF/tags" %>
<%@taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>

<t:pageTemplateWithMenu pageTitle="Profile">
    <div class="work">
        <div class="profile-container-info">
            <div class="circle-name">
                <p>ID</p>
            </div>
            <div class="name_details">
                <h3>Ionescu Denisa Andreea</h3>
                <div class="details">
                    <div class="specialization">
                        <i class="fa-solid fa-graduation-cap"></i>
                        <p>Calculatoare</p>
                    </div>
                    <div class="specialization">
                        <i class="fa-solid fa-graduation-cap"></i>
                        <p>An III</p>
                    </div>
                    <div class="specialization">
                        <i class="fa-solid fa-envelope"></i>
                        <p>denisaandreea.ionescu@ulbsibiu.ro</p>
                    </div>
                </div>
            </div>
        </div>
    </div>


    <div class="documents-section">
        <h2 class="documents-title">Documente</h2>

        <div class="documents-list">

            <div class="document-item">
                <div class="document-icon">
                    <i class="fa-solid fa-download"></i>
                </div>
                <span class="document-name">CV_Ionescu Denisa</span>
            </div>


            <label for="file-upload" class="upload-document">
                <div class="upload-icon">
                    <i class="fa-solid fa-download"></i>
                </div>
                <span class="upload-text">Upload a document</span>
            </label>
            <input id="file-upload" type="file" style="display: none;" accept=".pdf,.doc,.docx">
        </div>
    </div>
</t:pageTemplateWithMenu>