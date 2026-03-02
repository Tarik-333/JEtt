package model;

import java.util.Date;

public class Membre {
    private int id;
    private String Membrename;
    private String email;
    private String password;
    private String role; // "admin" or "Membre"
    private boolean isVerified;
    private Date createdAt;

    public Membre() {}

    public Membre(int id, String Membrename, String email, String password, String role, boolean isVerified, Date createdAt) {
        this.id = id;
        this.Membrename = Membrename;
        this.email = email;
        this.password = password;
        this.role = role;
        this.isVerified = isVerified;
        this.createdAt = createdAt;
    }

    // Getters and Setters
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getMembrename() { return Membrename; }
    public void setMembrename(String Membrename) { this.Membrename = Membrename; }

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }

    public String getPassword() { return password; }
    public void setPassword(String password) { this.password = password; }

    public String getRole() { return role; }
    public void setRole(String role) { this.role = role; }

    public boolean isVerified() { return isVerified; }
    public void setVerified(boolean verified) { isVerified = verified; }

    public Date getCreatedAt() { return createdAt; }
    public void setCreatedAt(Date createdAt) { this.createdAt = createdAt; }
}
