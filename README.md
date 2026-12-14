# 🏦 BankSphere – End-to-End Banking Automation Framework

![Java](https://img.shields.io/badge/Java-25-orange)
![Selenium](https://img.shields.io/badge/Selenium-4.27.0-green)
![Cucumber](https://img.shields.io/badge/Cucumber-7.20.1-brightgreen)
![REST Assured](https://img.shields.io/badge/REST%20Assured-5.5.7-blue)
![Maven](https://img.shields.io/badge/Maven-Build-red)
![TestNG](https://img.shields.io/badge/TestNG-7.10.2-yellow)

## 📌 Project Overview

**BankSphere** is an end-to-end banking test automation framework developed using Java, Selenium WebDriver, Cucumber, REST Assured, and TestNG.

The framework is designed to automate banking application workflows through UI testing, REST API testing, UI and API integration testing, and JSON-based data-driven testing.

The project follows the Page Object Model (POM) design pattern and uses reusable components to improve maintainability, scalability, and test reusability.

## 🎯 Project Objectives

- Automate banking application UI workflows.
- Validate REST API functionality and responses.
- Perform UI and API integration testing.
- Execute data-driven API tests using external JSON files.
- Maintain reusable and modular automation components.
- Capture screenshots when UI scenarios fail.
- Generate execution logs and Cucumber reports.
- Maintain source code using Git and GitHub.

## 🛠️ Technology Stack

| Technology | Version | Purpose |
|---|---|---|
| Java | 25 | Programming language |
| Selenium WebDriver | 4.27.0 | Browser automation |
| Cucumber | 7.20.1 | BDD framework |
| TestNG | 7.10.2 | Test execution |
| REST Assured | 5.5.7 | API automation |
| Maven | - | Build and dependency management |
| Jackson Databind | 2.18.3 | JSON processing |
| Log4j2 | 2.24.3 | Logging |
| Java Faker | 1.0.2 | Test data generation |
| Git | - | Version control |
| GitHub | - | Source code hosting |

## 🏦 Application Under Test

**Primary Application:** ParaBank Demo Banking Application

Application URL:  
https://parabank.parasoft.com/parabank/index.htm

**Mock API Application:** JSONPlaceholder

API URL:  
https://jsonplaceholder.typicode.com/

JSONPlaceholder is used for demonstrating generic REST API operations such as POST, PUT, and DELETE.

## 🧪 Testing Scope

### 1. UI Automation Testing

Automated UI scenarios include:

- Banking application login with valid credentials.
- Login validation with invalid credentials.
- Customer registration.
- Mandatory field validation.
- Password mismatch validation.
- New checking account creation.
- Account overview validation.

**Tools:** Selenium WebDriver, Java, Cucumber.

### 2. API Automation Testing

Implemented API operations include:

| API | Method | Purpose |
|---|---|---|
| ParaBank Login | GET | Retrieve customer information |
| Customer Accounts | GET | Retrieve customer accounts |
| Account Details | GET | Retrieve account information |
| Create Post | POST | Create a mock resource |
| Update Post | PUT | Update a mock resource |
| Delete Post | DELETE | Delete a mock resource |
| Bill Payment | POST | Demonstration scenario, tagged manual |

API endpoint configurations are maintained externally in `api-endpoints.properties`.

### 3. UI and API Integration Testing

The framework supports validation between UI and API responses.

Implemented integration scenarios:

- Retrieve customer and account details through the ParaBank API and compare them with UI information.
- Retrieve account details through the UI and validate corresponding API information.

ScenarioContext is used to share scenario-level data between steps.

### 4. Data-Driven API Testing

The framework supports JSON-based data-driven API execution.

- Test data is maintained in external JSON files.
- Jackson is used for JSON data processing.
- Reusable API steps execute multiple test data records.
- Response validations are performed for the executed test cases.

## 🏗️ Framework Architecture

```text
BankSphereAutomation
│
├── src
│   ├── main
│   │   └── java
│   │
│   └── test
│       ├── java
│       │   └── com.banksphere
│       │       ├── api
│       │       │   ├── config
│       │       │   ├── context
│       │       │   └── utils
│       │       │
│       │       ├── config
│       │       ├── driver
│       │       ├── hooks
│       │       ├── pages
│       │       ├── runners
│       │       └── stepdefinitions
│       │
│       └── resources
│           ├── features
│           │   ├── api
│           │   ├── datadriven
│           │   └── integrations
│           │
│           ├── testdata
│           │   ├── Mock
│           │   └── Para
│           │
│           ├── api-endpoints.properties
│           ├── config.properties
│           └── log4j2.xml
│
├── target
├── pom.xml
├── README.md
└── .gitignore
```

## ⚙️ Framework Components

| Component | Responsibility |
|---|---|
| ConfigReader | Reads application and browser configurations |
| DriverFactory | Initializes and manages WebDriver |
| Page Classes | Maintain UI locators and reusable page actions |
| Step Definitions | Implement Cucumber steps |
| ApiConfigReader | Reads API endpoint configurations |
| ApiUtils | Provides reusable API execution utilities |
| ScenarioContext | Stores scenario-level shared data |
| JsonDataReader | Reads external JSON test data |
| Hooks | Manages scenario setup, teardown, and failure screenshots |
| Runners | Configure and execute Cucumber test suites |
| Log4j2 | Maintains execution logs |

## 📂 Feature Files

| Feature File | Purpose |
|---|---|
| Login.feature | Login scenarios |
| Registration.feature | Customer registration |
| AccountCreation.feature | New account creation |
| BankSphereAPI.feature | Generic API testing |
| BankSphereIntegration.feature | UI and API integration |
| DataDrivenAPI.feature | JSON-based data-driven API testing |
| BankSphereSmoke.feature | Smoke testing |
| BrowserSmoke.feature | Browser smoke testing |

## 🔧 Framework Configuration

### Application Configuration

File: `src/test/resources/config.properties`

Contains:

- Browser selection.
- Application base URL.
- API base URL.
- Implicit wait configuration.
- Explicit wait configuration.
- Headless browser configuration.
- Test credentials.

### API Endpoint Configuration

File: `src/test/resources/api-endpoints.properties`

Contains:

- API endpoint identifiers.
- API base URLs.
- Endpoint routes.
- ParaBank API configurations.
- JSONPlaceholder mock API configurations.

This approach avoids hardcoding endpoint URLs in reusable API step definitions.

## 📸 Hooks and Screenshots

Cucumber Hooks are used for scenario lifecycle management.

Implemented functionality:

- Browser initialization before UI scenarios.
- Browser teardown after UI scenarios.
- API scenario initialization.
- ScenarioContext cleanup.
- Failure screenshot capture.
- Screenshot attachment to Cucumber scenarios.
- Execution logging.

Screenshots are saved under:

```text
target/screenshots/
```

## 📝 Logging

Log4j2 is integrated for execution logging.

The framework logs:

- Scenario execution start and completion.
- Browser initialization and closure.
- API request execution details.
- API response status and timing.
- Scenario pass/fail information.
- Failure details.

## 📊 Reporting

Cucumber reporting is configured in the test runners.

Available report formats in the configured runners:

- HTML reports.
- JSON reports.

Reports are generated under the Maven `target` directory.

## 🚀 Prerequisites

Before executing the framework, install:

1. Java JDK 25.
2. Apache Maven.
3. IntelliJ IDEA or another Java IDE.
4. Google Chrome.
5. Git.

## ▶️ How to Execute

### Step 1: Clone the Repository

```bash
git clone https://github.com/Suryagadda/BankSphereAutomation.git
```

### Step 2: Navigate to the Project

```bash
cd BankSphereAutomation
```

### Step 3: Configure Test Properties

Update:

```text
src/test/resources/config.properties
```

Provide valid demo application credentials and the required configuration values.

Do not commit real passwords or sensitive credentials.

### Step 4: Execute the Main Test Suite

```bash
mvn clean test
```

The Maven Surefire configuration is set to discover `TestRunner.java` for the standard Maven test command.

Other specialized runners can be executed individually from the IDE.

## 🔖 Test Execution Tags

The framework uses Cucumber tags to organize scenarios.

Examples:

```gherkin
@ui
@api
@integration
@datadriven
@smoke
@positive
@negative
@manual
```

Tags support selective test execution based on testing requirements.

## 🔄 Version Control

Git and GitHub are used for source code management.

Repository:

https://github.com/Suryagadda/BankSphereAutomation

## 🌱 Future Enhancements

- Jenkins CI/CD integration.
- Parallel test execution.
- Selenium Grid integration.
- Advanced reporting using Allure.
- Database validation.
- API schema validation.
- Environment-specific execution.
- Secure test data management.

## 👨‍💻 Author

**BankSphere Automation Framework**

Developed as a hands-on automation framework project to demonstrate UI automation, API automation, integration testing, and framework design using Java-based automation technologies.

---

⭐ If you find this project useful, feel free to explore the repository and its implementation.