package model;

public class MessPlan {
    private int id;
    private String studentId, planType, month, status;
    private double charges;

    public MessPlan() {}

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }
    public String getStudentId() { return studentId; }
    public void setStudentId(String s) { this.studentId = s; }
    public String getPlanType() { return planType; }
    public void setPlanType(String p) { this.planType = p; }
    public String getMonth() { return month; }
    public void setMonth(String m) { this.month = m; }
    public double getCharges() { return charges; }
    public void setCharges(double c) { this.charges = c; }
    public String getStatus() { return status; }
    public void setStatus(String s) { this.status = s; }
}
