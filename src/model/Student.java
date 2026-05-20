package model;

public class Student {
    private String studentId, name, course, contact, address, idProof, roomNumber;

    public Student() {}
    public Student(String studentId, String name, String course, String contact, String address, String idProof, String roomNumber) {
        this.studentId = studentId; this.name = name; this.course = course;
        this.contact = contact; this.address = address; this.idProof = idProof; this.roomNumber = roomNumber;
    }

    public String getStudentId() { return studentId; }
    public void setStudentId(String studentId) { this.studentId = studentId; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public String getCourse() { return course; }
    public void setCourse(String course) { this.course = course; }
    public String getContact() { return contact; }
    public void setContact(String contact) { this.contact = contact; }
    public String getAddress() { return address; }
    public void setAddress(String address) { this.address = address; }
    public String getIdProof() { return idProof; }
    public void setIdProof(String idProof) { this.idProof = idProof; }
    public String getRoomNumber() { return roomNumber; }
    public void setRoomNumber(String roomNumber) { this.roomNumber = roomNumber; }
}
