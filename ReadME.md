# ChatbotAI UI Automation Project

This project is designed to automate the ChatbotAI web application using **Playwright**, **Cucumber**, and **Java**. The project utilizes BDD (Behavior-Driven Development) for writing test scenarios and generates detailed reports with embedded screenshots and video recordings for failed scenarios.

****## Tool stack

- Java
- Playwright
- Cucumber
- Maven
- IntelliJ****

## Requirements

- Java 17 or higher must be installed. You can download Java from the following [link](https://www.oracle.com/java/technologies/downloads/#java17).
- Maven must be installed. Download Maven from [here](https://maven.apache.org/download.cgi) and follow the [installation instructions](https://maven.apache.org/install.html).

### `pages` Folder
- Implements the Page Object Model. Each web page in the application has a corresponding Java class where the locators and methods related to that page are defined.

### `runners` Folder
- Contains the `CucumberTestRunner.java` class, which is responsible for running the Cucumber tests with the specified configuration.

### `stepDefs` Folder
- Holds the step definition files where the step-by-step instructions for the tests are defined. Functions from the `pages` classes are called in the step definitions.
- The `Hooks.java` file handles actions to be performed before and after each test, such as setting up the browser, taking screenshots, and attaching videos for failed scenarios.

### `utils` Folder
- Contains utility classes and methods used throughout the project. Examples include reading configuration data and handling browser driver setup.

### `features` Folder
- Stores the feature files written in Gherkin syntax. These files describe the test scenarios in a human-readable format.

### `pom.xml`
- This file is used to manage project dependencies, plugins, and build configurations.

## Test Run

To run tests using Maven, use the following commands:

#### Execute tests via Cucumber options:

```bash
mvn test -Dcucumber.options="--tags @smoke"
````

#### Execute specific scenario via tag:
```bash
mvn test -Dcucumber.filter.tags="@regression"
```

### Reports
#### After each test execution, Cucumber generates an HTML report, which can be found under:

```
allure serve allure-results
```