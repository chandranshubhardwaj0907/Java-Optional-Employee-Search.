
# Employee Search Using Optional in Java

## Overview
A simple Java program demonstrating how to search for an employee by ID using the Stream API and Optional.

## Concepts Covered
- Java Classes and Objects
- ArrayList / List
- Stream API
- filter()
- findFirst()
- Optional
- map()
- orElse()

## How It Works
1. Create an Employee class with ID, name, and salary.
2. Use the Stream API to filter employees by ID.
3. Use findFirst() to return an Optional<Employee>.
4. Use map() to extract employee details.
5. Use orElse() to handle cases where an employee is not found.

## Run the Program

```bash
javac EmployeeSearch.java
java EmployeeSearch
```

## Example Output

```text
Rahul
Employee Name: Rahul, Salary: 50000.0
```
