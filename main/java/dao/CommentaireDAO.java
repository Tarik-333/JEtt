package dao;

import model.Commentaire;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class CommentaireDAO {

    public boolean createCommentaire(Commentaire Commentaire) {
        String sql = "INSERT INTO Commentaires (Article_id, Membre_id, content) VALUES (?, ?, ?)";
        try (Connection conn = DBContext.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            
            pstmt.setInt(1, Commentaire.getArticleId());
            pstmt.setInt(2, Commentaire.getMembreId());
            pstmt.setString(3, Commentaire.getContent());

            int affectedRows = pstmt.executeUpdate();
            if (affectedRows > 0) {
                try (ResultSet rs = pstmt.getGeneratedKeys()) {
                    if (rs.next()) {
                        Commentaire.setId(rs.getInt(1));
                        return true;
                    }
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return false;
    }

    public List<Commentaire> getCommentairesByArticleId(int ArticleId) {
        List<Commentaire> Commentaires = new ArrayList<>();
        String sql = "SELECT c.*, u.Membrename as Membre_name FROM Commentaires c " +
                     "JOIN Membres u ON c.Membre_id = u.id WHERE c.Article_id = ? ORDER BY c.created_at ASC";
        
        try (Connection conn = DBContext.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setInt(1, ArticleId);
            try (ResultSet rs = pstmt.executeQuery()) {
                while (rs.next()) {
                    Commentaires.add(extractCommentaireFromResultSet(rs));
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return Commentaires;
    }

    public boolean deleteCommentaire(int id) {
        String sql = "DELETE FROM Commentaires WHERE id = ?";
        try (Connection conn = DBContext.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setInt(1, id);
            return pstmt.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return false;
    }

    public Commentaire getCommentaireById(int id) {
        String sql = "SELECT c.*, u.Membrename as Membre_name FROM Commentaires c " +
                     "JOIN Membres u ON c.Membre_id = u.id WHERE c.id = ?";
        
        try (Connection conn = DBContext.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setInt(1, id);
            try (ResultSet rs = pstmt.executeQuery()) {
                if (rs.next()) {
                    return extractCommentaireFromResultSet(rs);
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return null;
    }

    private Commentaire extractCommentaireFromResultSet(ResultSet rs) throws SQLException {
        Commentaire Commentaire = new Commentaire();
        Commentaire.setId(rs.getInt("id"));
        Commentaire.setArticleId(rs.getInt("Article_id"));
        Commentaire.setMembreId(rs.getInt("Membre_id"));
        Commentaire.setMembreName(rs.getString("Membre_name"));
        Commentaire.setContent(rs.getString("content"));
        Commentaire.setCreatedAt(rs.getTimestamp("created_at"));
        return Commentaire;
    }
}
