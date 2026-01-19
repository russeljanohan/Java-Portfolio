# Laboratory 7 – Order Management System

## Overview
In this laboratory, students will build a **simple Order Management System** for an online store using Java.  
The system demonstrates **abstraction, encapsulation, and collection handling**, while modeling orders, payments, and their statuses.  
It emphasizes secure data access, proper object-oriented design, and the use of packages for organization.

---

## Goals
- Apply abstraction through abstract classes and interfaces to define system behavior  
- Implement encapsulation with private fields and controlled access via methods  
- Use enums to represent fixed order states safely  
- Organize classes into logical packages  
- Manage multiple orders using `ArrayList` and safely traverse them with an `Iterator`

---

## Java Concepts Applied
- Abstract classes and abstract methods  
- Interfaces to define contracts (Payable)  
- Encapsulation using private fields and validated setters/getters  
- Enum usage (`OrderStatus`) for fixed states  
- Packages for better class organization  
- Collections (`ArrayList`) and iteration using `Iterator`  

---

## Project Structure
Laboratory07-OrderManagement/
├── src/
│ ├── com/store/order/
│ │ ├── Order.java
│ │ ├── OnlineOrder.java
│ │ └── OrderStatus.java
│ ├── com/store/payment/
│ │ └── Payable.java
│ └── com/store/main/
│ └── OrderApp.java
└── README.md

---


### File Details
- **OrderStatus.java** – Enum representing order states: `PENDING`, `PAID`, `SHIPPED`, `CANCELLED`.  
- **Order.java** – Abstract class defining common behavior for all orders:
  - Private fields: `orderId`, `amount`, `status`  
  - Abstract method: `processOrder()`  
  - Concrete method: `getOrderSummary()`  
  - Getters for all fields, setter for `amount` with validation  
- **OnlineOrder.java** – Concrete class extending `Order` and implementing `Payable`:
  - Overrides `processOrder()` to display order processing steps  
  - Implements `pay()` to mark the order as PAID  
- **Payable.java** – Interface that defines the `pay()` method for payment behavior  
- **OrderApp.java** – Main program that:
  - Creates an `ArrayList<Order>` to hold multiple orders  
  - Adds at least three `OnlineOrder` objects  
  - Uses an `Iterator` to display order summaries and remove cancelled orders

---

## Instructions to Run
1. Save all classes in their respective packages under the `src` folder.  
2. Open the project in a Java IDE (Eclipse, IntelliJ IDEA, or NetBeans).  
3. Run `OrderApp.java`.  
4. Observe the creation, processing, and payment of orders.  
5. Check that cancelled orders are removed correctly using an `Iterator`.

---

## Features
- **Abstraction**: `Order` class defines a common structure for all orders  
- **Encapsulation**: Private fields and controlled access via methods ensure data safety  
- **Payment Handling**: `Payable` interface ensures consistent payment behavior  
- **Enum Usage**: `OrderStatus` provides safe, fixed states for orders  
- **Collection Management**: `ArrayList<Order>` and `Iterator` are used for safe traversal and modification  
- **Package Organization**: Classes are organized logically by responsibility

---

## Notes
- The system models a simplified online order scenario while demonstrating OOP best practices  
- Iterator-based traversal maintains encapsulation by avoiding direct index-based access  
- Methods and classes are designed for readability, modularity, and potential future expansion
