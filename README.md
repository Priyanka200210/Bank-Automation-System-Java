# Bank Automation System (Console Based) - Java
A Java-based console application that automates the basic banking operations of a branch.
This project simulates **account management, transactions, interest calculation, and end-of-day reporting**.

## Features
### 1. Over-the-Counter Activities
🔹Cash deposit  
🔹Cash withdrawal  
🔹Check balance

### 2. Account Lifecycle Management
Supports creation and management of different account types:
#### Savings Account    
#### Salary Account   
#### Current Account      
#### Loan Account    

Each account type follows the rules defined below:

### Account Rules:
#### Savings Account
Used for personal use  
Must maintain minimum balance of ₹10,000 

#### Salary Account
Same as savings account
**Must have at least one transaction every 2 months**
If inactive → **Account is frozen and user is notified**  

#### Current Account
No restrictions
Allows **overdraft facility** with a predefined limit

#### Loan Account
Starts with a **negative balance equal to loan amount**  
Interest is calculated on outstanding loan balance  
Tracks the **amount repaid** by the customer  

### Interest Calculation
Calculates interest based on account type  
Loan accounts calculate interest on negative balance
End-of-day processing supported

### End-of-Day Report
System generates a summary:  
Total deposits  
Total withdrawals  

#### Technologies Used
Java (Core Java)  
Object-Oriented Programming  
Console-based interface  

# Author
Priyanka Kadam
