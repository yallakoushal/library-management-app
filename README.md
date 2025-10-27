Project Overview

The Library Management System is a Java Swing–based desktop application designed to manage books in a small library environment.
It provides an easy-to-use interface for adding, viewing, and searching books — all stored in memory using Java’s ArrayList.

This project demonstrates object-oriented programming (OOP), event-driven GUI design, and real-world application logic, making it a great starting point for aspiring Java developers.

🎯 Features

✅ Add Book
Enter a book’s title and author, then store it in the application.

✅ View All Books
Displays all stored books in a scrollable text area.

✅ Search Book by Title
Allows users to search for specific books quickly.

✅ User-Friendly Interface
Built using Java Swing components (JFrame, JTextField, JButton, JTextArea, JScrollPane, etc.).

✅ Instant Feedback
Shows pop-up dialogs for actions like success or validation errors.

✅ No Database Needed
Uses in-memory data storage via ArrayList<Book> for simplicity and portability.

🖼️ GUI Preview
📖 Main Window

Simple, clean GUI for managing books
🧠 Concepts Demonstrated

Java Swing GUI Design

Event Handling using ActionListener

Encapsulation through a Book class

Data Management with ArrayList

Input Validation and error handling with JOptionPane

🏗️ Project Structure
LibraryManagementSystem/
│
├── src/
│   ├── LibraryApp.java
│   └── Book.java
│
├── assets/
│   └── library_app.png
│
└── README.md

💻 How to Run the Application
🧩 Prerequisites

Java JDK 8 or above

Any Java IDE (IntelliJ IDEA, Eclipse, NetBeans)

Or use command line tools (javac, java)

⚙️ Steps to Run

Clone this repository:

git clone https://github.com/your-username/library-management-system.git
cd library-management-system


Compile the Java source file:

javac LibraryApp.java


Run the application:

java LibraryApp


The GUI window will open.
You can now:

<img width="759" height="828" alt="image" src="https://github.com/user-attachments/assets/68f51b7b-5187-4457-9f0c-3ba6b41a7b78" />


➕ Add new books

📋 View all added books

🔍 Search for books by title

🧩 Code Overview
📘 Book Class

Defines the structure of a book (title and author).

class Book {
    String title, author;
    Book(String title, String author) {
        this.title = title;
        this.author = author;
    }
}

🪟 GUI Design

Created using Swing components such as JLabel, JTextField, JButton, and JTextArea.

🎛️ Event Handling

Button clicks are handled using lambda expressions for cleaner and modern syntax.

addBtn.addActionListener(e -> {
    String title = titleField.getText();
    String author = authorField.getText();
    // Validation & action logic
});

<img width="578" height="514" alt="image" src="https://github.com/user-attachments/assets/ef2c4cdf-fb1d-4118-9a59-a5e2268271e5" />
