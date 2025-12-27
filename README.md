# Profile App 🎉

A Java Swing GUI application that allows users to enter their profile details
(Name, Phone, Gender, and Programming Languages) and store the data into a MySQL database using JDBC.

---

## 🖥️ Application Type
- Java Desktop Application
- GUI-based (Swing)
- Database-driven

---

## 🛠 Technologies Used
- Java (Swing, AWT)
- JDBC
- MySQL

---

## 📌 Features
- Simple and user-friendly GUI
- Input validation for empty fields
- Gender selection using radio buttons
- Multiple language selection using checkboxes
- Stores user profile data into MySQL database
- Displays confirmation and error messages

---

## 🗂 Project Structure
```text
ProfileApp/
│
├── src/
│ └── App.java
├── database/
│ └── schema.sql
├── screenshots/
│ ├── app-ui1.png
│ └── app-ui2.png
└── README.md
```
---

## ⚙ How to Run This Project

### 1️⃣ Prerequisites
- Java JDK 8+
- MySQL Server
- MySQL Connector/J (JDBC Driver)


### 2️⃣ Database Setup
Run the SQL file located at:
database/schema.sql


### 3️⃣ Update Database Credentials
Inside `App.java`, update:

```java
Connection con = DriverManager.getConnection(
  "jdbc:mysql://localhost:3306/profile_db",
  "Username",
  "Password"
);
```

### 4️⃣ Compile and Run
Make sure MySQL Connector/J JAR is in the project folder.
Replace `mysql-connector-j-<version>.jar` with the actual JAR filename you downloaded

```bash
javac -cp ".;mysql-connector-j-<version>.jar" App.java
java -cp ".;mysql-connector-j-<version>.jar" App
```

