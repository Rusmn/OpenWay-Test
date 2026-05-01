# Periplus Shopping Cart Automation

This repository contains an automated UI test for the Periplus web store shopping cart flow. The test validates that a registered user can log in, search for a product, add the product to the cart, and verify that the cart contains the selected item.

## Technology Stack

- Java 17 or later
- Maven
- Selenium WebDriver
- TestNG
- WebDriverManager
- Google Chrome

## Test Coverage

The automated test covers the following scenario:

1. Open the Periplus website.
2. Log in with a registered test account.
3. Search for a product.
4. Open a product from the search result.
5. Add the product to the cart.
6. Open the cart page.
7. Verify that the added product is displayed in the cart.

## Project Structure

```text
.
├── pom.xml
├── README.md
└── src
    └── test
        ├── java
        │   └── id/periplus/automation
        │       ├── config
        │       ├── core
        │       ├── pages
        │       └── tests
        └── resources
            ├── test.properties.example
            └── testng.xml
```

## Configuration

The project does not store real credentials in the repository. Credentials can be provided through environment variables:

```bash
export PERIPLUS_EMAIL="your_test_email@example.com"
export PERIPLUS_PASSWORD="your_test_password"
```

Alternatively, create a local properties file from the provided example:

```bash
cp src/test/resources/test.properties.example src/test/resources/test.properties
```

Then update `src/test/resources/test.properties` with a valid test account. This file is excluded from version control.

Available configuration values:

| Key | Description | Default |
| --- | --- | --- |
| `baseUrl` | Target website URL | `https://www.periplus.com` |
| `searchKeyword` | Product keyword used in the test | `book` |
| `headless` | Run Chrome in headless mode | `false` |
| `email` | Periplus test account email | Required |
| `password` | Periplus test account password | Required |

## Running the Test

Verify that Java and Maven are installed:

```bash
java -version
mvn -version
```

Run the test suite:

```bash
mvn clean test
```

Run the test with a specific search keyword:

```bash
mvn test -DsearchKeyword="novel"
```

Expected successful output:

```text
Tests run: 1, Failures: 0, Errors: 0, Skipped: 0
BUILD SUCCESS
```

## Test Reports

Generated reports are available in:

```text
target/surefire-reports
```

Screenshots for failed tests are saved in:

```text
target/screenshots
```
