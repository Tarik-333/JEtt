package dao;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

public class DBContext {
    private static final String URL = "jdbc:mysql://localhost:3306/jee_blog?createDatabaseIfNotExist=true&useSSL=false&serverTimezone=UTC";
    private static final String Membre = "root";
    private static final String PASSWORD = ""; // Default XAMPP password is empty

    static {
        try {
            // Load MySQL JDBC Driver
            Class.forName("com.mysql.cj.jdbc.Driver");
            initDatabase();
        } catch (ClassNotFoundException e) {
            e.printStackTrace();
        }
    }

    public static Connection getConnection() throws SQLException {
        return DriverManager.getConnection(URL, Membre, PASSWORD);
    }

    private static void initDatabase() {
        try (Connection conn = getConnection();
             Statement stmt = conn.createStatement()) {

            // Create Membres table
            String createMembresTable = "CREATE TABLE IF NOT EXISTS Membres (" +
                    "id INT AUTO_INCREMENT PRIMARY KEY," +
                    "Membrename VARCHAR(50) NOT NULL UNIQUE," +
                    "email VARCHAR(100) NOT NULL UNIQUE," +
                    "password VARCHAR(255) NOT NULL," +
                    "role VARCHAR(20) DEFAULT 'Membre'," +
                    "is_verified BOOLEAN DEFAULT FALSE," +
                    "created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP" +
                    ")";
            stmt.execute(createMembresTable);

            // Create validation tokens table
            String createTokensTable = "CREATE TABLE IF NOT EXISTS validation_tokens (" +
                    "id INT AUTO_INCREMENT PRIMARY KEY," +
                    "Membre_id INT NOT NULL," +
                    "token VARCHAR(100) NOT NULL," +
                    "created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP," +
                    "FOREIGN KEY (Membre_id) REFERENCES Membres(id) ON DELETE CASCADE" +
                    ")";
            stmt.execute(createTokensTable);

            // Create Articles table
            String createArticlesTable = "CREATE TABLE IF NOT EXISTS Articles (" +
                    "id INT AUTO_INCREMENT PRIMARY KEY," +
                    "title VARCHAR(255) NOT NULL," +
                    "content TEXT NOT NULL," +
                    "author_id INT NOT NULL," +
                    "created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP," +
                    "FOREIGN KEY (author_id) REFERENCES Membres(id) ON DELETE CASCADE" +
                    ")";
            stmt.execute(createArticlesTable);

            // Create Commentaires table
            String createCommentairesTable = "CREATE TABLE IF NOT EXISTS Commentaires (" +
                    "id INT AUTO_INCREMENT PRIMARY KEY," +
                    "Article_id INT NOT NULL," +
                    "Membre_id INT NOT NULL," +
                    "content TEXT NOT NULL," +
                    "created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP," +
                    "FOREIGN KEY (Article_id) REFERENCES Articles(id) ON DELETE CASCADE," +
                    "FOREIGN KEY (Membre_id) REFERENCES Membres(id) ON DELETE CASCADE" +
                    ")";
            stmt.execute(createCommentairesTable);

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}
