<%@ page contentType="text/html;charset=UTF-8" language="java" %>
    <%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
        <%@ taglib uri="http://java.sun.com/jsp/jstl/fmt" prefix="fmt" %>

            <%-- Set language based on session, default to fr --%>
                <fmt:setLocale value="${empty sessionScope.lang ? 'fr' : sessionScope.lang}" />
                <fmt:setBundle basename="messages" />

                <!DOCTYPE html>
                <html lang="${empty sessionScope.lang ? 'fr' : sessionScope.lang}">

                <head>
                    <meta charset="UTF-8">
                    <title>JEE Blog</title>
                    <style>
                        body {
                            font-family: 'Segoe UI', Tahoma, Geneva, Verdana, sans-serif;
                            margin: 0;
                            padding: 0;
                            background-color: #f4f7f6;
                            color: #333;
                        }

                        .container {
                            max-width: 800px;
                            margin: 20px auto;
                            padding: 20px;
                            background: #fff;
                            border-radius: 8px;
                            box-shadow: 0 4px 6px rgba(0, 0, 0, 0.1);
                        }

                        .navbar {
                            background: #0056b3;
                            padding: 10px 20px;
                            display: flex;
                            justify-content: space-between;
                            align-items: center;
                            color: white;
                        }

                        .navbar a {
                            color: white;
                            text-decoration: none;
                            margin-right: 15px;
                            font-weight: bold;
                        }

                        .navbar a:hover {
                            text-decoration: underline;
                        }

                        .navbar-right {
                            display: flex;
                            align-items: center;
                        }

                        .navbar-right select {
                            margin-left: 10px;
                            padding: 5px;
                            border-radius: 4px;
                        }

                        .form-group {
                            margin-bottom: 15px;
                        }

                        .form-group label {
                            display: block;
                            margin-bottom: 5px;
                            font-weight: bold;
                        }

                        .form-group input,
                        .form-group textarea {
                            width: 100%;
                            padding: 10px;
                            border: 1px solid #ccc;
                            border-radius: 4px;
                            box-sizing: border-box;
                        }

                        .btn {
                            padding: 10px 15px;
                            background: #0056b3;
                            color: white;
                            border: none;
                            border-radius: 4px;
                            cursor: pointer;
                            text-decoration: none;
                            display: inline-block;
                        }

                        .btn:hover {
                            background: #004494;
                        }

                        .btn-danger {
                            background: #dc3545;
                        }

                        .btn-danger:hover {
                            background: #c82333;
                        }

                        .alert {
                            padding: 10px;
                            margin-bottom: 15px;
                            border-radius: 4px;
                        }

                        .alert-error {
                            background-color: #f8d7da;
                            color: #721c24;
                            border: 1px solid #f5c6cb;
                        }

                        .alert-success {
                            background-color: #d4edda;
                            color: #155724;
                            border: 1px solid #c3e6cb;
                        }

                        .Article-card {
                            border: 1px solid #ddd;
                            padding: 15px;
                            margin-bottom: 15px;
                            border-radius: 5px;
                        }

                        .Commentaire-section {
                            margin-top: 30px;
                            border-top: 1px solid #eee;
                            padding-top: 20px;
                        }

                        .Commentaire {
                            background: #f9f9f9;
                            padding: 10px;
                            border-radius: 4px;
                            margin-bottom: 10px;
                        }

                        .meta {
                            font-size: 0.85em;
                            color: #777;
                            margin-bottom: 10px;
                        }
                    </style>
                </head>

                <body>

                    <div class="navbar">
                        <div>
                            <a href="Articles">
                                <fmt:message key="nav.home" />
                            </a>
                            <c:if test="${not empty sessionScope.membre}">
                                <a href="Articles">
                                    <fmt:message key="nav.Articles" />
                                </a>
                                <a href="profil">
                                    <fmt:message key="nav.profil" />
                                </a>
                            </c:if>
                        </div>
                        <div class="navbar-right">
                            <c:if test="${not empty sessionScope.membre}">
                                <span style="margin-right: 15px;">👋 ${sessionScope.membre.membrename}</span>
                                <a href="logout">
                                    <fmt:message key="nav.logout" />
                                </a>
                            </c:if>
                            <c:if test="${empty sessionScope.membre}">
                                <a href="login">
                                    <fmt:message key="nav.login" />
                                </a>
                                <a href="inscription">
                                    <fmt:message key="nav.inscription" />
                                </a>
                            </c:if>
                            <form action="language" method="get" style="margin: 0;">
                                <select name="lang" onchange="this.form.submit()">
                                    <option value="fr" ${sessionScope.lang=='fr' ? 'selected' : '' }>🇫🇷
                                        <fmt:message key="nav.fr" />
                                    </option>
                                    <option value="en" ${sessionScope.lang=='en' ? 'selected' : '' }>🇬🇧
                                        <fmt:message key="nav.en" />
                                    </option>
                                </select>
                            </form>
                        </div>
                    </div>

                    <div class="container">
                        <%-- Alerts for error and messages --%>
                            <c:if test="${not empty error}">
                                <div class="alert alert-error">${error}</div>
                            </c:if>
                            <c:if test="${not empty message}">
                                <div class="alert alert-success">${message}</div>
                            </c:if>
