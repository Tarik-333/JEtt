<jsp:include page="header.jsp" />
<%@ taglib uri="http://java.sun.com/jsp/jstl/fmt" prefix="fmt" %>
    <fmt:setLocale value="${empty sessionScope.lang ? 'fr' : sessionScope.lang}" />
    <fmt:setBundle basename="messages" />

    <h2>
        <fmt:message key="login.title" />
    </h2>

    <form action="login" method="post">
        <div class="form-group">
            <label for="email">
                <fmt:message key="login.email" />
            </label>
            <input type="email" id="email" name="email" required>
        </div>

        <div class="form-group">
            <label for="password">
                <fmt:message key="login.password" />
            </label>
            <input type="password" id="password" name="password" required>
        </div>

        <button type="submit" class="btn">
            <fmt:message key="login.button" />
        </button>
    </form>

    <p style="margin-top: 20px;">
        <a href="inscription">
            <fmt:message key="login.noAccount" />
        </a>
    </p>

    </div> <%-- End container --%>
        </body>

        </html>
