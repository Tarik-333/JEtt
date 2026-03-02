<jsp:include page="header.jsp" />
<%@ taglib uri="http://java.sun.com/jsp/jstl/fmt" prefix="fmt" %>
    <fmt:setLocale value="${empty sessionScope.lang ? 'fr' : sessionScope.lang}" />
    <fmt:setBundle basename="messages" />

    <h2>
        <fmt:message key="profil.title" />
    </h2>

    <form action="profil" method="post">
        <div class="form-group">
            <label for="membrename">
                <fmt:message key="profil.membrename" />
            </label>
            <input type="text" id="membrename" name="membrename" value="${sessionScope.membre.membrename}" required>
        </div>

        <div class="form-group">
            <label for="email">
                <fmt:message key="profil.email" />
            </label>
            <input type="email" id="email" name="email" value="${sessionScope.membre.email}" required>
        </div>

        <div class="form-group">
            <label for="password">
                <fmt:message key="profil.password" />
            </label>
            <input type="password" id="password" name="password" placeholder="***"
                value="${sessionScope.membre.password}">
        </div>

        <button type="submit" class="btn">
            <fmt:message key="profil.update" />
        </button>
    </form>

    </div> <%-- End container --%>
        </body>

        </html>
