<jsp:include page="header.jsp" />
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
    <%@ taglib uri="http://java.sun.com/jsp/jstl/fmt" prefix="fmt" %>
        <fmt:setLocale value="${empty sessionScope.lang ? 'fr' : sessionScope.lang}" />
        <fmt:setBundle basename="messages" />

        <div style="display: flex; justify-content: space-between; align-items: center; margin-bottom: 20px;">
            <h2>
                <fmt:message key="Article.title" />
            </h2>
            <a href="Article?action=new" class="btn">
                <fmt:message key="Article.create" />
            </a>
        </div>

        <c:if test="${empty listArticle}">
            <p>Aucun Article pour le moment.</p>
        </c:if>

        <c:forEach var="Article" items="${listArticle}">
            <div class="Article-card">
                <h3>
                    <c:out value="${Article.title}" />
                </h3>
                <p class="meta">
                    <fmt:message key="Article.author" />
                    <c:out value="${Article.authorName}" /> -
                    <fmt:formatDate value="${Article.createdAt}" pattern="dd/MM/yyyy HH:mm" />
                </p>
                <p>
                    <c:choose>
                        <c:when test="${Article.content.length() > 150}">
                            <c:out value="${Article.content.substring(0, 150)}" />...
                        </c:when>
                        <c:otherwise>
                            <c:out value="${Article.content}" />
                        </c:otherwise>
                    </c:choose>
                </p>
                <div style="margin-top: 15px;">
                    <a href="Article?id=${Article.id}" class="btn">
                        <fmt:message key="Article.readMore" />
                    </a>

                    <c:if test="${sessionScope.membre.id == Article.authorId || sessionScope.membre.role == 'admin'}">
                        <a href="Article?action=edit&id=${Article.id}" class="btn" style="background: #28a745;">
                            <fmt:message key="Article.edit" />
                        </a>
                        <a href="Article?action=delete&id=${Article.id}" class="btn btn-danger"
                            onclick="return confirm('Êtes-vous sûr ?');">
                            <fmt:message key="Article.delete" />
                        </a>
                    </c:if>
                </div>
            </div>
        </c:forEach>

        </div> <%-- End container --%>
            </body>

            </html>
