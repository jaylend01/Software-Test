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
