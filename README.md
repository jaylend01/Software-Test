# 🛠️ Grand Strand Systems Services

![Java](https://img.shields.io/badge/Java-orange)
![JUnit 5](https://img.shields.io/badge/JUnit-5-green)
![Tests](https://img.shields.io/badge/tests-62%20passing-brightgreen)

This project provides Java back-end services for managing contacts, tasks, and appointments in a mobile application. Each service validates its input and stores records in memory using unique IDs. Contacts and tasks can be added, updated, and deleted, while appointments can be added and deleted. The included JUnit 5 tests verify input validation and service operations.

```mermaid
flowchart LR
    App[📱 Mobile App] --> C[👤 Contact Service]
    App --> T[✅ Task Service]
    App --> A[📅 Appointment Service]
```

## Reflections

### How can I ensure that my code, program, or software is functional and secure?

I write JUnit 5 tests alongside my code. The 62 tests in this project cover valid and invalid input, such as null values, fields that are too long, and duplicate IDs, and I run them after every change to catch problems early. For security, each class validates input before storing it, IDs are unique so records can't be overwritten, and fields are private with controlled access.

### How do I interpret user needs and incorporate them into a program?

I turn requirements into specific rules, such as field lengths and which actions each service supports, then build each one as a feature with at least one test. For example, contacts and tasks can be updated while appointments can only be added and deleted. When a requirement is unclear, I ask questions or document my assumptions rather than guess.

### How do I approach designing software?

I break the problem into small, focused pieces. Each service (contacts, tasks, appointments) has its own class with one responsibility, which makes the code easier to read, test, and change. I plan the data, validation, and connections first, then build in small steps, testing as I go. I prefer simple, consistent designs that are easy to extend, such as swapping in-memory storage for a database later.
