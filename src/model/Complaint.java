package model;

public class Complaint {
    private int id;
    private String studentId, category, description, status, createdAt, resolvedAt;

    public Complaint() {}

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }
    public String getStudentId() { return studentId; }
    public void setStudentId(String s) { this.studentId = s; }
    public String getCategory() { return category; }
    public void setCategory(String c) { this.category = c; }
    public String getDescription() { return description; }
    public void setDescription(String d) { this.description = d; }
    public String getStatus() { return status; }
    public void setStatus(String s) { this.status = s; }
    public String getCreatedAt() { return createdAt; }
    public void setCreatedAt(String c) { this.createdAt = c; }
    public String getResolvedAt() { return resolvedAt; }
    public void setResolvedAt(String r) { this.resolvedAt = r; }
}
