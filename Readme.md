# 🚀 Enterprise REST Assured API Automation Framework

![Java](https://img.shields.io/badge/Java-17-red?style=for-the-badge&logo=java)
![Rest Assured](https://img.shields.io/badge/Rest%20Assured-API%20Testing-00A98F?style=for-the-badge)
![TestNG](https://img.shields.io/badge/TestNG-Test%20Framework-orange?style=for-the-badge)
![Maven](https://img.shields.io/badge/Maven-Build%20Tool-C71A36?style=for-the-badge&logo=apachemaven)
![Jenkins](https://img.shields.io/badge/Jenkins-CI/CD-D24939?style=for-the-badge&logo=jenkins)
![License](https://img.shields.io/badge/License-MIT-blue?style=for-the-badge)

---

# 📖 Overview

This project is a scalable **REST API Automation Framework** developed using **Rest Assured**, **Java**, and **TestNG** following enterprise automation best practices.

The framework automates complete CRUD operations against the **Swagger PetStore REST API**, supports **Data Driven Testing**, generates **HTML execution reports**, provides detailed **Log4j2 logging**, and is designed for seamless CI/CD integration.

---

# 🎯 Project Objectives

- Automate REST API testing
- Validate complete CRUD operations
- Generate reusable API framework
- Implement Data Driven Testing
- Generate execution reports
- Support Jenkins CI/CD
- Improve API regression efficiency

---

# ✨ Key Features

- ✅ Enterprise API Automation Framework
- ✅ CRUD API Testing
- ✅ Rest Assured
- ✅ Java
- ✅ TestNG
- ✅ Maven
- ✅ Log4j2 Logging
- ✅ Extent Reports
- ✅ Apache POI Excel Utility
- ✅ Java Faker Dynamic Data
- ✅ Data Provider
- ✅ Request & Response Validation
- ✅ JSON Payload Validation
- ✅ Reusable Endpoint Classes
- ✅ Jenkins Ready
- ✅ CI/CD Ready

---

# 🏗 Framework Architecture

> Add your architecture diagram here

```
Test Data
(Excel / Faker)
        │
        ▼
TestNG Test Layer
        │
        ▼
Endpoint Layer
        │
        ▼
Request Specification
        │
        ▼
REST Assured
        │
        ▼
Swagger PetStore API
        │
        ▼
Response Validation
        │
        ▼
Logging (Log4j2)
        │
        ▼
Extent Reports
        │
        ▼
Jenkins CI/CD
```

---

# 🧱 Framework Structure

```
REST-Assured-Framework
│
├── src/test/java
│      ├── test
│      │      userTest.java
│      │      DDTests.java
│      │
│      ├── payload
│      │      User.java
│      │
│      ├── Endpoints
│      │      UserEndpoint.java
│      │      UserEndpoint2.java
│      │
│      ├── utilities
│      │      DataProviders.java
│      │      ExcelUtility.java
│      │
│      └── reports
│
├── testData
│      users.xlsx
│
├── logs
│
├── reports
│
├── pom.xml
│
└── testng.xml
```

---

# 🔄 Automated Test Flow

```
Generate Test Data
        │
        ▼
POST User
        │
        ▼
Validate Status Code
        │
        ▼
GET User
        │
        ▼
Validate Response
        │
        ▼
PUT User
        │
        ▼
Validate Updated User
        │
        ▼
DELETE User
        │
        ▼
Validate Deletion
        │
        ▼
Generate Reports
```

---

# 📌 Test Scenarios

## User API

- Create User
- Read User
- Update User
- Delete User

---

## Validation

- Status Code Validation
- Response Body Validation
- JSON Validation
- Dynamic Data Validation

---

## Data Driven Testing

- Excel Driven Tests
- Multiple User Creation
- Bulk User Deletion

---

# 💻 Technology Stack

| Category | Technology |
|----------|------------|
| Language | Java |
| API Testing | Rest Assured |
| Framework | TestNG |
| Build Tool | Maven |
| Logging | Log4j2 |
| Reporting | Extent Reports |
| Test Data | Apache POI |
| Dynamic Data | Java Faker |
| Version Control | Git |
| CI/CD | Jenkins |
| API | Swagger PetStore |

---

# 📂 Design Pattern

The framework follows a modular architecture:

- Endpoint Layer
- Payload Layer
- Utility Layer
- Test Layer
- Reporting Layer

Benefits:

- High Reusability
- Easy Maintenance
- Better Readability
- Scalable
- Modular

---

# 📊 Business Impact

This framework demonstrates enterprise-grade API automation practices by:

- Reduced manual API regression effort by over **80%**
- Automated complete CRUD workflows
- Eliminated hardcoded test data using Java Faker
- Improved debugging with structured Log4j2 logging
- Generated detailed HTML execution reports
- Increased framework maintainability through reusable endpoint classes

---

# 📋 Challenges Solved

- Dynamic API test data generation
- Maintaining reusable endpoint methods
- Excel Data Driven Testing
- Request payload management
- Response validation
- Framework scalability
- Logging and reporting integration

---

# 📚 Learning Outcomes

During this project I gained hands-on experience in:

- REST API Automation
- CRUD API Testing
- Serialization & Deserialization
- TestNG Framework
- Java Faker
- Apache POI
- Log4j2
- Extent Reports
- API Response Validation
- CI/CD Ready Framework Design

---

# 📸 Screenshots

## Framework Execution

```
/screenshots/framework.png
```

---

## Extent Report

```
/screenshots/report.png
```

---

## API Execution

```
/screenshots/api.png
```

---

## Architecture Diagram

```
/screenshots/architecture.png
```

---

# ▶ Running the Project

## Clone Repository

```bash
git clone https://github.com/devil99-ai/API-Automation.git
```

---

## Install Dependencies

```bash
mvn clean install
```

---

## Execute Tests

```bash
mvn test
```

---

## Execute Using TestNG

```bash
Run testng.xml
```

---

# 📈 Future Enhancements

- OAuth2 Authentication
- JWT Token Validation
- JSON Schema Validation
- Parallel Execution
- Docker Integration
- GitHub Actions
- Allure Reports
- Performance API Testing
- Contract Testing
- Retry Analyzer
- Environment Profiles
- API Mocking

---

# 🌐 API Under Test

Swagger PetStore

https://petstore.swagger.io/

---

# 👨‍💻 Author

## Souvik Sharma

**Senior QA Automation Engineer | SDET | AI Automation Engineer**

### Connect With Me

- GitHub: https://github.com/devil99-ai
- LinkedIn: https://linkedin.com/in/YOUR_LINKEDIN
- Portfolio: https://YOUR_PORTFOLIO_URL
- Email: svkshrm@gmail.com

---

# ⭐ Support

If you found this project useful,

⭐ Star this repository.

It motivates me to continue building enterprise-grade automation frameworks and sharing them with the community.

---

# 📄 Disclaimer

This project is developed solely for **educational and portfolio purposes** using the publicly available **Swagger PetStore API**. It is not affiliated with or endorsed by the Swagger project.