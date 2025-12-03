📘 Student Management System (SMS)

A simple Student Management System built using Core Java (Servlets), HTML, CSS, JavaScript, and SQLite database.
This project demonstrates CRUD operations (Create, Read, Update, Delete) using Java Servlets + JDBC and a clean UI.

🚀 Features

➕ Add New Student

📋 View All Students

✏️ Edit Student Details

🗑️ Delete Student

⚙️ Auto-creating SQLite DB (no external DB required)

🎨 Simple, responsive UI (HTML + CSS)

📂 Clean and modular Java code structure

🛠️ Tech Stack
Layer	Technology
Frontend	HTML5, CSS3, JavaScript
Backend	Core Java (Servlets + JSP optional)
Database	SQLite (via JDBC)
Server	Apache Tomcat 9/10
Build	Manual / Eclipse / IntelliJ / Maven (optional)
📁 Project Structure
StudentManagementSystem/
├─ src/
│  └─ main/java/com/sms/
│        ├─ model/Student.java
│        ├─ dao/StudentDAO.java
│        ├─ util/DBUtil.java
│        ├─ servlet/
│             ├─ AddStudentServlet.java
│             ├─ ListStudentsServlet.java
│             ├─ EditStudentServlet.java
│             ├─ UpdateStudentServlet.java
│             └─ DeleteStudentServlet.java
├─ WebContent/
│  ├─ index.html
│  ├─ addStudent.html
│  ├─ css/style.css
│  ├─ js/app.js
│  └─ WEB-INF/
│        └─ web.xml (optional if using @WebServlet)
└─ README.md

🗄️ Database

This project uses SQLite, and the DB file is automatically created at:

/WEB-INF/db/students.db


No setup needed.
DBUtil.java takes care of:

Creating folder /WEB-INF/db

Creating SQLite DB file

Creating the students table

⚙️ Prerequisites

Before running, ensure you have:

☕ JDK 8 or above

🐱‍🏍 Apache Tomcat 9/10

💾 sqlite-jdbc.jar (place in WEB-INF/lib)
Download from Maven Central:
Search: sqlite-jdbc

▶️ How to Run the Project
Option 1 — Using Eclipse (Recommended)

Open Eclipse IDE

File → New → Dynamic Web Project

Place the Java source files into src/main/java

Place HTML/CSS/JS inside WebContent

Copy sqlite-jdbc.jar → WebContent/WEB-INF/lib

Run project on Tomcat Server

Open in browser:

http://localhost:8080/StudentManagementSystem/index.html

Option 2 — Using IntelliJ (Maven Mode)

If you want, I can generate a complete pom.xml for you.

Option 3 — Manual WAR Deployment

Build folder structure

Compile Java classes to WEB-INF/classes

Add SQLite JDBC JAR to WEB-INF/lib

ZIP project → rename to sms.war

Deploy to TOMCAT_HOME/webapps/

Start Tomcat & open browser.
