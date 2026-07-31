📝 Java Employee Management System

A simple Java Console-Based Employee Management System that allows users to add, view, update, and delete employee records. This project demonstrates the fundamentals of Object-Oriented Programming (OOP) and File Handling in Java, including classes, objects, encapsulation, collections, file operations, and a menu-driven interface.

📌 Features

- ➕ Add a new employee
- 👀 View all employee records
- 🔍 View a specific employee by Employee ID
- ✏️ Update employee details
- 🗑️ Delete an employee record
- 🆔 Automatically generates unique Employee IDs
- 💾 Stores employee data permanently in a text file
- 📋 Menu-driven console interface

🛠️ Technologies Used

- Java
- Object-Oriented Programming (OOP)
- Java File Handling ("File", "FileWriter", "Files", "Path")
- Java Collections ("List")
- Scanner Class for user input
- Exception Handling

📂 Project Structure

Employee.java
│
├── EmployeeDetails
│   ├── Stores Employee ID
│   ├── Stores Employee Name
│   ├── Stores Employee Salary
│   ├── Stores Employee Department
│   └── Stores Employee Address
│
├── ManageEmployee
│   ├── Add Employee
│   ├── View All Employees
│   ├── View Specific Employee
│   ├── Update Employee
│   ├── Delete Employee
│   └── Manage Employee.txt File
│
└── Employee
    └── Menu-driven application

🚀 How to Run

1. Clone the Repository

git clone https://github.com/Ronakgadara/Java-Programs/java-employee-management-system.git

2. Navigate to the Project

cd java-employee-management-system

3. Compile the Program

javac Employee.java

4. Run the Program

java Employee

📋 Menu Options

1. Add Employee
2. Update Employee
3. Delete Employee
4. View All Employees
5. View Specific Employee
6. Exit

💻 Sample Output

-------------------------------
Employee Management System
-------------------------------

1. Add Employee
2. Update Employee
3. Delete Employee
4. View All Employees
5. View Specific Employee
6. Exit

Enter your choice: 1

Employee ID: 1
Enter Name: John Doe
Enter Salary: 50000
Enter Department: IT
Enter Address: New York

Employee added.

📁 Employee Data Format

Employee records are stored in Employee.txt using the following format:

EmployeeID,Name,Salary,Department,Address

Example:

1,John Doe,50000,IT,New York
2,Alice Smith,65000,HR,California

🎯 Learning Concepts

This project covers:

- Classes and Objects
- Encapsulation
- Getters and Setters
- File Handling
- Reading and Writing Files
- Java Collections ("List")
- Menu-Driven Programming
- Loops
- Switch Statements
- Exception Handling
- Basic CRUD Operations

🔮 Future Improvements

- Search employee by name
- Sort employee records
- Input validation
- Store data in a MySQL or SQLite database
- Employee login system
- Salary reports and analytics
- Export employee records to CSV or PDF
- Java Swing or JavaFX GUI version

👨‍💻 Author

Ronak Gadara
Computer Engineering Student

📄 License

This project is intended for educational and learning purposes. Feel free to modify and use it for your own projects.