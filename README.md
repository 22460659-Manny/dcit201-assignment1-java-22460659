# DCIT 201 – Programming I
## Java Assignment 1: Object-Oriented Programming

**Full Name:** Kantanko Emmanuel  
**Student ID:** 22460659  
**GitHub Repository:** https://github.com/22460659-Manny/dcit201-assignment1-java

---

## Project Description

This assignment demonstrates the four fundamental principles of Object-Oriented Programming (OOP) in Java: encapsulation, inheritance, polymorphism, and abstraction.

Each question is implemented in a separate folder within the repository.

---

# QUESTION 1: ENCAPSULATION – MOBILE MONEY WALLET

## Description

This question demonstrates encapsulation by protecting the wallet's data through private fields and providing controlled access through methods.

The `MoMoWallet` class manages wallet information and transactions, while `WalletTest` tests the different wallet operations.

## How to Run

From the repository's main directory, execute:

```bash
cd q1-encapsulation
javac *.java
java WalletTest
```

## Program Output

```text
Valid deposit of 8000: true
Invalid deposit of -50: false
Withdraw with wrong PIN: false
Withdraw 500: true
Transfer 300 to Kofi: true
Transfer to null: false
Transfer to same wallet: false
Kofi withdraws more than balance: false
Ama breaks daily limit with 4500: false
Change PIN with wrong old PIN: false
Change PIN to 12: false
Change PIN correctly: true
Withdraw with old PIN: false
Withdraw with new PIN: true
Caught: Phone number must be 10 digits starting with 0
Caught: PIN must be exactly 4 digits
Ama's transactions: 4
Kofi's transactions: 1
Ama Mensah (024****567): GHS 7190.00
Kofi Boateng (020****543): GHS 300.00
```

---

# QUESTION 2: INHERITANCE – TRANSPORT FARES

## Description

This question demonstrates inheritance by creating different vehicle types from a parent class called `Vehicle`.

The class hierarchy is structured as follows:

```text
                 Vehicle
                /   |    \
          Trotro  Taxi  IntercityBus
                           |
                          VipBus
```

- `Vehicle` is the parent class.
- `Trotro`, `Taxi`, and `IntercityBus` inherit from `Vehicle`.
- `VipBus` inherits from `IntercityBus`.

The subclasses reuse inherited properties and methods while implementing their own specific features.

## How to Run

```bash
cd q2-inheritance
javac *.java
java VehicleTest
```

## Program Output

```text
Reg: GR-1234-24 | Capacity: 15 | Route: Accra to Madina
Fare for 20 km: GHS 26.0
--------------------------------
Reg: GW-5678-25 | Capacity: 4 | A/C: Yes
Fare for 20 km: GHS 60.0
--------------------------------
Reg: GT-9012-26 | Capacity: 40 | Company: STC
Fare for 20 km: GHS 80.0
--------------------------------
Reg: GA-3456-27 | Capacity: 30 | Company: VIP Jeoun | Wi-Fi: Yes
Fare for 20 km: GHS 165.0
--------------------------------
```

## Experiment: Attempting to Override a Final Method

The `getRegistrationNumber()` method in the `Vehicle` class is declared using the `final` keyword.

To demonstrate this restriction, an attempt was made to override the method in the `Taxi` subclass.

**Attempted code:**

```java
@Override
public String getRegistrationNumber() {
    return "Modified Registration";
}
```

**Expected compiler error:**

```text
getRegistrationNumber() in Taxi cannot override getRegistrationNumber() in Vehicle
overridden method is final
```

**Explanation:**

The `final` keyword prevents a method from being overridden by subclasses. Therefore, the compiler rejects the attempt to provide another implementation of `getRegistrationNumber()` in the `Taxi` class.

This ensures that the original implementation in the `Vehicle` class remains unchanged.

---

# QUESTION 3: POLYMORPHISM – STAFF PAYROLL

## Description

This question demonstrates polymorphism through method overloading and method overriding.

The classes implemented include:

- `Employee`
- `HourlyEmployee`
- `CommissionEmployee`
- `Intern`

Each subclass overrides inherited methods to provide behaviour specific to its employee type.

The `Payroll` class also demonstrates method overloading through different versions of the `calculateBonus()` method.

## How to Run

```bash
cd q3-polymorphism
javac *.java
java PayrollTest
```

