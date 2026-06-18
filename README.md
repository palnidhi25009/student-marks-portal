# 📚 Student Marks / Result Portal

A full-stack web application for managing and viewing student results, built as part of an academic project.

---

## 🔍 Features

### 👩‍🏫 Teacher Side
- Secure teacher login
- Add/enter student marks subject-wise
- View all student results
- Teacher name displayed after login

### 🎓 Student Side
- Student login to view personal results
- View marks for all subjects
- Results fetched dynamically from the database

### ⚙️ General
- DB-driven subject dropdowns
- Auto-populate student name from Student ID
- Prevents duplicate result entries
- Responsive UI with HTML/CSS/JavaScript

---

## 🛠️ Tech Stack

| Layer | Technology |
|-------|-----------|
| Frontend | HTML, CSS, JavaScript |
| Backend | Java Servlets, JSP |
| Database | MySQL |
| Connectivity | JDBC (mysql-connector-j-9.5.0) |
| Server | Apache Tomcat 9.0 |
| IDE | Eclipse |

---

## 🗄️ Database Setup

1. Create a MySQL database (e.g., `student_portal`)
2. Create the required tables (students, teachers, subjects, results)
3. Update DB credentials in your JDBC connection class

```java
String url = "jdbc:mysql://localhost:3306/student_portal";
String user = "your_mysql_username";
String password = "your_mysql_password";
```

---

## ⚙️ Setup & Run

1. **Clone the repository**
   ```bash
   git clone https://github.com/your-username/IPPROJECT.git
   ```

2. **Import into Eclipse**
   - File → Import → Existing Projects into Workspace
   - Select the cloned folder

3. **Add MySQL Connector**
   - Download `mysql-connector-j-9.5.0.jar`
   - Add to project Build Path (Right click project → Build Path → Add External JARs)

4. **Configure Tomcat**
   - Add Apache Tomcat 9.0 server in Eclipse
   - Run project on server

5. **Setup Database**
   - Run the SQL scripts to create tables and insert initial data

---

## 📁 Project Structure

```
IPPROJECT/
├── src/
│   └── main/
│       └── java/         # Java Servlets
├── WebContent/           # JSP, HTML, CSS, JS files
├── build/                # Compiled classes (not pushed)
└── README.md
```

---

## ⚠️ Note

- Do **not** hardcode DB credentials — use a config file
- The MySQL JAR is a local dependency — add it manually after cloning
- `build/` folder is excluded from the repository

---

## 👩‍💻 Developer

**Nidhi Pal**  
Electronics & Telecommunication Engineering  
Thakur College of Engineering and Technology, Mumbai
