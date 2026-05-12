# 📊 Personal Finance Tracker

A comprehensive Income and Expense tracking application developed as the final assignment for the Java Programming Course. This web application allows users to manage their financial transactions, categorize income and expenses, and view a dashboard summarizing their financial activity.

## ✨ Features

- **Dashboard**: A central view displaying total income, total expenses, and a summary of recent transactions.
- **Transaction Entry**: Easily add new income or expense transactions with associated categories.
- **Transaction History**: View and filter past transactions by type (income/expense), category, and date range.
- **Category Management**: Create, edit, and manage custom categories for both income and expenses.
- **Validation**: Server-side validation to ensure all required transaction details are provided accurately.

## 🛠️ Tech Stack

This project is built using modern Java web technologies:

- **Java 22**: Core programming language.
- **Spring Boot 3.3.3**: Application framework for simplified configuration and setup.
- **Spring Data JPA**: For data persistence and database interactions using Hibernate.
- **Thymeleaf**: Server-side Java template engine for web and UI rendering.
- **MySQL**: Relational database management system for storing application data.
- **Maven**: Dependency management and build tool.

## 📂 Project Structure

```text
Assignment/
│
├── src/main/java/iit/last/Assignment/
│   ├── controller/            # Handles incoming HTTP requests (Dashboard, Transaction, Category, User)
│   ├── models/                # JPA entities representing database tables (Transaction, Category, User)
│   ├── repository/            # Data access interfaces extending JpaRepository
│   └── service/               # Core business logic and transaction processing
│
├── src/main/resources/
│   ├── application.properties # Application and database configuration
│   ├── templates/             # Thymeleaf HTML views (dashboard, transaction_entry, etc.)
│   └── static/                # Static assets (CSS, JS, Images)
│
└── pom.xml                    # Maven dependencies and build configuration
```

## 🚀 Getting Started (Local Development)

Follow these instructions to set up and run the project locally on your machine.

### Prerequisites

- **Java Development Kit (JDK) 22** or higher
- **Maven** (optional, uses wrapper `mvnw`)
- **MySQL Server** installed and running

### Installation Steps

1. **Database Setup:**
   - Open MySQL and create a new database named `Last`:
     ```sql
     CREATE DATABASE Last;
     ```
   - Ensure your MySQL root credentials match the `application.properties` (username: `root`, password: `<empty>`). Modify `application.properties` if your setup is different.

2. **Clone the repository:**
   *(If hosted on GitHub, replace with actual repo link)*
   ```bash
   git clone <repository-url>
   ```

3. **Navigate to the project directory:**
   ```bash
   cd "Assignment"
   ```

4. **Run the application:**
   You can run the application using the Maven wrapper:
   ```bash
   ./mvnw spring-boot:run
   ```
   *(On Windows, use `mvnw.cmd spring-boot:run`)*

5. **Access the Application:**
   Once the server is running, open your web browser and navigate to:
   ```text
   http://localhost:8080/dashboard
   ```

## 📝 License

This project was developed for the Java Programming Course (IIT) and is intended for academic purposes.
