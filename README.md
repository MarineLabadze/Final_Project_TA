# Automation Testing Project

## Project Overview
This Final Project for Test Automation exercise website.
It includes both **UI tests** and **API tests** implemented in **Java** using **Selenium**, **RestAssured**, **TestNG**, and **Allure** for reporting.

## Project Structure
- `src/main/java` - For structured API
- `src/test/java/UITests` – UI test classes
- `src/test/java/ApiTests` – API test classes
- `base` – TestBase classes for setup and teardown
- `utils` – DriverFactory, Listeners, and helpers 
- `testing.xml` - All test cases can be parallelly executed using TestNG

## Test Execution
1.  There must be manually registered user with this credentials
**email**: test123@gmail.com and **password**: password
2. Run tests using TestNG suite `testng.xml`
3. After execution, generate Allure report,Screenshots of failed test executions will be visible there
```bash
allure serve allure-results
```
## Project was made by
- Marina Labadze
- Tamari Tamarashvili
- Ana Gachechiladze
- Anano Meskhi
- Mari Khuroshvili

## UI Test Cases:
- Case 1,17 --- Marina Labadze
- Case 2,12 --- Tamari Tamarashvili
- Case 3,4 --- Ana Gachechiladze
- Case 8,18 --- Anano Meskhi
- Case 5,10 --- Mari Khuroshvili

## API Test Cases:
- Case 1,13 --- Marina Labadze
- Case 2,9 --- Tamari Tamarashvili
- Case 3,7 --- Ana Gachechiladze
- Case 4,8 --- Anano Meskhi
- Case 5,6 --- Mari Khuroshvili