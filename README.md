# Swag Labs Selenium Automation Framework - CI/CD

Selenium WebDriver Automation Testing Framework for Swag Labs using Java, TestNG, Maven, Allure, and Jenkins.

## Merge Conflict Resolution

An intentional merge conflict was created as part of the Git and SourceTree project requirements.

### Conflict Details

- **Conflicting file:** `README.md`
- **Conflicting line:** Line 1 (Project title)
- **Branches:** `feature/pipeline` and `docs/readme-title`
- **Cause:** Both branches modified the same README heading.
- **Resolution tool:** SourceTree

### Resolution Process

1. Merged `docs/readme-title` into `main` through a pull request.
2. Merged `main` into `feature/pipeline` using SourceTree.
3. Identified the conflicting heading in `README.md`.
4. Combined both headings and removed the conflict markers.
5. Marked the file as resolved in SourceTree.
6. Created a merge commit to preserve the branch history.

### Final Resolved Heading

**Swag Labs Selenium Automation Framework - CI/CD**

### Result

The merge conflict was successfully resolved without affecting the automation framework source code or configuration files.


## Technologies Used

- Java 17+
- Selenium WebDriver 4.54.0
- TestNG 7.12.0
- Maven
- Allure TestNG 2.29.1
- Git, GitHub and SourceTree
- Jenkins
- Page Object Model (POM)

## Prerequisites

- Java JDK 17 or newer.
- JDK 21 is recommended for the Jenkins environment.
- Apache Maven.
- Google Chrome or Microsoft Edge.
- Internet connection.

Run the following commands from the project root directory
containing pom.xml.

## How to Run Tests

| Suite | Visible Browser | Headless Browser |
|---|---|---|
| Smoke | `mvn clean test "-DsuiteXmlFile=testng-smoke.xml"` | `mvn clean test "-DsuiteXmlFile=testng-smoke.xml" "-Dheadless=true"` |
| Full | `mvn clean test "-DsuiteXmlFile=testng.xml"` | `mvn clean test "-DsuiteXmlFile=testng.xml" "-Dheadless=true"` |
| Parallel | `mvn clean test "-DsuiteXmlFile=testng-parallel.xml"` | `mvn clean test "-DsuiteXmlFile=testng-parallel.xml" "-Dheadless=true"` |

Chrome is the default browser.
Add `"-Dbrowser=edge"` to execute tests using Microsoft Edge.

## Allure Reporting

- Run `mvn allure:serve` to open the interactive Allure report.
- Run `mvn allure:report` to generate a static report.
- Results are stored in `target/allure-results`.
- Failed tests include screenshots and assertion details.

Generated build files and reports are excluded from Git.

## Test Execution Results

Local verification results:

| Suite | Total | Passed | Failed | Errors | Skipped |
|---|---:|---:|---:|---:|---:|
| Smoke | 3 | 3 | 0 | 0 | 0 |
| Full | 17 | 16 | 1 | 0 | 0 |
| Parallel | 17 | 16 | 1 | 0 | 0 |

The expected failure is caused by the known product image
defect affecting problem_user.

## Performance Comparison

| Execution Type | Duration |
|---|---:|
| Full Suite | 56.26 seconds |
| Parallel Suite | 32.99 seconds |
| Time Saved | 23.27 seconds |
| Execution Time Reduction | 41.36% |

The parallel suite produced the same test results with a
shorter execution time during local verification.

## Jenkins Pipeline

The Jenkinsfile defines four stages:

1. Checkout
2. Build
3. Test
4. Report

### Pipeline Parameters

| Parameter | Options | Default |
|---|---|---|
| SUITE | testng.xml, testng-smoke.xml, testng-parallel.xml | testng.xml |
| BROWSER | chrome, edge | chrome |
| HEADLESS | true, false | true |

### Jenkins Tools

- JDK installation name: JDK21
- Maven installation name: Maven
- Allure Commandline installation name: Allure-2.29.0

The Jenkins job is configured using Pipeline script from SCM
with the main branch and Jenkinsfile as the script path.

JUnit reports determine the test-related build status.
Allure reports are published through a post-always block
when test results are available.

## Jenkins Execution Results and Evidence

All three TestNG suites were executed through the Jenkins pipeline.

