# Laboratory 6 – Smart Home Control System

## Overview
This laboratory involves developing a **Smart Home Control System** in Java.  
Students will model various smart devices such as air conditioners, lamps, televisions, and microwaves, and implement methods to control and monitor them.  
The activity emphasizes **polymorphism, method overriding, and encapsulation**, while managing multiple devices through a common parent type.

---

## Goals
- Implement method overriding to allow different behaviors for each device subclass  
- Use polymorphic references (parent class → child object)  
- Demonstrate runtime polymorphism with dynamic method calls  
- Store multiple devices in arrays or lists and operate on them collectively  
- Apply encapsulation to device attributes for controlled access

---

## Java Concepts Applied
- Classes and inheritance  
- Method overriding for device-specific behavior  
- Polymorphism and dynamic binding  
- Encapsulation with private fields and setter/getter methods  
- Arrays or lists of parent type (`Device`) to hold multiple device objects  
- Object-oriented modeling of real-world smart home systems

---

## Project Structure
Laboratory06-SmartHome/
├── src/
└── SmartHomeControl.java
└── README.md

---


### File Details
- **Device Class** – Base class for all smart home devices. Contains power status and common methods for turning devices on or off.  
- **AirConditioner Class** – Subclass with fan speed and temperature attributes, with overridden status display.  
- **LampShade Class** – Subclass with brightness and light color, supports copying another lamp object.  
- **Television Class** – Subclass with channel and volume attributes, displays status differently.  
- **Microwave Class** – Subclass with timer and temperature attributes, overrides display methods.  
- **SmartHomeControl.java** – Main program that:
  - Contains all the subclasses.
  - Instantiates various devices with default or custom values  
  - Turns devices on and off using a polymorphic method  
  - Checks how many devices are currently powered on

---

## Instructions to Run
1. Save `SmartHomeControl.java` in the `src` folder.  
2. Open the project in a Java IDE (Eclipse, IntelliJ IDEA, or NetBeans).  
3. Run `SmartHomeControl.java`.  
4. Observe the device power status updates, attribute changes, and device counting output.

---

## Features
- **Device Control**: Turn devices on or off through a common interface in the parent class  
- **Polymorphism**: Allows each subclass to behave uniquely while using parent-type references  
- **Encapsulation**: Attributes are private and updated through setter methods that display current state  
- **Device Status Display**: Each device shows its current configuration when powered on  
- **Collection Handling**: Multiple devices are stored in an array or list, demonstrating polymorphic management

---

## Notes
- The activity models a realistic smart home environment using object-oriented principles  
- Demonstrates dynamic binding, method overriding, and polymorphism in Java  
- Encapsulation ensures device attributes are safely updated and displayed immediately  
- The system is designed for flexibility to add more device types in the future



