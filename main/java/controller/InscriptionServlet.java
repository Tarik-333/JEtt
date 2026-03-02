package controller;

import dao.MembreDAO;
import model.Membre;
import util.EmailUtil;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import java.io.IOException;
import java.util.UUID;

@WebServlet("/inscription")
public class inscriptionServlet extends HttpServlet {

    private MembreDAO MembreDAO;

    public void init() {
        MembreDAO = new MembreDAO();
    }

    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        request.getRequestDispatcher("/inscription.jsp").forward(request, response);
    }

    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        String Membrename = request.getParameter("Membrename");
        String email = request.getParameter("email");
        String password = request.getParameter("password");
        
        // Basic validation
        if (Membrename == null || email == null || password == null || Membrename.isEmpty() || email.isEmpty() || password.isEmpty()) {
            request.setAttribute("error", "Tous les champs sont obligatoires.");
            request.getRequestDispatcher("/inscription.jsp").forward(request, response);
            return;
        }

        Membre newMembre = new Membre();
        newMembre.setMembrename(Membrename);
        newMembre.setEmail(email);
        newMembre.setPassword(password);
        newMembre.setRole("Membre");
        newMembre.setVerified(false);

        if (MembreDAO.inscriptionMembre(newMembre)) {
            // Generate token and save it
            String token = UUID.randomUUID().toString();
            MembreDAO.saveValidationToken(newMembre.getId(), token);

            // Construct validation URL
            String contextPath = request.getContextPath();
            String host = request.getServerName();
            int port = request.getServerPort();
            String appUrl = "http://" + host + ":" + port + contextPath;
            String validationLink = appUrl + "/validate?token=" + token;

            // Send Email (This is blocking and might be slow, in a real app use async)
            // Commentaireing out actual send to avoid crash if fake SMTP, but printing link to console
            System.out.println("========== EMAIL VALIDATION LINK ==========");
            System.out.println(validationLink);
            System.out.println("===========================================");
            EmailUtil.sendValidationEmail(newMembre.getEmail(), validationLink);

            request.setAttribute("message", "Inscription réussie ! Un email de validation a été envoyé à " + email + ". Veuillez vérifier votre boîte de réception ou la console.");
            request.getRequestDispatcher("/login.jsp").forward(request, response);
        } else {
            request.setAttribute("error", "Erreur lors de l'inscription (email ou nom d'utilisateur peut-être déjà utilisé).");
            request.getRequestDispatcher("/inscription.jsp").forward(request, response);
        }
    }
}
