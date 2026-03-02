package model;

import java.util.Date;

public class Commentaire {
    private int id;
    private int ArticleId;
    private int MembreId;
    private String MembreName; // Utility for views
    private String content;
    private Date createdAt;

    public Commentaire() {}

    // Getters and Setters
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public int getArticleId() { return ArticleId; }
    public void setArticleId(int ArticleId) { this.ArticleId = ArticleId; }

    public int getMembreId() { return MembreId; }
    public void setMembreId(int MembreId) { this.MembreId = MembreId; }

    public String getMembreName() { return MembreName; }
    public void setMembreName(String MembreName) { this.MembreName = MembreName; }

    public String getContent() { return content; }
    public void setContent(String content) { this.content = content; }

    public Date getCreatedAt() { return createdAt; }
    public void setCreatedAt(Date createdAt) { this.createdAt = createdAt; }
}
