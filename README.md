# 🏦 Java Banking Backend System (JDBC)

This project is a **Core Java based Banking Backend System** developed using **JDBC** to demonstrate database-driven application development without any frameworks.  
It focuses on fundamental backend concepts such as database connectivity, DAO pattern, and transaction handling.

---

## 📌 Features

- Customer account creation
- Deposit and withdrawal operations
- Balance enquiry
- Fund transfer between accounts
- Transaction history management
- Secure database interaction using JDBC

---

## 🛠️ Technologies Used

- **Java (Core Java)**
- **JDBC (Java Database Connectivity)**
- **MySQL**
- **Notepad++ (Development)**
- **Command Line (Compilation & Execution)**

---

## 📂 Project Structure

BankProject/
├── src/
│ └── com/wipro/bank/
| |\_\_ bean/
│ ├── dao/
│ ├── DBUtil/
│ └── service/
├── lib/
│ └── mysql-connector-j-9.2.0.jar
|**_ BankDAO.java
|_** BankMain.java
|**_ DBUtil.java
|_** InsufficientFundsException.java
├── README.md
└── .gitignore

# -d creates the package automatically as mentioned in source file eg. java -d . \*.java

# '\*' for all source file , it compile all source file at once

## how to Compile:

javac -cp "lib/mysql-connector-j-9.2.0.jar;." . BankMain.java

## how to Run:

java -cp "lib/mysql-connector-j-9.2.0.jar;" com.wipro.bank.service.BankMain
