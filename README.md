# API Test Automation Framework

[![API Testing Framework](https://github.com/malkimaduka/APIAutomationFramework/actions/workflows/maven.yml/badge.svg?branch=main)](https://github.com/malkimaduka/APIAutomationFramework/actions/workflows/maven.yml)
![Java](https://img.shields.io/badge/Java-11-orange)
![REST Assured](https://img.shields.io/badge/REST_Assured-5.5.7-green)
![TestNG](https://img.shields.io/badge/TestNG-7.10.2-blue)
![Maven](https://img.shields.io/badge/Build-Maven-C71A36)

A Java-based API test automation portfolio project for a demo banking application. The framework combines REST Assured, TestNG and Maven with reusable service classes, typed request and response models, centralised test data, custom logging and automated regression execution through GitHub Actions.

## Test execution snapshot

| Metric | Result |
| --- | --- |
| Workflow run | #15 — 14 December 2026 |
| Automated tests | 14 |
| Passed | 14 |
| Pass rate | 100% |
| Workflow duration | 36 seconds |

These results describe a successful historical run, not a guarantee of future executions. See [GitHub Actions](https://github.com/malkimaduka/APIAutomationFramework/actions) for current results.

![Successful GitHub Actions run showing 14 passed tests](docs/github-actions-success.png)

## Key features

- Reusable service layer for authentication, account management, transactions and user profiles.
- Centralised HTTP GET, POST and PUT request handling, query parameters and bearer-token authentication.
- POJO request and response models with Jackson-based JSON mapping.
- Positive and negative API scenarios with TestNG assertions.
- Centralised test data and dynamic data generation using Datafaker.
- Environment-based credential configuration and GitHub Secrets integration.
- Custom REST Assured logging filter that masks selected sensitive JSON fields and HTTP headers.
- TestNG lifecycle listeners, Log4j console/file logging and Maven Surefire reports.
- Automated execution, report publishing and log artifact uploads in GitHub Actions.

## Technology stack

| Technology | Version / purpose |
| --- | --- |
| Java | 11 |
| REST Assured | 5.5.7 — HTTP API testing |
| TestNG | 7.10.2 — test execution and assertions |
| Maven | Build and dependency management |
| Maven Surefire | 3.0.0-M5 — suite execution and reports |
| Jackson Databind | 2.20.1 — JSON mapping |
| Jackson Core (`tools.jackson.core`) | 3.3.0 — declared dependency |
| Log4j 2 | 2.25.3 — logging |
| Datafaker | 1.9.0 — dynamic test data |
| GitHub Actions | Continuous integration |

## Framework architecture

```mermaid
flowchart TD
    A[TestNG test suite] --> B[Test classes]
    B --> C[Service classes]
    B --> D[Test data and configuration]
    B --> E[Request and response POJOs]
    C --> F[BaseService]
    F --> G[REST Assured and LoggingFilter]
    G --> H[Demo banking REST API]
    A --> I[TestNG listeners and Surefire reports]
    G --> J[Log4j logs]
    I --> K[GitHub Actions test summary]
    J --> L[GitHub Actions log artifact]
```

## Project structure

```text
APIAutomationFramework/
├── .github/workflows/maven.yml
├── src/
│   ├── main/java/org/example/App.java
│   └── test/
│       ├── java/com/api/
│       │   ├── base/             # BaseService and domain services
│       │   ├── config/           # ConfigReader
│       │   ├── data/             # Test data and Datafaker utilities
│       │   ├── filters/          # LoggingFilter
│       │   ├── listeners/        # TestListeners
│       │   ├── models/
│       │   │   ├── request/      # Request POJOs
│       │   │   └── response/     # Response POJOs
│       │   └── test/
│       │       ├── accountManagement/
│       │       ├── authentication/
│       │       │   ├── accountCreation/
│       │       │   └── login/
│       │       ├── transactionController/
│       │       └── userManagement/
│       └── resources/log4j2.xml
├── .gitignore
├── pom.xml
├── suite.xml
├── docs/github-actions-success.png
└── README.md
```

## Test coverage

| Module | Automated scenarios | Count |
| --- | --- | ---: |
| Account management | Create savings account; retrieve all user accounts | 2 |
| Registration | Valid registration; duplicate username; invalid password format | 3 |
| Authentication | Valid login; invalid login; forgot password | 3 |
| Transactions | Deposit; withdrawal; transfer; transaction history | 4 |
| User management | Retrieve profile; update profile | 2 |
| **Total** | | **14** |

The suite validates the demo API's implemented behaviour. Some negative responses (including HTTP 500 for invalid registration password format) may represent API defects rather than desirable API design.

## Getting started

### Prerequisites

- JDK 11 and Maven installed and available on PATH.
- Git and network access to the demo API.
- An authorised demo account and appropriate test accounts with sufficient balances.

```bash
git clone https://github.com/malkimaduka/APIAutomationFramework.git
cd APIAutomationFramework
java -version
mvn -version
```

### Configure credentials

`ConfigReader` reads the following environment variables:

| Variable | Purpose |
| --- | --- |
| `API_USERNAME` | Demo account username |
| `API_PASSWORD` | Demo account password |
| `API_EMAIL` | Email configuration supported by ConfigReader and CI |

For Git Bash or Bash, enter values interactively in the same terminal used to run Maven:

```bash
read -r -p "API Username: " API_USERNAME
export API_USERNAME
read -r -s -p "API Password: " API_PASSWORD
export API_PASSWORD
echo
read -r -p "API Email: " API_EMAIL
export API_EMAIL
```

The current source also contains fixed profile and transaction test data. Review `ProfileData`, `TransactionData`, `AccountData` and `BaseService` before running against a different demo account. The forgot-password test currently uses a value from `ProfileData` rather than `ConfigReader.getEmail()`.

### Run the regression suite

```bash
mvn clean test -Dsuite=suite
```

The `suite` property resolves to `suite.xml` through Maven Surefire. The suite contains all 14 test classes.

### Reports and logs

| Output | Location |
| --- | --- |
| Surefire reports | `target/surefire-reports/` |
| JUnit-compatible TestNG reports | `target/surefire-reports/junitreports/TEST-*.xml` |
| Execution log | `log/test.log` |

## Continuous integration

The workflow in `.github/workflows/maven.yml` runs on pushes and pull requests targeting `main`, daily at 18:00 UTC, and on manual dispatch.

1. Check out the repository.
2. Configure Eclipse Temurin JDK 11 and Maven caching.
3. Inject repository secrets and execute the TestNG suite using Maven.
4. Upload `log/` as the `Logs` artifact, including after test failures.
5. Publish JUnit-compatible TestNG results with `dorny/test-reporter`.

Configure `API_USERNAME`, `API_PASSWORD` and `API_EMAIL` under **Settings → Secrets and variables → Actions** in your own repository. Secrets are not normally supplied to workflows from forked pull requests.

## Security and test data considerations

- Never commit real credentials, tokens or sensitive test data. The `.gitignore` excludes generated logs, Maven output, `.env` and `secrets.properties`.
- The logging filter masks selected password/token fields and authentication-related headers; it is not comprehensive personal-data redaction. Review logs and artifacts before sharing.
- The current demo base URL uses HTTP. Use HTTPS for sensitive credentials and production-grade integrations.
- Tests modify shared demo data, including account balances and profiles. Use authorised test accounts only and review test data before repeated runs.

## Future enhancements

- Externalise the base URL, account identifiers and remaining profile test data.
- Improve test isolation and automated setup/cleanup for state-changing scenarios.
- Expand token validation, schema validation and boundary-value coverage.
- Improve negative response assertions against documented API contracts.
- Strengthen log redaction and standardise dependency versions.

## Author

**Malki Maduka** — Software Quality Engineer / QA Automation Engineer

[GitHub profile](https://github.com/malkimaduka)

This is a personal learning and portfolio project for demonstrating API test automation and continuous integration practices against a demo banking API.
