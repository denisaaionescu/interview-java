<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@taglib prefix="t" tagdir="/WEB-INF/tags" %>
<%@taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>

<t:pageTemplate pageTitle="Login">

    <style>
        /* Definim animația numită "rotire-infinita" */
        @keyframes rotire-infinita {
            from {
                transform: rotate(0deg);
            }
            to {
                transform: rotate(360deg);
            }
        }
        @font-face {
            font-family: 'Surgena'; /* Îi dăm numele pe care îl vom folosi */
            /* Calea dinamică, exact ca la imagine */
            <%--src: url('${pageContext.request.contextPath}/assets/Surgena-Bold.ttf') format('truetype');--%>
            src: url('${pageContext.request.contextPath}/assets/Surgena-Bold.ttf') format('truetype');
            font-weight: bold;
            font-style: normal;
        }
        /* Resetare și stiluri globale */
        body {
            background-color: #000000; /* Pagina neagră în spate */
            margin: 0;
            padding: 0;
            font-family: 'Surgena', sans-serif;
            overflow: hidden; /* Fără bare de derulare */
        }

        /* Containerul care ocupă tot ecranul peste template */
        .split-screen-container {
            position: fixed;
            top: 0;
            left: 0;
            width: 100%;
            height: 100%;
            display: flex; /* Așază div-urile unul lângă altul */
            z-index: 100; /* Se asigură că stă peste orice alt element din template */
        }

        /* --- Partea STÂNGĂ (Albă) --- */
        /* --- Partea STÂNGĂ (Actualizată) --- */
        .left-panel {
            flex: 1;
            background-color: #000000; /* Fundal Negru */
            color: #ffffff; /* Text Alb */

            display: flex;
            flex-direction: column;
            justify-content: center;
            padding: 0 80px;

            /* Border-ul subțire (opțional, l-am păstrat de data trecută) */
            border-right: 1px solid #FFFFFF8C;
            border-radius: 30px;

            /* --- EFECTUL CERUT --- */
            /* 24px (axa X), 0px (axa Y), 24px (rază blur), Alb 25% */
            box-shadow: 6px 0 24px rgba(255, 255, 255, 0.25);

            /* --- FOARTE IMPORTANT --- */
            /* Ridicăm panoul stâng ca să stea DEASUPRA celui drept,
               altfel umbra va fi ascunsă sub imagine */
            position: relative;
            z-index: 10;
        }

        /* --- Partea DREAPTĂ (Gri) --- */
        .right-panel {
            flex: 2; /* Ocupă 50% */
            background-color: #000000; /* Gri */
            display: flex;
            align-items: center;
            justify-content: center;
            position: relative;
        }

        /* Imaginea din dreapta (Opțional, dacă vrei să acopere gri-ul) */
        .right-panel img {
            width: 100%;
            height: 100%;
            object-fit: cover;

            /* AICI ESTE MAGIA: */
            /* Numele animației | Durata (60s) | Tipul mișcării (linear) | Repetiție (infinit) */
            animation: rotire-infinita 60s linear infinite;
        }
        /* --- Stiluri Formular (Adaptate pentru fundal alb) --- */
        h1 {
            font-size: 2.5rem;
            font-weight: 700;
            margin-bottom: 20px;
            color: #ffffff;
        }

        .subtext {
            color: #666;
            margin-bottom: 10px;
            font-size: 1rem;
        }

        label {
            font-weight: 600;
            font-size: 0.9rem;
            color: #333;
            margin-bottom: 8px;
            display: block;
            margin-top: 20px;
        }

        /* Input-uri pe fundal alb */
        .custom-input {
            width: 100%;
            padding: 15px;
            background-color: #FFFFFF1A;
            border: 1px solid #FFFFFF8C;
            border-radius: 20px;
            font-size: 1rem;
            color: #ffffff;
            box-sizing: border-box;
            outline: none;
        }

        .custom-input:focus {
            background-color: #fff;
            border-color: #000;
            color:#000000;
        }

        /* Buton Sign In (Negru) */
        .btn-submit {
            width: 100%;
            padding: 15px;
            margin-top: 40px;
            background-color: #000000;
            color: #ffffff;
            border: none;
            border-radius: 8px;
            font-weight: bold;
            font-size: 1rem;
            cursor: pointer;
            transition: opacity 0.3s;
        }

        .btn-submit:hover {
            opacity: 0.8;
        }

        /* Link Create Account */
        .company-section {
            margin-top: 30px;
            text-align: left;
        }

        .btn-link {
            background: none;
            border: none;
            color: #000;
            font-weight: bold;
            cursor: pointer;
            padding: 0;
            font-size: 1rem;
            text-decoration: underline;
        }

        /* Responsive - Pe mobil devine o singură coloană */
        @media (max-width: 900px) {
            .split-screen-container { flex-direction: column; overflow-y: auto; }
            .left-panel { padding: 40px; min-height: 100vh; }
            .right-panel { display: none; } /* Ascundem gri-ul pe mobil */
        }
    </style>

    <div class="split-screen-container">

        <div class="left-panel">
            <span class="subtext">Let’s explore with zikuya for discover</span>
            <h1>LOGIN TO YOUR ACCOUNT </h1>
            <form class="form-signin" method="POST" action="j_security_check">

                <label for="username">Email</label>
                <input type="text" id="username" name="j_username" class="custom-input" placeholder="Enter your email" required autofocus />

                <label for="password">Password</label>
                <input type="password" id="password" name="j_password" class="custom-input" placeholder="Enter your password" required />

                <button class="btn-submit" type="submit">Sign in</button>
            </form>

            <div class="company-section">
                <span>Don't have an account?</span>
                <a href="register.jsp">
                    <button class="btn-link" type="button">Sign up for free</button>
                </a>
            </div>
        </div>

        <div class="right-panel">
            <img src="${pageContext.request.contextPath}/assets/4.png" alt="Abstract">
        </div>

    </div>

</t:pageTemplate>