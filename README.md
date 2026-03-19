
# MotorPH Payroll System

**Course:** MO-IT101 – Computer Programming 1  
**Milestone:** Milestone 2 – Initial Code Implementation  
**Sophia Reine Pagatpatan** 

---

Details

**Note:**  
I decided to work individually too outside the group of **Harty Joy Villegas** and **Kimberly Joy Goyena**.

---

# Program Details

The **MotorPH Payroll System** is a Java console-based application that simulates a simplified payroll processing system.

The program reads employee information and attendance records from an **Excel dataset** and calculates payroll results based on the number of hours worked during payroll cutoffs.

The system performs the following functions:

- Reads employee information from an Excel file
- Processes attendance records
- Calculates total hours worked
- Computes gross salary based on hourly rate
- Applies government deductions
- Calculates net salary
- Displays payroll summaries in the console

The program uses the **Apache POI library** to read and process Excel files containing employee and attendance data.

---

# Login Credentials

**Valid usernames**

```
employee
payroll_staff
```

**Password**

```
12345
```

If the login credentials are incorrect, the program displays:

```
Invalid username or password
```

and the program terminates.

---

# Program Execution Flow

```
Start Program
      ↓
User Login
      ↓
Validate Credentials
      ↓
Load Excel Workbook
      ↓
Retrieve Employee Information
      ↓
Process Attendance Records
      ↓
Calculate Hours Worked
      ↓
Compute Gross Salary
      ↓
Apply Government Deductions
      ↓
Calculate Net Salary
      ↓
Display Payroll Summary
```

---

# Employee Access

If the user logs in as **employee**, the system displays:

```
1 Enter Employee Number
2 Exit Program
```

When a valid employee number is entered, the system displays:

- Employee Number
- Employee Name
- Birthday

If the employee number does not exist:

```
Employee number does not exist
```

---

# Payroll Staff Access

If the user logs in as **payroll_staff**, the system displays:

```
1 Process Payroll
2 Exit Program
```

If **Process Payroll** is selected:

```
1 One Employee
2 All Employees
3 Exit
```

---

# One Employee Payroll

The payroll staff enters an **employee ID**.

If the employee exists in the dataset, the system retrieves the employee details and computes payroll information.

Payroll records are displayed for the period **June to December**.

---

## First Cutoff

```
Cutoff Date: June 1 to June 15
Total Hours Worked
Gross Salary
Net Salary
```

---

## Second Cutoff

```
Cutoff Date: June 16 to June 30
Total Hours Worked
Gross Salary
```

Each Deduction

```
SSS
PhilHealth
Pag-IBIG
Tax
```

Total Deductions  
Net Salary

Government deductions are applied during the **second payroll cutoff**.

---

# Payroll Rules Implemented

The system follows payroll rules provided in the assignment instructions.

## Working Hours

Only working hours within the following schedule are counted:

```
8:00 AM to 5:00 PM
```

Example calculations:

| Login | Logout | Hours Worked |
|------|------|------|
| 8:30 AM | 5:30 PM | 7.5 hours |
| 8:05 AM | 5:00 PM | 8 hours |
| 8:05 AM | 4:30 PM | 7.5 hours |

Extra hours outside the official working schedule are **not included in payroll computation**.

---

# Government Deductions

Before computing deductions, the program combines the two payroll cutoffs.

```
Total Gross Salary = First Cutoff + Second Cutoff
```

The following deductions are calculated:

- SSS Contribution
- PhilHealth Contribution
- Pag-IBIG Contribution
- Withholding Tax

Net salary is computed after subtracting total deductions.

---

# Data Source

The system reads employee and attendance data from the Excel dataset:

```
MotorPH_MS2_PiaCharmell_Employee_Data
```

Dataset contents:

| Data | Description |
|------|------|
| Employee ID | Unique employee number |
| Employee Name | Full name of employee |
| Birthday | Employee birthdate |
| Hourly Rate | Salary per hour |
| Attendance Records | Login and logout times |

The program reads this dataset using **Apache POI**.

---

