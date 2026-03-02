<jsp:include page="header.jsp" />
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
    <%@ taglib uri="http://java.sun.com/jsp/jstl/fmt" prefix="fmt" %>
        <fmt:setLocale value="${empty sessionScope.lang ? 'fr' : sessionScope.lang}" />
        <fmt:setBundle basename="messages" />

        <h2>${empty Article ? 'Nouvel Article' : 'Éditer l\'Article'}</h2>

        <form action="Articles" method="post">
            <input type="hidden" name="id" value="${Article != null ? Article.id : ''}">

            <div class="form-group">
                <label for="title">Titre</label>
                <input type="text" id="title" name="title"
                    value="<c:out value='${Article != null ? Article.title : ""}'/>" required>
            </div>

            <div class="form-group">
                <label for="content">Contenu</label>
                <textarea id="content" name="content" rows="10"
                    required><c:out value="${Article != null ? Article.content : ''}"/></textarea>
            </div>

            <button type="submit" class="btn">Enregistrer</button>
            <a href="Articles" class="btn" style="background: #6c757d; margin-left: 10px;">
                <fmt:message key="general.back" />
            </a>
        </form>

        </div> <%-- End container --%>
            </body>

            </html>
