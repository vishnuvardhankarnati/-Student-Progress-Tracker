# -Student-Progress-Tracker
🚀 Features
✅ Core Features
Add, update, delete student records
View all students in a tabular dashboard
Automatic overall score calculation
Form validations
Pagination-ready table
Clean UI built with Bootstrap 

🗄 Database
MySQL database named: student_tracker
Auto-creates table students using Hibernate (no SQL needed)

📡 Backend
Spring Boot
Spring MVC
Spring Data JPA
Hibernate
MySQL Driver

🎨 Frontend
Thymeleaf template engine
HTML5, CSS3, Bootstrap 5

🏗 Project Structure
src/main/java/com/vishnu/studenttracker
│
├── controller
│   └── StudentController.java
│
├── entity
│   └── Student.java
│
├── repository
│   └── StudentRepository.java
│
└── service
    └── StudentService.java

src/main/resources
│
├── templates
│   ├── students-list.html
│   └── student-form.html
│
└── application.properties

⚙️ Technology Stack
Layer	Technology
Frontend	HTML, CSS, Bootstrap, Thymeleaf
Backend	Spring Boot (MVC + JPA)
Database	MySQL
Build Tool	Maven
Server	Embedded Tomcat (Spring Boot)
🛠 Setup Instructions
1️⃣ Clone the repository
git clone https://github.com/yourusername/student-progress-tracker.git
cd student-progress-tracker

2️⃣ Create MySQL database
Open MySQL Workbench and run:
CREATE DATABASE student_tracker;

3️⃣ Configure application.properties
spring.datasource.url=jdbc:mysql://localhost:3306/student_tracker?useSSL=false&serverTimezone=UTC
spring.datasource.username=root
spring.datasource.password=YOUR_PASSWORD
spring.jpa.hibernate.ddl-auto=update
spring.jpa.show-sql=true
spring.thymeleaf.cache=false
server.port=8081
Replace YOUR_PASSWORD with your actual MySQL password.

4️⃣ Run the application
Using Spring Tool Suite / IntelliJ / Eclipse:
Right-click project → Run As → Spring Boot App
Or via terminal:
mvn spring-boot:run

5️⃣ Open in browser
http://localhost:8081/students/list
📸 Screenshots
🏠 Dashboard
➕ Add Student
📊 Database Table (students)
Column	Type
id	bigint
roll_no	varchar
name	varchar
branch	varchar
semester	varchar
attendance	double
assignment_score	double
exam_score	double
overall_score	double

🤖 How Overall Score is Calculated
overall = (0.4 * assignmentScore) + (0.6 * examScore);
(Ask me if you want a full deployment guide.)

🙋‍♂️ Author
Vishnu Vardhan
Java Full-Stack Developer
Spring Boot | MySQL | Thymeleaf | React
⭐ If this project helped you, give the repo a star!
