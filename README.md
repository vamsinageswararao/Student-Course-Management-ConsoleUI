# Student Management System

A comprehensive console-based Java application for managing students, courses, and enrollments with a clean layered architecture.

## 📋 Table of Contents

- [Features](#features)
- [Architecture](#architecture)
- [Technologies Used](#technologies-used)
- [Getting Started](#getting-started)
- [Usage](#usage)
- [Project Structure](#project-structure)
- [Design Decisions](#design-decisions)
- [Future Enhancements](#future-enhancements)
- [Contributing](#contributing)
- [License](#license)

## ✨ Features

### Student Management
- ➕ Add new students with validation
- 📋 View all students
- 🔍 Search students by ID
- 🚫 Deactivate/Activate students

### Course Management
- ➕ Add new courses with validation
- 📋 View all courses
- 🔍 Search courses by ID
- 🚫 Deactivate/Activate courses

### Enrollment Management
- 📝 Enroll students in courses
- 👁️ View all enrollments
- 🔎 Filter enrollments by student or course
- ✅ Mark enrollments as COMPLETED
- ❌ Mark enrollments as CANCELLED
- 🛡️ Prevents duplicate active enrollments
- 🚦 Validates student and course status before enrollment

## 🏗️ Architecture

This project follows a **three-layer architecture** pattern:

```
┌─────────────────────────────────────┐
│     Presentation Layer (UI)         │  ← Console Interface
│  StudentManagementSystem (Main)     │
└──────────────┬──────────────────────┘
               │
┌──────────────▼──────────────────────┐
│     Business Logic Layer            │  ← Service Classes
│  StudentService, CourseService,     │
│  EnrollmentService                  │
└──────────────┬──────────────────────┘
               │
┌──────────────▼──────────────────────┐
│     Data Access Layer               │  ← Repository Classes
│  StudentRepository, CourseRepository│
│  EnrollmentRepository               │
└──────────────┬──────────────────────┘
               │
┌──────────────▼──────────────────────┐
│     Data Storage                    │  ← ArrayList (In-Memory)
│  List<Student>, List<Course>       │
│  List<Enrollment>                   │
└─────────────────────────────────────┘
```

### Key Architectural Components

#### 1. **Presentation Layer** (UI)
- Handles all user interactions
- Displays menus and formatted output
- Captures and validates user input
- No business logic or data access

#### 2. **Business Logic Layer** (Services)
- Contains all business rules and validations
- Coordinates operations between UI and Repository
- Enforces data integrity constraints
- Manages relationships between entities

#### 3. **Data Access Layer** (Repository)
- Manages CRUD operations on collections
- Abstracts data storage implementation
- Provides query methods (findById, findByStudentId, etc.)
- Handles ID generation

#### 4. **Model Layer**
- Plain Old Java Objects (POJOs)
- Represents business entities
- Uses inheritance (Person → Student, Trainer)

## 🛠️ Technologies Used

- **Java SE** - Core programming language
- **Java Collections Framework** - ArrayList for dynamic data storage
- **Scanner** - Console input handling
- **Exception Handling** - Custom exceptions for error management
- **OOP Principles** - Inheritance, Encapsulation, Abstraction

## 🚀 Getting Started

### Prerequisites

- Java Development Kit (JDK) 8 or higher
- Any Java IDE (IntelliJ IDEA, Eclipse, VS Code) or command line

### Installation

1. **Clone the repository**
   ```bash
   git clone https://github.com/yourusername/student-management-system.git
   cd student-management-system
   ```

2. **Compile the project**
   ```bash
   javac StudentManagementSystem.java
   ```

3. **Run the application**
   ```bash
   java StudentManagementSystem
   ```

## 💻 Usage

### Main Menu
```
==================================================
     STUDENT COURSE MANAGEMENT SYSTEM
==================================================
1. Student Management
2. Course Management
3. Enrollment Management
4. Exit
==================================================
```

### Example Workflow

1. **Add a Student**
   - Select option 1 (Student Management)
   - Select option 1 (Add Student)
   - Enter: firt name, last name,Email,batch
   - Student is created with auto-generated ID

2. **Add a Course**
   - Select option 2 (Course Management)
   - Select option 1 (Add Course)
   - Enter: Name, Code, Credits
   - Course is created with auto-generated ID

3. **Enroll Student in Course**
   - Select option 3 (Enrollment Management)
   - Select option 1 (Enroll Student in Course)
   - Enter: Student ID, Course ID
   - System validates both exist and are active
   - Enrollment created with status ACTIVE

4. **Mark Enrollment as Completed**
   - Select option 3 (Enrollment Management)
   - Select option 5 (Mark Enrollment as Completed)
   - Enter: Enrollment ID
   - Status updated to COMPLETED

## 📁 Project Structure

```
student-management-system/
│
├── StudentManagementSystem.java    # Main application file
├── README.md                        # Project documentation
├── Design_Notes.md                  # Architectural decisions
│
└── Classes Overview:
    ├── EntityNotFoundException      # Custom exception
    ├── EnrollmentStatus            # Enum (ACTIVE, COMPLETED, CANCELLED)
    │
    ├── Models:
    │   ├── Person                  # Superclass with common attributes
    │   ├── Student                 # Extends Person, adds batch
    │   ├── Trainer                 # Extends Person, adds specialization
    │   ├── Course                  # Course entity
    │   └── Enrollment              # Links students to courses
    │
    ├── Services:
    │   ├── StudentService          # Business logic for students
    │   ├── CourseService           # Business logic for courses
    │   └── EnrollmentService       # Business logic for enrollments
    │
    └── Repositories:
        ├── StudentRepository       # Data access for students
        ├── CourseRepository        # Data access for courses
        └── EnrollmentRepository    # Data access for enrollments
```

## 🎯 Design Decisions

### 1. Why ArrayList Instead of Array?
- **Dynamic sizing**: No need to predict capacity
- **Built-in methods**: Easy add, remove, search operations
- **Type safety**: Generics prevent type errors
- **Memory efficient**: Grows only when needed

### 2. Where Static Members Are Used
- **Main class**: Scanner and service instances are static
- **Why**: Single console application with shared state
- **Services/Repositories**: NOT static for testability and flexibility

### 3. Inheritance Benefits
- **Person superclass**: Eliminates code duplication
- **Student & Trainer**: Inherit firstName, lastName, email
- **Benefits**: Code reuse, consistency, easier maintenance

For detailed explanations, see [Design_Notes.md](Design_Notes.md)

## 🔍 Exception Handling

The system uses custom exception handling:

```java
EntityNotFoundException - Thrown when entity (Student/Course/Enrollment) not found
IllegalArgumentException - Thrown for validation failures (invalid email, batch, etc.)
IllegalStateException - Thrown for business rule violations (duplicate enrollment, etc.)
```

All exceptions are caught and displayed with user-friendly messages.

## 🧪 Key Features Implementation

### Enrollment Status Flow

```
ACTIVE → COMPLETED
ACTIVE → CANCELLED
```

Once an enrollment is marked COMPLETED or CANCELLED, it cannot be reverted (business rule).

## 🤝 Contributing

Contributions are welcome! Please follow these steps:

1. Fork the repository
2. Create a feature branch (`git checkout -b feature/AmazingFeature`)
3. Commit your changes (`git commit -m 'Add some AmazingFeature'`)
4. Push to the branch (`git push origin feature/AmazingFeature`)
5. Open a Pull Request

### Coding Standards
- Follow Java naming conventions
- Add JavaDoc comments for public methods
- Write meaningful commit messages
- Maintain the layered architecture
- Add appropriate exception handling

## 📄 License

No License

## 👨‍💻 Author

**Your Name**
- GitHub: [@vamsinageswararao](https://github.com/vamsinageswararao)
- LinkedIn: [vamsi-buragayala](https://www.linkedin.com/in/vamsi-buragayala-1382121a4/)
- Email: buragayalavamsi@gmail.com

## 🙏 Acknowledgments

- Inspired by real-world EdTEch course management systems
- Built as a learning project for Java OOP concepts
- Thanks to the AIrTribe for teching me fundamentals

---

⭐ **If you found this project helpful, please give it a star!** ⭐
