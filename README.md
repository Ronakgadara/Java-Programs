📚 Library Management System (Java)

A simple console-based Library Management System developed in Java using Object-Oriented Programming (OOP) concepts. This application allows users to manage books in a library by adding books, issuing books to students, returning books, and viewing all available books.

---

🚀 Features

- ➕ Add new books to the library
- 📖 Display all available books
- 👨‍🎓 Issue books to students
- 🔄 Return issued books
- 🆔 Automatic book ID generation
- 📅 Records the issue date of each issued book

---

🛠 Technologies Used

- Java
- Java Collections ("ArrayList")
- "Scanner" class for user input
- "Date" class for issue date
- Object-Oriented Programming (Classes, Objects, Encapsulation)

---

📂 Project Structure

Library.java
│
├── Book
│   ├── Stores book information
│   ├── Issues books
│   └── Handles book return
│
├── MyLibrary
│   ├── Manages available books
│   ├── Manages issued books
│   ├── Add Book
│   ├── Issue Book
│   ├── Return Book
│   └── Display Available Books
│
└── Library
    └── Main class containing the menu-driven program

---

📋 Menu

===== LIBRARY MANAGEMENT SYSTEM =====

1. Show Available Books
2. Issue Book
3. Return Book
4. Add Book
5. Exit

---

💻 How to Run

Compile

javac Library.java

Run

java Library

---

📸 Sample Output

===== LIBRARY MANAGEMENT SYSTEM =====

1. Show Available Books
2. Issue Book
3. Return Book
4. Add Book
5. Exit

Enter Choice: 4

Enter Book Name: Clean Code
Enter Author Name: Robert C. Martin

Clean Code added successfully.

---

🧩 Classes

Book

Represents a single book in the library.

Responsibilities

- Store book information
- Store issue details
- Issue a book
- Return a book

MyLibrary

Handles all library operations.

Responsibilities

- Add books
- Display available books
- Issue books
- Return books
- Maintain available and issued book lists

Library

The main driver class that provides the menu-based interface and starts the application.

---

📚 Concepts Used

- Classes and Objects
- Encapsulation
- Constructors
- Method Overriding ("toString()")
- ArrayList
- Loops
- Conditional Statements
- User Input using "Scanner"
- Java Documentation (Javadoc)

---

🔮 Possible Future Improvements

- Store data in a file or database
- Search books by title or author
- Delete or update book information
- Calculate late return fines
- User authentication (Admin/Student)
- Better exception handling
- Use "LocalDate" instead of "Date"
- Sort books by title or author

---

👨‍💻 Author

Ronak

Computer Engineering Student

---

📄 License

This project is created for learning and educational purposes. Feel free to modify and improve it for your own use.
