<%@taglib prefix="t" tagdir="/WEB-INF/tags" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>

<link rel="stylesheet" type="text/css" href="${pageContext.request.contextPath}/css/tags/navbar.css">
<c:if test="${pageContext.request.isUserInRole('ADMIN')}">
    <link rel="stylesheet" type="text/css" href="https://cdn.jsdelivr.net/npm/toastify-js/src/toastify.min.css">
    <script type="text/javascript" src="https://cdn.jsdelivr.net/npm/toastify-js"></script>
</c:if>

<c:if test="${pageContext.request.isUserInRole('ADMIN')}">
    <script src="https://cdn.jsdelivr.net/npm/sweetalert2@11"></script>

    <script>
        // 2. Conectarea la WebSocket (Rămâne neschimbată, ea asigură comunicarea cu colegii)
        var contextRoot = "${pageContext.request.contextPath}";
        var wsUrl = "ws://" + window.location.host + contextRoot + "/ws/admin-notifications";

        const socket = new WebSocket(wsUrl);

        // 3. Când vine mesajul de la server...
        socket.onmessage = function(event) {
            const mesajPrimit = event.data;

            // ... Afișăm fereastra mare cu SweetAlert2
            Swal.fire({
                title: 'Notificare Noua!',
                text: mesajPrimit,
                icon: 'info',               // Poate fi 'success', 'error', 'warning', 'info'
                timer: 60000,               // Dispare singur după 1 minut (60000 ms)
                timerProgressBar: true,     // Arată o bară de progres jos
                showConfirmButton: true,    // Buton de "OK"
                confirmButtonText: 'Am inteles',
                position: 'center',         // Apare pe mijloc (sau 'top-end' pt colț)
                backdrop: true,             // Întunecă fundalul ca să iasă în evidență
                allowOutsideClick: false    // Nu o poți închide dând click aiurea, trebuie să vezi mesajul
            });
        };

        socket.onopen = function() { console.log("Conectat la sistemul de notificări."); };
    </script>

</c:if>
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
            <c:if test ="${!pageContext.request.isUserInRole('DEPARTMENT_REPRESENTATIVE') || !pageContext.request.isUserInRole('ADMIN')}">
                <li class="nav-item">
                    <a href="${pageContext.request.contextPath}/Settings">Settings</a>
                </li>
            </c:if>
        </ul>
    </div>

    <div class="profile-container">

        <div class="profile-picture-wrapper">
            <span class="profile-initial">
               ${user.firstName.charAt(0)}
                M
            </span>
            <img src="${pageContext.request.contextPath}/UserPhoto?id=${user.id}"
                 class="profile-picture"
                 alt="Profile"
                 onerror="this.style.opacity='0';"
            />
        </div>

        <div class="profile-dropdown">
            <c:if test="${!pageContext.request.isUserInRole('ADMIN')}">
                <a class="dropdown-btn profile-link" href="${pageContext.request.contextPath}/Profile">
                        ${user.firstName} ${user.lastName}
                </a>
            </c:if>
            <a class="dropdown-btn logout-btn" href="${pageContext.request.contextPath}/Logout">
                Logout
            </a>
        </div>
    </div>
</nav>