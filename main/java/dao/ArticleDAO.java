package dao;

import model.Article;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class ArticleDAO {

    public boolean createArticle(Article Article) {
        String sql = "INSERT INTO Articles (title, content, author_id) VALUES (?, ?, ?)";
        try (Connection conn = DBContext.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            
            pstmt.setString(1, Article.getTitle());
            pstmt.setString(2, Article.getContent());
            pstmt.setInt(3, Article.getAuthorId());

            int affectedRows = pstmt.executeUpdate();
            if (affectedRows > 0) {
                try (ResultSet rs = pstmt.getGeneratedKeys()) {
                    if (rs.next()) {
                        Article.setId(rs.getInt(1));
                        return true;
                    }
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return false;
    }

    public List<Article> getAllArticles() {
        List<Article> Articles = new ArrayList<>();
        String sql = "SELECT a.*, u.Membrename as author_name FROM Articles a " +
                     "JOIN Membres u ON a.author_id = u.id ORDER BY a.created_at DESC";
        
        try (Connection conn = DBContext.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            
            while (rs.next()) {
                Articles.add(extractArticleFromResultSet(rs));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return Articles;
    }

    public Article getArticleById(int id) {
        String sql = "SELECT a.*, u.Membrename as author_name FROM Articles a " +
                     "JOIN Membres u ON a.author_id = u.id WHERE a.id = ?";
        
        try (Connection conn = DBContext.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setInt(1, id);
            try (ResultSet rs = pstmt.executeQuery()) {
                if (rs.next()) {
                    return extractArticleFromResultSet(rs);
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return null;
    }

    public boolean updateArticle(Article Article) {
        String sql = "UPDATE Articles SET title = ?, content = ? WHERE id = ?";
        try (Connection conn = DBContext.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setString(1, Article.getTitle());
            pstmt.setString(2, Article.getContent());
            pstmt.setInt(3, Article.getId());

            return pstmt.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return false;
    }

    public boolean deleteArticle(int id) {
        String sql = "DELETE FROM Articles WHERE id = ?";
        try (Connection conn = DBContext.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setInt(1, id);
            return pstmt.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return false;
    }

    private Article extractArticleFromResultSet(ResultSet rs) throws SQLException {
        Article Article = new Article();
        Article.setId(rs.getInt("id"));
        Article.setTitle(rs.getString("title"));
        Article.setContent(rs.getString("content"));
        Article.setAuthorId(rs.getInt("author_id"));
        Article.setAuthorName(rs.getString("author_name"));
        Article.setCreatedAt(rs.getTimestamp("created_at"));
        return Article;
    }
}
