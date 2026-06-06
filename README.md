# Java Library System

A command-line library management system designed to practice Object-Oriented Programming (OOP) concepts in Java.

---

## 🚀 Features

* **User Management:** Register and manage different types of users (Students, Professors, and Guests).
* **Inventory Control:** Register and catalog diverse reading materials (Books and Comic Books).
* **Circulation:** Handle material checkouts (loans) and returns dynamically.
* **Search Engine:** Consult materials and availability instantly by title.

---

## 🧠 OOP Concepts Applied

* **Abstraction & Inheritance:** Base abstract classes ensuring reusable blueprints for Users and Materials.
* **Polymorphism:** Utilizing interfaces and method overriding to handle specific behaviors (e.g., specific rules for Comic Books or Students).
* **Encapsulation:** Protecting data integrity via private attributes, custom constructors, and strict Getters/Setters.
* **Collections Framework:** Dynamic data handling using `ArrayList` and `Iterator` for safe loops and searches.

---

## 📁 Project Structure

The project follows a layered architecture, separating data models, business rules, and the main application execution:

```text
java-library-system/
├── app/
│   └── Main.java             # System entry point and CLI interactive menu
├── model/
│   ├── interfaces/           # Contract definitions and core rules
│   ├── Material.java         # Abstract base class for inventory
│   ├── Book.java             # Specific Material subclass
│   ├── ComicBook.java         # Specific Material subclass
│   ├── User.java             # Abstract base class for library members
│   ├── Student.java          # Specific User subclass
│   ├── Professor.java        # Specific User subclass
│   └── Guest.java            # Specific User subclass
├── service/
│   └── Library.java          # Business logic (handling lists, loans, and returns)
└── README.md