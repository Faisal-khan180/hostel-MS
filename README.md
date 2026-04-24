# HostelHub - Hostel Management System (Java Swing)

A complete desktop-based Hostel Management System built with **Java Swing** and **MySQL**.

## Modules
- **Dashboard** - Overview with stats (students, rooms, fees, complaints)
- **Student Management** - Add, update, delete, search students
- **Room Management** - Manage rooms, track availability
- **Check-In/Out** - Record check-in and check-out with room updates
- **Fee Management** - Track hostel/mess/late fees, mark payments
- **Visitor Management** - Log visitor entries and exits
- **Mess Management** - Manage mess plans per student
- **Complaint Management** - Submit and track complaints

## Prerequisites
1. **Java JDK 8+** installed
2. **MySQL 5.7+** installed and running
3. **MySQL Connector/J** (JDBC driver) — download from https://dev.mysql.com/downloads/connector/j/

## Setup

### 1. Create the Database
Run `schema.sql` in MySQL:
```bash
mysql -u root -p < schema.sql
```

### 2. Configure Database Connection
Edit `src/util/DatabaseConnection.java` and update:
- `URL` — your MySQL URL (default: `jdbc:mysql://localhost:3306/hostel_management`)
- `USER` — your MySQL username (default: `root`)
- `PASSWORD` — your MySQL password (default: empty)

### 3. Compile & Run

**Option A: Command Line**
```bash
# Compile (adjust path to mysql-connector-java.jar)
javac -cp ".:mysql-connector-java-8.0.33.jar" -d out src/**/*.java src/Main.java

# Run
java -cp "out:mysql-connector-java-8.0.33.jar" Main
```

**Option B: IDE (IntelliJ / Eclipse / NetBeans)**
1. Import the `src` folder as a Java project
2. Add `mysql-connector-java-x.x.x.jar` to the classpath/libraries
3. Run `Main.java`

## Default Login
- **Username:** `admin`
- **Password:** `admin123`

## Project Structure
```
src/
├── Main.java              # Entry point
├── model/                 # Entity/POJO classes
│   ├── Student.java
│   ├── Room.java
│   ├── Fee.java
│   ├── Visitor.java
│   ├── MessPlan.java
│   └── Complaint.java
├── dao/                   # Data Access Objects (JDBC)
│   ├── StudentDAO.java
│   ├── RoomDAO.java
│   ├── FeeDAO.java
│   ├── VisitorDAO.java
│   ├── MessDAO.java
│   ├── ComplaintDAO.java
│   ├── CheckInDAO.java
│   └── AdminDAO.java
├── ui/                    # Swing UI Panels
│   ├── LoginFrame.java
│   ├── MainFrame.java
│   ├── DashboardPanel.java
│   ├── StudentPanel.java
│   ├── RoomPanel.java
│   ├── CheckInPanel.java
│   ├── FeePanel.java
│   ├── VisitorPanel.java
│   ├── MessPanel.java
│   └── ComplaintPanel.java
└── util/
    └── DatabaseConnection.java
```
"# hostel-MS" 
# hostel-MS
