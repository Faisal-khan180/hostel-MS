package model;

public class Fee {
    private int id;
    private String studentId, feeType, dueDate, paidDate, status;
    private double amount;

    public Fee() {}

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }
    public String getStudentId() { return studentId; }
    public void setStudentId(String s) { this.studentId = s; }
    public String getFeeType() { return feeType; }
    public void setFeeType(String f) { this.feeType = f; }
    public double getAmount() { return amount; }
    public void setAmount(double a) { this.amount = a; }
    public String getDueDate() { return dueDate; }
    public void setDueDate(String d) { this.dueDate = d; }
    public String getPaidDate() { return paidDate; }
    public void setPaidDate(String p) { this.paidDate = p; }
    public String getStatus() { return status; }
    public void setStatus(String s) { this.status = s; }
}
