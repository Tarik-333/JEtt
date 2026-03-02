<jsp:include page="header.jsp" />
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
    <%@ taglib uri="http://java.sun.com/jsp/jstl/fmt" prefix="fmt" %>
        <fmt:setLocale value="${empty sessionScope.lang ? 'fr' : sessionScope.lang}" />
        <fmt:setBundle basename="messages" />

        <a href="Articles" class="btn" style="margin-bottom: 20px; background: #6c757d;">
            <fmt:message key="general.back" />
        </a>

        <div class="Article-card" style="border:none; padding: 0; box-shadow: none;">
            <h2>
                <c:out value="${Article.title}" />
            </h2>
            <p class="meta">
                <fmt:message key="Article.author" />
                <c:out value="${Article.authorName}" /> -
                <fmt:formatDate value="${Article.createdAt}" pattern="dd/MM/yyyy HH:mm" />
            </p>

            <div style="margin-top: 20px; line-height: 1.6;">
                <%-- Use pre-wrap for newlines to show properly --%>
                    <span style="white-space: pre-wrap;">
                        <c:out value="${Article.content}" />
                    </span>
            </div>
        </div>

        <div class="Commentaire-section">
            <h3>
                <fmt:message key="ArticleDetail.Commentaires" /> (${Commentaires.size()})
            </h3>

            <c:forEach var="Commentaire" items="${Commentaires}">
                <div class="Commentaire">
                    <p class="meta" style="margin-bottom: 5px;"><strong>
                            <c:out value="${Commentaire.membreName}" />
                        </strong> le
                        <fmt:formatDate value="${Commentaire.createdAt}" pattern="dd/MM/yyyy HH:mm" />
                        <c:if test="${sessionScope.membre.id == Commentaire.membreId || sessionScope.membre.role == 'admin'}">
                            <a href="Commentaire?action=delete&id=${Commentaire.id}"
                                style="color: #dc3545; text-decoration: none; font-size: 0.9em; float: right;">✖</a>
                        </c:if>
                    </p>
                    <p style="margin: 0;">
                        <c:out value="${Commentaire.content}" />
                    </p>
                </div>
            </c:forEach>

            <div style="margin-top: 20px;">
                <h4>
                    <fmt:message key="ArticleDetail.addCommentaire" />
                </h4>
                <form action="Commentaire" method="post">
                    <input type="hidden" name="ArticleId" value="${Article.id}">
                    <div class="form-group">
                        <textarea name="content" rows="3" required></textarea>
                    </div>
                    <button type="submit" class="btn">
                        <fmt:message key="ArticleDetail.submitCommentaire" />
                    </button>
                </form>
            </div>
        </div>

        </div> <%-- End container --%>
            </body>

            </html>
