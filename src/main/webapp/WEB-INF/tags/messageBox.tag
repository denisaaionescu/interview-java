<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>

<script src="https://cdn.jsdelivr.net/npm/sweetalert2@11"></script>

<c:if test="${not empty sessionScope.message}">
    <script>
        document.addEventListener('DOMContentLoaded', function() {
            var rawMessage = '${sessionScope.message}';
            var firstChar = rawMessage.charAt(0);
            var title, icon, text;

            if (firstChar === 'E') {
                title = 'Error!';
                icon = 'error';
                text = rawMessage.substring(6);
            } else if (firstChar === 'I') {
                title = 'Info';
                icon = 'info';
                text = rawMessage.substring(5);
            }

            Swal.fire({
                title: title,
                text: text,
                icon: icon,
                customClass: {
                    popup: 'glass-popup',
                    title: 'glass-title',
                    htmlContainer: 'glass-text',
                    confirmButton: 'glass-button'
                },
                buttonsStyling: false,
                background: 'transparent',
                backdrop: 'rgba(0,0,0,0.6)',
                confirmButtonText: 'OK'
            });
        });
    </script>

    <c:remove var="message" scope="session" />
</c:if>