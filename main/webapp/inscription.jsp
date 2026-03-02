<jsp:include page="header.jsp" />
<%@ taglib uri="http://java.sun.com/jsp/jstl/fmt" prefix="fmt" %>
    <fmt:setLocale value="${empty sessionScope.lang ? 'fr' : sessionScope.lang}" />
    <fmt:setBundle basename="messages" />

    <h2>
        <fmt:message key="inscription.title" />
    </h2>

    <form action="inscription" method="post">
        <div class="form-group">
            <label for="membrename">
                <fmt:message key="inscription.membrename" />
            </label>
            <input type="text" id="membrename" name="membrename" required>
        </div>

        <div class="form-group">
            <label for="email">
                <fmt:message key="inscription.email" />
            </label>
            <input type="email" id="email" name="email" required>
        </div>

        <div class="form-group">
            <label for="password">
                <fmt:message key="inscription.password" />
            </label>
            <input type="password" id="password" name="password" required>
        </div>

        <button type="submit" class="btn">
            <fmt:message key="inscription.button" />
        </button>
    </form>

    <p style="margin-top: 20px;">
        <a href="login">
            <fmt:message key="inscription.hasAccount" />
        </a>
    </p>

    </div> <%-- End container --%>
        </body>

        </html>
