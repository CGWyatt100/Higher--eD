# Higher--eD
Higher education application created with the intention of validating authorization for both users (students) and admins (teachers).  Higher Education Management System

A full-stack RESTful API for managing courses, homework assignments, student grades, and curriculum with secure JWT authentication and role-based access control. 

**Overview**

This application serves as a **Learning Management System (LMS)** backend that enables educational institutions to manage their academic operations efficiently. Teachers can create courses, assign homework, and grade student submissions, while students can enroll in courses, submit assignments, and track their academic progress.

**Key Use Cases
**
- **Teachers (Admin)**: Manage courses, create assignments, grade homework, provide feedback
- **Students (Regular Users)**: View courses, submit homework, track grades, access curriculum
- **System**: Secure authentication, audit logging, data persistence

- ## ✨ Features

### 🔐 Authentication & Authorization
- JWT-based token authentication
- Role-based access control (Teacher vs. Student)
- Secure password encryption
- Protected endpoints with authorization checks

### 👨‍🏫 Teacher Capabilities
- ✅ Create, update, and delete courses
- ✅ Design and assign homework to courses
- ✅ Grade student submissions with detailed feedback
- ✅ Manage curriculum content
- ✅ View all student enrollments and progress

### 👨‍🎓 Student Capabilities
- ✅ View enrolled courses and course details
- ✅ Access homework assignments
- ✅ Submit completed work
- ✅ Track grades and teacher feedback
- ✅ Browse curriculum materials

  ## 🏗️ Architecture

### Design Patterns Used

**1. MVC (Model-View-Controller)**
- **Controllers**: Handle HTTP requests/responses
- **Services**: Business logic layer
- **DAOs**: Data access layer
- **Models**: Domain entities

**2. DAO (Data Access Object) Pattern**
- Interface-based data access
- JDBC implementation with `JdbcTemplate`
- Separation of concerns between business logic and data persistence

**3. Factory Pattern**
- `ServiceException` with static factory methods
- Clean exception creation (`notFound()`, `forbidden()`, etc.)

**4. Repository Pattern**
- Centralized data access through DAO interfaces
- Consistent querying across entities


### 🛡️ System Features
- Custom exception handling with appropriate HTTP status codes
- Transaction logging and audit trails
- Data validation and error handling
- RESTful API design following best practices


## 👤 Author

**Callie G. Wyatt**

- 🎓 Tech Elevator Student - Full-Stack Development Bootcamp
- 💼 Aspiring Software Engineer
- 📧 Email: cgwyatt100@gmail.com
- 💼 LinkedIn: [linkedin.com/in/calliegwyatt](https://linkedin.com/in/calliegwyatt)



## 📄 License

This project was created as part of my Tech Elevator capstone portfolio and is available for educational purposes.


## 🙏 Acknowledgments

- **Tech Elevator** for providing comprehensive training and project requirements
- Fellow bootcamp students for code reviews and collaboration

---

## 📞 Contact & Support

If you have questions about this project or would like to discuss potential opportunities:

- 📧 Email: cgwyatt100@gmail.com
- 💼 LinkedIn: Connect with me!