## Program Output

```text
===== STAFF PAYROLL =====
Staff ID: ST001 | Name: Ama Mensah | Role: Salaried | Pay: GHS 5000.0
Staff ID: ST002 | Name: Kofi Boateng | Role: Hourly | Pay: GHS 5700.0
Staff ID: ST003 | Name: Akua Owusu | Role: Commission | Pay: GHS 2500.0
Staff ID: ST004 | Name: Yaw Asante | Role: Intern | Pay: GHS 1200.0

Total Payroll: GHS 14400.0

10% Bonus for Ama: GHS 500.0
20% Bonus for Ama: GHS 1000.0

===== EMPLOYEE DESCRIPTIONS =====
Ama Mensah is a salaried employee.
Kofi Boateng worked 180.0 hours.
Akua Owusu made sales of GHS 10000.0
Yaw Asante is on a fixed amount.
```

## Explanation of Polymorphism

**Compile-time polymorphism:** This is demonstrated through method overloading. The `calculateBonus()` method has different parameter lists, allowing it to perform bonus calculations in different ways.

**Runtime polymorphism:** This is demonstrated through method overriding. Each employee subclass provides its own implementation of methods inherited from `Employee`.

**Why an Employee array works:** An array of type `Employee` can store objects of its subclasses because they inherit from `Employee`. This allows the payroll system to process different employee types using a single array.

---

# QUESTION 4: ABSTRACTION – STUDENT NOTIFICATION SERVICE

## Description

This question demonstrates abstraction through the use of an abstract class and an interface.

The abstract class `Notification` provides common properties and methods for different notification types.

The notification subclasses are:

- `SmsNotification`
- `EmailNotification`
- `PushNotification`

The `Schedulable` interface defines the scheduling behaviour implemented by notification types that support scheduling.

The `NotificationService` class manages notifications, sends them, calculates their total cost, and schedules eligible notifications.

## How to Run

```bash
cd q4-abstraction
javac *.java
java NotificationTest
```

## Program Output

```text
===== SENDING NOTIFICATIONS =====
Channel: SMS | Recipient: 0241234567 | Message: Your examination timetable is ... | Cost: GHS 0.05
Channel: Email | Recipient: student@gmail.com | Message: Your registration has been com... | Cost: GHS 0.0
Channel: App Push | Recipient: tok_123456789 | Message: You have received a new facult... | Cost: GHS 0.0
FAILED: Invalid recipient for SMS notification.
Channel: SMS | Recipient: 0209876543 | Message: This is a very long SMS messag... | Cost: GHS 0.1

Total Notification Cost: GHS 0.15000000000000002

===== SCHEDULING NOTIFICATIONS =====
SMS scheduled for 2026-12-30 10:00 AM to 0241234567
Email scheduled for 2026-12-30 10:00 AM to student@gmail.com
SMS scheduled for 2026-12-30 10:00 AM to 0209876543
```

## Experiment: Attempting to Instantiate an Abstract Class

The `Notification` class is declared abstract. To demonstrate the restriction associated with abstract classes, an attempt was made to create an object directly from `Notification`.

**Attempted code:**

```java
Notification n = new Notification("recipient", "message");
```

**Expected compiler error:**

```text
Notification is abstract; cannot be instantiated
```

**Explanation:**

Java does not allow objects to be created directly from abstract classes. An abstract class is designed to provide a common structure and behaviour for its subclasses.

In this assignment, `SmsNotification`, `EmailNotification`, and `PushNotification` extend the `Notification` class and provide implementations of its abstract methods.

## Abstract Class vs Interface

An **abstract class** can contain instance variables, constructors, abstract methods, and implemented methods. It provides a common foundation for related classes.

An **interface** defines a contract that implementing classes must fulfil. In this assignment, `Schedulable` defines the scheduling behaviour for notification classes that support it.

---

# USE OF AI

AI was used as a learning and troubleshooting aid during this assignment. It helped clarify Java concepts, explain assignment requirements, and troubleshoot programming errors encountered during implementation. The code was reviewed and the programs were tested during development.

---

# CONCLUSION

This assignment provided practical experience in applying the four fundamental principles of Object-Oriented Programming in Java: encapsulation, inheritance, polymorphism, and abstraction. It also strengthened my understanding of classes, objects, constructors, methods, inheritance, interfaces, and abstract classes.