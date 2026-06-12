# Library Management System

A simple, GUI-based desktop application built with Java for managing library operations. This system handles user registration, admin controls, and book inventory management using file-based data storage.

## Features
* **Authentication:** Secure login for Admins and regular Users.
* **User Management:** New user registration and password recovery options.
* **Admin Dashboard:** Centralized control panel for library administrators.
* **Book Management:** Add, update, and manage the library's book inventory.
* **Issuing System:** Track issued books and generate printouts/receipts.
* **File I/O Storage:** Stores user credentials and book data locally using simple `.txt` files.

## Project Structure
* `Start.java`: The main entry point of the application.
* `/Classes`: Contains the core GUI components and logic (Dashboards, Login, Book management).
* `/Interfaces`: Contains structural interfaces for operations.
* `/Data`: Text files (`.txt`) used as the local database for storing user, admin, and book records.
* `/image`: Contains the image assets used in the application's GUI.

## Technologies Used
* **Language:** Java (JDK)
* **GUI Framework:** Java Swing / AWT
* **Storage:** Java File I/O

## How to Run
1. Ensure you have the Java Development Kit (JDK) installed on your system.
2. Clone this repository to your local machine.
3. Open the project in your preferred IDE (like IntelliJ IDEA, Eclipse, or VS Code) or compile via the command line.
4. Run the `Start.java` file to launch the application.