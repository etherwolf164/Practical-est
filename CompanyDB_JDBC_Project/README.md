# JDBC MySQL Connection Example

## 📘 Description
This project demonstrates how to connect a **Java program** to a **MySQL database** using JDBC and display all records from the `Employee` table in a tabular format.

## 🛠️ Setup Instructions
1. Install MySQL and ensure it is running.
2. Run the SQL script `CompanyDB.sql` in MySQL Workbench or terminal:
   ```sql
   SOURCE CompanyDB.sql;
   ```
3. Compile and run the Java program:
   ```bash
   javac EmployeeDisplay.java
   java EmployeeDisplay
   ```

## ⚙️ Database Configuration
- **Database:** CompanyDB  
- **Table:** Employee (employee_id, name, salary)
- **Username:** root  
- **Password:** 1234  

## 📊 Sample Output
```
--------------------------------------------------
Employee ID     Name                 Salary
--------------------------------------------------
101             Riya Sharma          50000.00
102             Aditya Verma         60000.00
103             Kiran Rao            55000.00
104             Sneha Mishra         70000.00
--------------------------------------------------
```

---
Author: Kishor Kumar  
Language: Java  
Topic: JDBC Connection with MySQL
