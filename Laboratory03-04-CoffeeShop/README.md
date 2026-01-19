# Laboratory 3 & 4 – Coffee Shop Rewards System

## Overview
In these laboratories, students will develop a **Coffee Shop Rewards System** using Java.  
The system tracks customer points for purchases and allows reward redemption once a threshold is reached.  
This activity highlights object-oriented principles such as constructors, static members, and object manipulation in a real-world context.

---

## Goals
- Implement default and parameterized constructors for object creation  
- Use the `this` keyword to reference instance variables and methods  
- Create and manipulate static variables and static methods  
- Apply object-oriented principles in a practical scenario involving customers and rewards

---

## Java Concepts Applied
- Classes and objects  
- Constructors (default and parameterized)  
- Static variables and methods  
- Instance methods and object manipulation  
- Conditional logic for reward redemption  
- Arrays or lists to store and manage multiple objects

---

## Project Structure
Laboratory03-04-CoffeeShop/
├── src/
│ ├── Customer.java
│ └── CoffeeShop.java
└── README.md

---


### File Details
- **Customer.java** – Represents a coffee shop customer with:
  - Instance variables: `name`, `points`  
  - Static variable: `totalCustomers`  
  - Methods: `addPoints()`, `redeemReward()`, `displayCustomerInfo()`, `getAllowedRewardsRedemption()`  
  - Static method: `displayTotalCustomers()`  
- **CoffeeShop.java** – Main program that:
  - Creates multiple customers using different constructors  
  - Updates points for multiple transactions  
  - Redeems rewards automatically for eligible customers  
  - Displays customer information and tracks total customers

---

## Instructions to Run
1. Save `Customer.java` and `CoffeeShop.java` in the `src` folder.  
2. Open the project in a Java IDE.  
3. Run `CoffeeShop.java`.  
4. Observe points updates, reward redemption, and total customer tracking.

---

## Features
- **Customer Creation**: Supports default and parameterized constructors  
- **Points Management**: Tracks points for multiple transactions per customer  
- **Reward Redemption**: Automatically checks if points meet the threshold and redeems rewards  
- **Static Tracking**: Tracks the total number of customers in the system  
- **Information Display**: Shows detailed information for each customer  
- **Polymorphic Design**: Supports addition of new customers with minimal code changes

---

## Notes
- Each customer object is independent, but total customer count is shared using a static variable  
- Methods provide encapsulated access to customer data  
- Demonstrates practical OOP concepts including constructors, static members, and modular design in a real-world scenario
