package controller;

import dao.CommentaireDAO;
import model.Commentaire;
import model.Membre;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import java.io.IOException;

@WebServlet("/Commentaire")
public class CommentairesServlet extends HttpServlet {

    private CommentaireDAO CommentaireDAO;

    public void init() {
        CommentaireDAO = new CommentaireDAO();
    }

    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        HttpSession session = request.getSession(false);
        if (session == null || session.getAttribute("Membre") == null) {
            response.sendRedirect("login");
            return;
        }

        Membre Membre = (Membre) session.getAttribute("Membre");
        String ArticleIdParam = request.getParameter("ArticleId");
        String content = request.getParameter("content");

        if (ArticleIdParam != null && content != null && !content.trim().isEmpty()) {
            int ArticleId = Integer.parseInt(ArticleIdParam);
            Commentaire Commentaire = new Commentaire();
            Commentaire.setArticleId(ArticleId);
            Commentaire.setMembreId(Membre.getId());
            Commentaire.setContent(content.trim());
            CommentaireDAO.createCommentaire(Commentaire);
            
            response.sendRedirect("Article?id=" + ArticleId);
        } else {
            // Fallback
            response.sendRedirect("Articles");
        }
    }

    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        HttpSession session = request.getSession(false);
        if (session == null || session.getAttribute("Membre") == null) {
            response.sendRedirect("login");
            return;
        }

        String action = request.getParameter("action");
        if ("delete".equals(action)) {
            String idParam = request.getParameter("id");
            if (idParam != null) {
                int id = Integer.parseInt(idParam);
                Commentaire Commentaire = CommentaireDAO.getCommentaireById(id);
                Membre Membre = (Membre) session.getAttribute("Membre");
                
                if (Commentaire != null && (Commentaire.getMembreId() == Membre.getId() || "admin".equals(Membre.getRole()))) {
                    CommentaireDAO.deleteCommentaire(id);
                    response.sendRedirect("Article?id=" + Commentaire.getArticleId());
                    return;
                }
            }
        }
        response.sendRedirect("Articles");
    }
}
