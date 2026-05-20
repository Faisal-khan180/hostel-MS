package model;

public class Visitor {
    private int id;
    private String visitorName, phone, studentId, visitDate, entryTime, exitTime, purpose;

    public Visitor() {}

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }
    public String getVisitorName() { return visitorName; }
    public void setVisitorName(String v) { this.visitorName = v; }
    public String getPhone() { return phone; }
    public void setPhone(String p) { this.phone = p; }
    public String getStudentId() { return studentId; }
    public void setStudentId(String s) { this.studentId = s; }
    public String getVisitDate() { return visitDate; }
    public void setVisitDate(String d) { this.visitDate = d; }
    public String getEntryTime() { return entryTime; }
    public void setEntryTime(String e) { this.entryTime = e; }
    public String getExitTime() { return exitTime; }
    public void setExitTime(String e) { this.exitTime = e; }
    public String getPurpose() { return purpose; }
    public void setPurpose(String p) { this.purpose = p; }
}
