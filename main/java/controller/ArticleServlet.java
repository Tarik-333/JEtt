package controller;

import dao.ArticleDAO;
import dao.CommentaireDAO;
import model.Article;
import model.Commentaire;
import model.Membre;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import java.io.IOException;
import java.util.List;

@WebServlet({"/Articles", "/Article"})
public class ArticleServlet extends HttpServlet {

    private ArticleDAO ArticleDAO;
    private CommentaireDAO CommentaireDAO;

    public void init() {
        ArticleDAO = new ArticleDAO();
        CommentaireDAO = new CommentaireDAO();
    }

    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        HttpSession session = request.getSession(false);
        if (session == null || session.getAttribute("Membre") == null) {
            response.sendRedirect("login");
            return;
        }

        String path = request.getServletPath();
        String action = request.getParameter("action");

        if ("/Article".equals(path)) {
            // View a single Article
            String idParam = request.getParameter("id");
            if (idParam != null) {
                int id = Integer.parseInt(idParam);
                Article Article = ArticleDAO.getArticleById(id);
                if (Article != null) {
                    List<Commentaire> Commentaires = CommentaireDAO.getCommentairesByArticleId(id);
                    request.setAttribute("Article", Article);
                    request.setAttribute("Commentaires", Commentaires);
                    request.getRequestDispatcher("/Article_detail.jsp").forward(request, response);
                } else {
                    response.sendRedirect("Articles");
                }
            } else if ("new".equals(action)) {
                // Show create form
                request.getRequestDispatcher("/Article_form.jsp").forward(request, response);
            } else if ("edit".equals(action)) {
                // Show edit form
                int id = Integer.parseInt(request.getParameter("id"));
                Article Article = ArticleDAO.getArticleById(id);
                Membre Membre = (Membre) session.getAttribute("Membre");
                // Check authorization
                if (Article != null && (Article.getAuthorId() == Membre.getId() || "admin".equals(Membre.getRole()))) {
                    request.setAttribute("Article", Article);
                    request.getRequestDispatcher("/Article_form.jsp").forward(request, response);
                } else {
                    response.sendRedirect("Articles");
                }
            } else if ("delete".equals(action)) {
                int id = Integer.parseInt(request.getParameter("id"));
                Article Article = ArticleDAO.getArticleById(id);
                Membre Membre = (Membre) session.getAttribute("Membre");
                if (Article != null && (Article.getAuthorId() == Membre.getId() || "admin".equals(Membre.getRole()))) {
                    ArticleDAO.deleteArticle(id);
                }
                response.sendRedirect("Articles");
            } else {
                response.sendRedirect("Articles");
            }
        } else {
            // List all Articles
            List<Article> listArticle = ArticleDAO.getAllArticles();
            request.setAttribute("listArticle", listArticle);
            request.getRequestDispatcher("/Articles.jsp").forward(request, response);
        }
    }

    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        HttpSession session = request.getSession(false);
        if (session == null || session.getAttribute("Membre") == null) {
            response.sendRedirect("login");
            return;
        }

        Membre Membre = (Membre) session.getAttribute("Membre");
        String idParam = request.getParameter("id");
        String title = request.getParameter("title");
        String content = request.getParameter("content");

        if (idParam == null || idParam.isEmpty()) {
            // Create new
            Article Article = new Article();
            Article.setTitle(title);
            Article.setContent(content);
            Article.setAuthorId(Membre.getId());
            ArticleDAO.createArticle(Article);
        } else {
            // Update
            int id = Integer.parseInt(idParam);
            Article Article = ArticleDAO.getArticleById(id);
            if (Article != null && (Article.getAuthorId() == Membre.getId() || "admin".equals(Membre.getRole()))) {
                Article.setTitle(title);
                Article.setContent(content);
                ArticleDAO.updateArticle(Article);
            }
        }

        response.sendRedirect("Articles");
    }
}
