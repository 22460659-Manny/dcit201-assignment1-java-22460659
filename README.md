# DCIT 201 – PROGRAMMING I
## JAVA ASSIGNMENT 1

**Student Name:** Kantanko Emmnanuel  
**Student ID:** 22460659 
**Course:** DCIT 201 – Programming I  
**Assignment:** Object-Oriented Programming in Java

---

# INTRODUCTION

This assignment focuses on the four fundamental principles of Object-Oriented Programming (OOP) in Java:

1. Encapsulation
2. Inheritance
3. Polymorphism
4. Abstraction

Each principle is demonstrated through a practical programming task. Each question is organised in its own folder, with the required Java classes and test programs.

---

# QUESTION 1: ENCAPSULATION – MoMoWallet

## Description

This question demonstrates encapsulation through a Mobile Money Wallet system.

The MoMoWallet class manages wallet information and operations such as deposits, withdrawals, transfers, PIN changes and transaction tracking.

## Application of Encapsulation

Encapsulation is achieved by declaring the wallet's data fields as private.

This prevents other classes from accessing or modifying the wallet information directly.

Public methods provide controlled access to the wallet operations.

## Main Features

- Depositing money into a wallet.
- Withdrawing money using the correct PIN.
- Transferring money between wallets.
- Changing the wallet PIN.
- Validating phone numbers and PINs.
- Tracking the number of transactions.
- Displaying wallet information and balances.

## Conclusion

This implementation demonstrates how encapsulation protects sensitive data and allows access through controlled methods.

---

# QUESTION 2: INHERITANCE – TRANSPORT FARES

## Description

This question demonstrates inheritance using a transport fare management system.

The system contains different types of vehicles, including trotros, taxis, intercity buses and VIP buses.

## Class Hierarchy

```text
                 Vehicle
                    |
          ---------------------
          |         |         |
        Trotro    Taxi   IntercityBus
                              |
                            VipBus
```

## Application of Inheritance

The Vehicle class serves as the parent class containing common properties and methods shared by all vehicles.

These include:

- Registration number
- Capacity
- Base fare
- Fare calculation
- Vehicle details

The subclasses inherit these shared features and implement their own specific requirements.

### Trotro

Adds a route and calculates fares using GHS 0.80 per kilometre.

### Taxi

Has a fixed capacity of four passengers. Air-conditioned taxis receive a 20% fare increase.

### IntercityBus

Adds a company name and inherits the normal fare calculation.

### VipBus

Extends IntercityBus and applies a 1.5 multiplier to the inherited fare calculation. It also includes Wi-Fi information.

## Final Method Experiment

The getRegistrationNumber() method in Vehicle is declared as final.

I attempted to override this method in the Taxi class.

**Compiler error (representative message):**

```text
error: getRegistrationNumber() in Taxi
cannot override getRegistrationNumber() in Vehicle
overridden method is final
```

## Explanation

The error occurs because a method declared as final cannot be overridden by a subclass.

Therefore, Taxi inherits the original getRegistrationNumber() method from Vehicle without modifying it.

## Conclusion

This question demonstrates how inheritance reduces code duplication and allows related classes to share common properties and methods.

---

# QUESTION 3: POLYMORPHISM – STAFF PAYROLL

## Description

This question demonstrates polymorphism through a staff payroll management system.

The system handles four types of employees:

- Salaried employees
- Hourly employees
- Commission employees
- Interns

## Compile-time Polymorphism

Compile-time polymorphism is demonstrated through method overloading in the Payroll class.

The calculateBonus() method has two overloaded versions:

1. calculateBonus(Employee e)
2. calculateBonus(Employee e, double percent)

Both methods calculate bonuses, but they accept different arguments.

Java determines which method to execute based on the arguments supplied.

## Run-time Polymorphism

Run-time polymorphism is demonstrated through method overriding.

The HourlyEmployee and CommissionEmployee classes override calculatePay() and getRole().

The Intern class overrides getRole().

Each subclass provides its own implementation of the inherited methods.

## Why Employee[] Can Store Different Employee Types

All the employee classes inherit from the Employee parent class.

Therefore, objects of these subclasses can be stored in a single Employee[] array.

When an overridden method is called, Java determines the actual object type at runtime and executes the appropriate implementation.

For example, an HourlyEmployee object calculates its pay using the hourly payment rules, even though it is stored as an Employee reference.

## Conclusion

This implementation demonstrates how polymorphism allows different employee types to be handled through a common parent class while maintaining their individual behaviours.

---

# QUESTION 4: ABSTRACTION – STUDENT NOTIFICATION SERVICE

## Description

This question demonstrates abstraction through a student notification service.

The system sends notifications through three channels:

- SMS
- Email
- App Push Notification

## Abstract Class: Notification

Notification is an abstract class because it provides common properties and behaviours shared by all notification types.

It contains:

- Recipient
- Message
- Getters
- send() method

It also declares abstract methods that must be implemented by its subclasses.

## Interface: Schedulable

Schedulable is an interface that defines the scheduling behaviour.

SmsNotification and EmailNotification implement this interface, while PushNotification does not.

## Attempt to Instantiate Notification

I attempted to create an object directly from the Notification abstract class.

**Compiler error (representative message):**

```text
error: Notification is abstract;
cannot be instantiated
```

## Explanation

The error occurs because an abstract class cannot be instantiated directly.

Instead, objects must be created from its concrete subclasses, such as SmsNotification, EmailNotification and PushNotification.

## NotificationService

The NotificationService class manages a list of notifications.

It provides methods to:

- Add notifications.
- Send all notifications.
- Calculate the total cost of valid notifications.
- Schedule valid notifications that implement Schedulable.

## Conclusion

Abstraction allows the notification service to work with the general Notification class without depending on the specific implementation details of each notification channel.

---

# LEARNING AND DEVELOPMENT

During the completion of this assignment, I used ChatGPT as a learning and troubleshooting aid.

It helped me understand the assignment requirements, clarify Object-Oriented Programming concepts and identify and resolve programming errors encountered during implementation.

I used this assistance to improve my understanding of the concepts and to work through the programming tasks and testing process.

The assignment provided practical experience in applying the four principles of Object-Oriented Programming using Java.

---

# GENERAL CONCLUSION

This assignment has provided practical experience in Java programming and Object-Oriented Programming.

Through the four questions, I gained a better understanding of:

- Encapsulation and data protection.
- Inheritance and code reusability.
- Polymorphism through method overloading and overriding.
- Abstraction through abstract classes and interfaces.

I also gained experience creating Java classes, using constructors, implementing methods, testing programs and managing source code using Git and GitHub.

