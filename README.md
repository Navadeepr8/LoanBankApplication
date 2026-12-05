# 🏦 Personal Loan Console-Based Banking Project

## 📌 Project Overview

The **Personal Loan Console-Based Banking Project** is a Java application that simulates a real-world personal loan approval system.

The application collects customer details through console input, validates KYC information, checks loan eligibility, and determines whether a loan should be approved or rejected based on predefined criteria.

## 🎯 Key Features

- Customer details collection through console input.
- Aadhaar number validation.
- PAN card validation using Regular Expressions.
- Mobile number validation.
- CIBIL score verification.
- Salary eligibility checking.
- Age eligibility checking.
- Automatic loan approval or rejection.
- Displays ROI and address details for eligible customers.

## 🛠️ Technologies Used

- **Programming Language:** Java
- **Concepts:** Object-Oriented Programming (OOP)
- **IDE:** Eclipse / VS Code
- **Input Handling:** Scanner Class
- **Validation:** Regular Expressions (Regex)

## 🧱 OOP Concepts Implemented

### 1. Inheritance

Used inheritance to establish a relationship between the parent and child classes.

- `Loan` – Parent class containing common loan functionalities.
- `PersonalLoan` – Child class containing personal loan-specific functionalities.

**Advantage:** Promotes code reusability and avoids duplicate code.

### 2. Encapsulation

Application logic and functionalities are organized into separate methods and classes, improving code organization and maintainability.

### 3. Polymorphism

Explored parent and child reference scenarios:

```java
PersonalLoan pl = new PersonalLoan();

Loan l1 = new Loan();

Loan l2 = new PersonalLoan();
```

These examples demonstrate inheritance-based object creation and upcasting. Runtime polymorphism is demonstrated when overridden methods are invoked through a parent reference.

## 🔄 Application Workflow

1. Application starts with a welcome message.
2. Creates a `PersonalLoan` object.
3. Collects customer information.
4. Validates KYC details.
5. Checks loan eligibility.
6. Determines loan approval or rejection.
7. Displays the result.

## 📋 Validation & Eligibility Criteria

| Field | Validation Criteria |
|---|---|
| Aadhaar Number | Exactly 12 digits |
| PAN Number | ABCDE1234F format |
| Mobile Number | 10 digits, starting with 6–9 |
| CIBIL Score | Greater than 760 |
| Annual Salary | Greater than ₹10,00,000 |
| Age | Greater than 25 years |

## 🏁 Loan Decision Logic

The application evaluates all eligibility conditions.

**Loan Approved:**
- Customer satisfies all eligibility conditions.
- Displays the applicable Rate of Interest (ROI).
- Displays address details.
- Confirms document information.

**Loan Rejected:**
- Customer fails to satisfy one or more eligibility conditions.
- Displays a loan rejection message.

## 📂 Project Structure

```text
PersonalLoanConsole_Based_Banking_Project/
│
├── Loan.java
├── PersonalLoan.java
└── README.md
```

*Note: Update the project structure if you add more Java files.*

## 💻 Sample Output

```text
Welcome to Vcube Personal Loan Banking !!

Enter Customer Details:

Enter CIBIL Score:
Enter Annual Salary:
Enter Age:
Enter Aadhaar Number:
Enter PAN Number:
Enter Phone Number:

Congratulations !!
Your Personal Loan is Approved.

Rate of Interest: [Applicable ROI]
```

*The output is illustrative and may vary depending on your implementation.*

## ⚠️ Current Project Limitations

- No database integration.
- No real-time Aadhaar or PAN verification.
- No OTP authentication.
- Basic exception handling.
- No separate service or repository layers.
- Console-based interface only.

## 🚀 Future Enhancements

The project can be upgraded with the following technologies and features:

- Spring Boot for REST API development.
- MySQL database integration.
- Exception handling and custom exceptions.
- Service Layer and Repository Layer architecture.
- DTO (Data Transfer Object) implementation.
- OTP-based mobile verification.
- Web-based user interface.

## 🎓 Learning Outcomes

Through this project, I gained practical experience in:

- Java inheritance and class relationships.
- Understanding parent and child references.
- Object creation and upcasting.
- Code reusability.
- Method-based application design.
- Regular Expression validation.
- Implementing real-world business logic using Java.

## 👨‍💻 Developer

**Navadeep Kumar Varukolu**

B.Tech – Computer Science and Engineering

**Project:** Personal Loan Console-Based Banking Application

---

⭐ If you find this project interesting, feel free to explore the source code!
