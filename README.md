# Excel-Driven Selenium Login Automation Framework

A Java 21 + Selenium + Cucumber + TestNG + Maven sample that reads test credentials from Excel and validates login behavior on SauceDemo.

## Included tools
- Selenium WebDriver 4.27.0; Selenium Manager handles ChromeDriver resolution
- Cucumber 7.20.1 + Gherkin
- TestNG 7.10.2
- Apache POI 5.3.0 for `.xlsx` reading
- Page Object Model, explicit waits, failure screenshots
- Cucumber HTML/JSON reports
- Jenkins pipeline

## Excel data
Workbook: `src/test/resources/testdata/LoginData.xlsx`, sheet `LoginData`.
Row 1 is the header. Data begins on row 2:
- Row 2: `standard_user` / `secret_sauce` / `Success`
- Row 3: `invalid_user` / `wrong_password` / `Failure`

These are demo test values for SauceDemo only. Never store personal or production passwords in Excel or commit them to Git.

## Run locally
Prerequisites: JDK 21, Maven, Google Chrome, VS Code Extension Pack for Java.
Check:
```cmd
java -version
mvn -version
```
Open this folder in VS Code, then run:
```cmd
mvn clean test
```
Headless:
```cmd
mvn clean test -Dheadless=true
```
First run needs internet access so Maven can download dependencies and Selenium Manager can resolve ChromeDriver.

## Output
- HTML: `target/cucumber-reports/cucumber.html`
- JSON: `target/cucumber-reports/cucumber.json`
- Failure screenshots: `target/screenshots/`

## Add a test case
Add a row in `LoginData.xlsx`, then add its Excel row number and expected result to `Login.feature` Examples.

## Jenkins
In Manage Jenkins > Tools, configure:
- JDK installation name exactly `JDK21`, with its actual JAVA_HOME.
- Maven installation name exactly `Maven` (automatic installation is fine).

The included Jenkinsfile uses Windows `bat`; the Jenkins agent must be Windows with Chrome installed. For Linux, replace `bat 'mvn clean test -Dheadless=true'` with `sh 'mvn clean test -Dheadless=true'`.

For a private GitHub repository, configure Jenkins credentials using a GitHub token with repository Contents: Read-only. Do not put tokens in the Jenkinsfile.
