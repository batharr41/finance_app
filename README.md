# Personal Finance Tracker – Java Desktop Application

A desktop application for managing personal income and expenses, built using **Java**, **JavaFX**, **SQLite**, and **java-tabular** for PDF/CSV extraction.

<p align="center">
  <img src="./screenshots/dashboard.png" width="650" />
</p>

---

## 📖 Overview

The **Personal Finance Tracker** is a lightweight Java desktop program that allows users to save, view, import, and manage financial transaction records.  
It supports manual data entry as well as automated extraction of tables from PDF and CSV files using **java-tabular**.

All data is stored locally using **SQLite**, making the app fast, portable, and completely offline.

This project is suitable for learning GUI development, desktop applications, data import workflows, and SQL database integration in Java.

---

## ✨ Features

### 🔹 Dashboard  
A simple landing page that gives quick access to key actions.  
📸 _Screenshot: `./screenshots/dashboard.png`_

<p align="center">
  <img src="./screenshots/dashboard.png" width="650" />
</p>

---

### 🔹 Add Records  
Allows users to manually add finance entries through an easy-to-use form.

Fields include:

- **Date** (date picker)
- **Category** (Salary, Utilities, Entertainment, etc.)
- **Description**
- **Amount**  
  - Positive → Deposits  
  - Negative → Withdrawals

📸 _Screenshot: `./screenshots/add_records.png`_

<p align="center">
  <img src="./screenshots/add_records.png" width="650" />
</p>

---

### 🔹 View Records  
Displays all saved transactions in a sortable table.

Features:

- Multi-row selection  
- Delete selected entries  
- Delete all entries  
- Confirmation dialogs before deletion  

📸 _Screenshot: `./screenshots/view_records.png`_


<p align="center">
  <img src="./screenshots/view_records.png" width="650" />
</p>

---

### 🔹 Import Records (PDF/CSV)
A powerful feature that imports transaction data from PDF or CSV files.

Users can:

- Select a PDF/CSV file  
- Enter keywords to detect table starts  
- Filter out rows based on unwanted words  
- Map extracted columns to:
  - Date  
  - Category  
  - Description  
  - Amount  
  - Withdrawn  
  - Deposited  

Preview data before saving to the database.

📸 _Screenshot: `./screenshots/import_records.png`_  


<p align="center">
  <img src="./screenshots/import_records.png" width="650" />
</p>

---

# 🧰 Technologies Used

| Technology | Purpose |
|-----------|----------|
| **Java 24** | Main programming language |
| **JavaFX** | User interface and layouts |
| **SQLite** | Embedded database |
| **JDBC** | Database connectivity |
| **Maven** | Build and dependency management |
| **IntelliJ IDEA** | Development environment |
| **java-tabular** | PDF and CSV table extraction |
| **CSS (JavaFX)** | UI styling |
| **Scene Builder** | Creating FXML Layouts |

---

# 🔧 Installation & Running the Project

## **Prerequisites**

- Java **24 or newer**
- Git
- IntelliJ IDEA (Community or Ultimate)
- Maven (IntelliJ includes an embedded Maven)

---

## **1. Clone the repository**

```bash
git clone https://github.com/bathar41/PersonalFinanceTracker.git
cd PersonalFinanceTracker
```

## 2. Open in IntelliJ

1. Open **IntelliJ IDEA**
2. Go to **File → Open**
3. Select the project folder
4. IntelliJ will automatically detect and load **Maven** dependencies

---

## 3. Run the Application

In IntelliJ:
1. Navigate to:
```
src/main/java/Main.java
```

2. Click **Run ▶** (the green play button)