| Build | Suite | Total | Passed | Failed | Errors | Skipped | Jenkins Status |
|---|---|---:|---:|---:|---:|---:|---|
| #1 | Full | 17 | 16 | 1 | 0 | 0 | UNSTABLE |
| #2 | Smoke | 3 | 3 | 0 | 0 | 0 | SUCCESS |
| #3 | Parallel | 17 | 16 | 1 | 0 | 0 | UNSTABLE |

The Full and Parallel suites detected the known product image defect
affecting problem_user. The Smoke suite passed all tests.

Allure reports were successfully generated and published for all
three builds, including the unstable builds.

### Jenkins Performance Comparison

| Execution Type | TestNG Duration |
|---|---:|
| Full Suite | 67.10 seconds |
| Parallel Suite | 28.78 seconds |
| Time Saved | 38.32 seconds |
| Execution Time Reduction | 57.11% |
| Speedup | 2.33x |

The Parallel suite achieved the same test results in less time.
These measurements represent TestNG execution duration from the
recorded Jenkins runs, not the total pipeline duration.

### Jenkins Build History

The Jenkins dashboard displays all three completed builds,
test result trends, Allure history, and published report artifacts.

![Jenkins Build History](docs/jenkins-build-history.png)

### Full Suite - Allure Report

- Total: 17 tests
- Passed: 16
- Failed: 1
- Pass rate displayed by Allure: 94.11%
- Jenkins status: UNSTABLE

![Full Suite Allure Report](docs/allure-full-suite-overview.png)

### Smoke Suite - Allure Report

- Total: 3 tests
- Passed: 3
- Failed: 0
- Pass rate: 100%
- Jenkins status: SUCCESS

![Smoke Suite Allure Report](docs/allure-smoke-suite-overview.png)

### Parallel Suite - Allure Report

- Total: 17 tests
- Passed: 16
- Failed: 1
- Pass rate displayed by Allure: 94.11%
- Jenkins status: UNSTABLE

![Parallel Suite Allure Report](docs/allure-parallel-suite-overview.png)

### Failed Test Details

The ProductsTest.productImages test detected that all six products
displayed the same image source when logged in as problem_user.

Allure recorded the failed assertion, test parameters, execution
steps, and screenshot attachment.

![Allure Failure Details](docs/allure-failure-details.png)

### Automatic Screenshot on Failure

The automation framework automatically captures a browser screenshot
when a test fails and attaches it to the Allure report.

The following screenshot provides visual evidence of the known
product image defect.

![Automatic Failure Screenshot](docs/allure-failure-evidence.png)

## Answers

### 1. Report the problem_user image defect

**Title:** All six product images are identical for problem_user.

**Steps to Reproduce:**

1. Open https://www.saucedemo.com/.
2. Log in as problem_user using the demo password.
3. Navigate to the Products page.
4. Inspect the six product images.

**Expected Result:** Each product should display its own
distinct and correct image.

**Actual Result:** All six products display the same image
source. The automation detects six uses of one image source
instead of one unique source per product.

### 2. SoftAssert vs Hard Assert

In a separate working-copy experiment, the expected Backpack
price in TestData was changed from $29.99 to $30.99.

SoftAssert continued checking all six products before reporting
the price mismatch through assertAll(), while Hard Assert stopped
immediately after the first incorrect price.

Both runs reported a failure, and the original expected price
and SoftAssert implementation were restored afterward.

### 3. Why is ThreadLocal WebDriver required?

ThreadLocal provides each execution thread with an independent
WebDriver instance, preventing simultaneous tests from sharing
browser sessions.

Without ThreadLocal, parallel tests could interfere with each
other's navigation, browser state, and teardown operations.

### 4. What happens if the login button ID changes?

Only LoginPage.java needs to be updated because the login
button locator is defined inside the Page Object class.

All test cases use the public login methods instead of
accessing the locator directly.

### 5. Why is the Jenkins build yellow instead of red?

A yellow build indicates an unstable execution caused by
test failures, such as the known problem_user image defect.

A red build indicates a pipeline failure, such as a compilation
error, failed Maven command, or reporting configuration error.

### 6. Why does Jenkins read Jenkinsfile from GitHub?

Storing Jenkinsfile in GitHub makes the pipeline version-controlled
and available to all team members.

Jenkins executes the pipeline associated with the repository
revision instead of relying on an individual's local files.