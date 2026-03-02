package dao;

import model.Membre;

import java.sql.*;

public class MembreDAO {

    public boolean inscriptionMembre(Membre Membre) {
        String sql = "INSERT INTO Membres (Membrename, email, password, role, is_verified) VALUES (?, ?, ?, ?, ?)";
        try (Connection conn = DBContext.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {

            pstmt.setString(1, Membre.getMembrename());
            pstmt.setString(2, Membre.getEmail());
            pstmt.setString(3, Membre.getPassword()); // In a real app, hash this!
            pstmt.setString(4, Membre.getRole());
            pstmt.setBoolean(5, Membre.isVerified());

            int affectedRows = pstmt.executeUpdate();
            if (affectedRows > 0) {
                try (ResultSet rs = pstmt.getGeneratedKeys()) {
                    if (rs.next()) {
                        Membre.setId(rs.getInt(1));
                        return true;
                    }
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return false;
    }

    public Membre getMembreByEmailAndPassword(String email, String password) {
        String sql = "SELECT * FROM Membres WHERE email = ? AND password = ?";
        try (Connection conn = DBContext.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setString(1, email);
            pstmt.setString(2, password);

            try (ResultSet rs = pstmt.executeQuery()) {
                if (rs.next()) {
                    return extractMembreFromResultSet(rs);
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return null; // Not found or error
    }

    public Membre getMembreById(int id) {
        String sql = "SELECT * FROM Membres WHERE id = ?";
        try (Connection conn = DBContext.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setInt(1, id);
            try (ResultSet rs = pstmt.executeQuery()) {
                if (rs.next()) {
                    return extractMembreFromResultSet(rs);
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return null;
    }

    public boolean updateMembreprofil(int MembreId, String Membrename, String email, String password) {
        String sql = "UPDATE Membres SET Membrename = ?, email = ?, password = ? WHERE id = ?";
        try (Connection conn = DBContext.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setString(1, Membrename);
            pstmt.setString(2, email);
            pstmt.setString(3, password);
            pstmt.setInt(4, MembreId);

            return pstmt.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return false;
    }
    
    public boolean verifyMembre(int MembreId) {
        String sql = "UPDATE Membres SET is_verified = TRUE WHERE id = ?";
        try (Connection conn = DBContext.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setInt(1, MembreId);
            return pstmt.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return false;
    }

    // --- Validation Token Methods ---
    
    public boolean saveValidationToken(int MembreId, String token) {
        String sql = "INSERT INTO validation_tokens (Membre_id, token) VALUES (?, ?)";
        try (Connection conn = DBContext.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setInt(1, MembreId);
            pstmt.setString(2, token);
            return pstmt.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return false;
    }

    public int getMembreIdByToken(String token) {
        String sql = "SELECT Membre_id FROM validation_tokens WHERE token = ?";
        try (Connection conn = DBContext.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setString(1, token);
            try (ResultSet rs = pstmt.executeQuery()) {
                if (rs.next()) {
                    return rs.getInt("Membre_id");
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return -1;
    }

    public void deleteValidationToken(String token) {
        String sql = "DELETE FROM validation_tokens WHERE token = ?";
        try (Connection conn = DBContext.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setString(1, token);
            pstmt.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    private Membre extractMembreFromResultSet(ResultSet rs) throws SQLException {
        Membre Membre = new Membre();
        Membre.setId(rs.getInt("id"));
        Membre.setMembrename(rs.getString("Membrename"));
        Membre.setEmail(rs.getString("email"));
        Membre.setPassword(rs.getString("password"));
        Membre.setRole(rs.getString("role"));
        Membre.setVerified(rs.getBoolean("is_verified"));
        Membre.setCreatedAt(rs.getTimestamp("created_at"));
        return Membre;
    }
}
