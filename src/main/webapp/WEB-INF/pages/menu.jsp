<%@taglib prefix="t" tagdir="/WEB-INF/tags" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>

<link rel="stylesheet" type="text/css" href="${pageContext.request.contextPath}/css/tags/navbar.css">
<link rel="stylesheet" type="text/css" href="https://cdn.jsdelivr.net/npm/toastify-js/src/toastify.min.css">
<script type="text/javascript" src="https://cdn.jsdelivr.net/npm/toastify-js"></script>
<script src="https://cdn.jsdelivr.net/npm/sweetalert2@11"></script>

<script>
    var contextRoot = "${pageContext.request.contextPath}";
    var wsUrl = "ws://" + window.location.host + contextRoot + "/ws/admin-notifications";

    const socket = new WebSocket(wsUrl);

    socket.onmessage = function(event) {
        const mesajPrimit = event.data;
        Swal.fire({
            title: 'Notificare Noua!',
            text: mesajPrimit,
            icon: 'info',
            timer: 60000,
            timerProgressBar: true,
            showConfirmButton: true,
            confirmButtonText: 'Am inteles',
            position: 'center',
            customClass: {
                popup: 'glass-popup',
                title: 'glass-title',
                htmlContainer: 'glass-text',
                confirmButton: 'glass-button'
            },
            backdrop: true,
            allowOutsideClick: false
        });
    };

    socket.onopen = function() { console.log("Conectat la sistemul de notificări."); };
</script>

<nav class="navbar">
    <div class="navbar-container">
        <a href="${pageContext.request.contextPath}/">
            <div class="nav-title">Internships</div>
        </a>
        <ul class="nav-links">
            <c:if test ="${!pageContext.request.isUserInRole('ADMIN')}">
                <li class="nav-item">
                    <a href="${pageContext.request.contextPath}/Profile">Profile</a>
                </li>
            </c:if>
            <li class="nav-item">
                <a href="${pageContext.request.contextPath}/ViewInternships?page=1">Internships</a>
            </li>
            <c:if test ="${!pageContext.request.isUserInRole('STUDENT')}">
                <li class="nav-item">
                    <a href="${pageContext.request.contextPath}/ViewStudents?page=1">Students</a>
                </li>
            </c:if>
            <c:if test ="${!pageContext.request.isUserInRole('COMPANY_REPRESENTATIVE')}">
                <li class="nav-item">
                    <a href="${pageContext.request.contextPath}/ViewCompanies?page=1">Companies</a>
                </li>
            </c:if>
            <c:if test ="${pageContext.request.isUserInRole('DEPARTMENT_REPRESENTATIVE') || pageContext.request.isUserInRole('ADMIN')}">
                <li class="nav-item">
                    <a href="${pageContext.request.contextPath}/Settings">Settings</a>
                </li>
            </c:if>
        </ul>
    </div>

    <div class="profile-container">

        <div class="profile-picture-wrapper">
            <span class="profile-initial">
               ${sessionUser.firstName.charAt(0)}
            </span>
            <img src="${pageContext.request.contextPath}/UserPhoto?id=${sessionUser.id}"
                 class="profile-picture"
                 alt="Profile"
                 onerror="this.style.opacity='0';"
            />
        </div>

        <div class="profile-dropdown">
            <c:if test="${!pageContext.request.isUserInRole('ADMIN')}">
                <a class="dropdown-btn profile-link" href="${pageContext.request.contextPath}/Profile">
                    ${sessionUser.firstName} ${sessionUser.lastName}
                </a>
            </c:if>
            <a class="dropdown-btn logout-btn" href="${pageContext.request.contextPath}/Logout">
                Logout
            </a>
        </div>
    </div>
</nav>

<c:if test="${not empty sessionScope.flashMessage}">
    <script>
        document.addEventListener('DOMContentLoaded', function() {
            Swal.fire({
                title: '${sessionScope.flashType == "success" ? "Success!" : "Notice"}',
                text: '${sessionScope.flashMessage}',
                icon: '${sessionScope.flashType}',

                customClass: {
                    popup: 'glass-popup',
                    title: 'glass-title',
                    htmlContainer: 'glass-text',
                    confirmButton: 'glass-button'
                },
                buttonsStyling: false,
                background: 'transparent',
                backdrop: `rgba(0,0,0,0.6)`,
                confirmButtonText: 'OK'
            });
        });
    </script>

    <c:remove var="flashMessage" scope="session" />
    <c:remove var="flashType" scope="session" />
</c:if>