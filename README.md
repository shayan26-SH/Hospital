# Hospital Billing System - Decorator Design Pattern

## Project Description

This project demonstrates the **Decorator Design Pattern** using a simple hospital billing system.

The system starts with a basic medical service called **BasicConsultation**. Extra hospital services such as **BloodTest**, **XRay**, **MRID**, and **Medicine** can be added dynamically without changing the original `BasicConsultation` class.

This design allows the hospital bill to grow step by step depending on which services the patient receives.

---

## Design Pattern Used

### Structural Design Pattern: Decorator Pattern

The **Decorator Pattern** is used to add new responsibilities or features to an object dynamically.

In this project, each extra hospital service wraps around a `MedicalService` object and adds its own cost and description.

Example:

```java
MedicalService service = new BasicConsultation(100.00);
service = new BloodTest(service);
service = new XRay(service);
service = new Medicine(service);
