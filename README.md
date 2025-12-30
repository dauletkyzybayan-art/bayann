# Vehicle Management System

## Project Overview
This project demonstrates basic Object-Oriented Programming concepts in Java such as inheritance, abstraction, and method overriding.

The system includes different types of vehicles that share a common base class.

---

## Class Hierarchy
Vehicle is an abstract superclass.
Car, Motorcycle, and Truck are subclasses that extend Vehicle.

Each subclass overrides the startEngine and stopEngine methods.

---

## How to Run

1. Open the src folder
2. Compile all files:
   javac *.java
3. Run the program:
   java Main

---

## Reflection
Inheritance helped reduce code duplication by placing common fields and methods in the Vehicle class.
Method overriding allowed each vehicle type to have its own engine behavior while using the same method names.

At first, understanding abstract classes was challenging, but it became clear that they are useful for creating a common structure for related classes.
