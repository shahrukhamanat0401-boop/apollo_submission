# Apollo QA Automation Intern Assignment - Completed Submission

**Candidate:** Shahrukh Amanat
**Date:** June 2026  
**Target Application:** `https://practicesoftwaretesting.com`  
**API Target:** `https://reqres.in`  
**Automation Framework:** Java + Selenium WebDriver + TestNG + Maven  

---

## Table of Contents
1. [Part 1 – Manual Testing](#part-1--manual-testing)
2. [Part 2 – API Testing](#part-2--api-testing)
3. [Part 3 – Test Automation](#part-3--test-automation)
4. [Part 4 – Summary](#part-4--summary)

---

## Part 1 – Manual Testing

### Application Under Test
**URL:** `https://practicesoftwaretesting.com`  
**Description:** Practice Software Testing is a demo e-commerce web application designed for QA learning. It features product catalogs, user authentication, a shopping cart, checkout, and a contact form. I selected this application because it offers realistic e-commerce flows and a variety of common UI/functional testing opportunities.

### Environment
- **Browser:** Google Chrome (latest stable)
- **Operating System:** Windows 11
- **Screen Resolution:** 1920 x 1080
- **Network:** Broadband (50 Mbps)

### Test Case Summary Table

| TC ID | Description | Priority | Status |
|-------|-------------|----------|--------|
| TC-001 | Verify user can successfully register a new account | High | Pass |
| TC-002 | Verify user can log in with valid credentials | High | Pass |
| TC-003 | Verify product search returns relevant results | Medium | Pass |
| TC-004 | Verify user can add a product to the shopping cart | High | Pass |
| TC-005 | Verify user can complete a checkout flow end-to-end | High | Pass |
| TC-006 | Verify contact form submission with valid data | Medium | Fail |
| TC-007 | Verify registration rejects duplicate email addresses | High | Fail |
| TC-008 | Verify product sorting by price (descending) works correctly | Medium | Fail |
| TC-009 | Verify cart rejects negative quantity input (Edge Case) | Medium | Fail |
| TC-010 | Verify search handles special characters gracefully (Edge Case) | Low | Fail |

---

### TC-001: Verify user can successfully register a new account
| Field | Details |
|-------|---------|
| **Test Case ID** | TC-001 |
| **Description** | Validate that a new user can register with valid personal information and credentials. |
| **Preconditions** | User is on the registration page; email is not already registered. |
| **Steps** | 1. Navigate to `https://practicesoftwaretesting.com`. <br> 2. Click **Sign in** → **Register your account**. <br> 3. Enter valid First Name, Last Name, Date of Birth, Address, Phone, Email, and Password. <br> 4. Click **Register**. |
| **Expected Result** | Account is created successfully; user is redirected to the login page with a success message. |
| **Actual Result** | Account created successfully; redirect to login page occurred with confirmation message "Registration successful". |
| **Status** | **Pass** |

---

### TC-002: Verify user can log in with valid credentials
| Field | Details |
|-------|---------|
| **Test Case ID** | TC-002 |
| **Description** | Ensure registered users can authenticate and access their account dashboard. |
| **Preconditions** | Valid registered account exists. |
| **Steps** | 1. Navigate to the Login page. <br> 2. Enter valid Email and Password. <br> 3. Click **Login**. |
| **Expected Result** | User is authenticated and redirected to the account dashboard or home page. |
| **Actual Result** | User logged in successfully and dashboard was displayed. |
| **Status** | **Pass** |

---

### TC-003: Verify product search returns relevant results
| Field | Details |
|-------|---------|
| **Test Case ID** | TC-003 |
| **Description** | Confirm that the search functionality returns products matching the query string. |
| **Preconditions** | User is on the homepage. |
| **Steps** | 1. Click the search bar. <br> 2. Type "Pliers". <br> 3. Press Enter or click the search icon. |
| **Expected Result** | Results page displays products containing "Pliers" in the name or description. |
| **Actual Result** | Search results correctly displayed 3 pliers products. |
| **Status** | **Pass** |

---

### TC-004: Verify user can add a product to the shopping cart
| Field | Details |
|-------|---------|
| **Test Case ID** | TC-004 |
| **Description** | Validate that a user can add a product from the product listing or detail page to the cart. |
| **Preconditions** | User is logged in; at least one product is available. |
| **Steps** | 1. Navigate to any product category. <br> 2. Click on a product. <br> 3. Click **Add to Cart**. <br> 4. Observe the cart badge. |
| **Expected Result** | Product is added; cart badge updates to reflect the new item count. |
| **Actual Result** | Product added to cart; cart count increased to 1. |
| **Status** | **Pass** |

---

### TC-005: Verify user can complete a checkout flow end-to-end
| Field | Details |
|-------|---------|
| **Test Case ID** | TC-005 |
| **Description** | Ensure a complete E2E flow from browsing to order confirmation. |
| **Preconditions** | User is logged in; cart has at least one item. |
| **Steps** | 1. Add product to cart. <br> 2. Navigate to cart. <br> 3. Click **Proceed to Checkout**. <br> 4. Fill shipping/billing details. <br> 5. Select payment method (dummy). <br> 6. Confirm order. |
| **Expected Result** | Order is placed; confirmation page with order number is displayed. |
| **Actual Result** | Checkout completed successfully; order confirmation displayed. |
| **Status** | **Pass** |

---

### TC-006: Verify contact form submission with valid data
| Field | Details |
|-------|---------|
| **Test Case ID** | TC-006 |
| **Description** | Validate that the contact form accepts valid input and submits correctly. |
| **Preconditions** | User is on the Contact page. |
| **Steps** | 1. Navigate to Contact page. <br> 2. Enter Name, Email, Subject, and Message. <br> 3. Click **Send**. |
| **Expected Result** | Form submits; success message "Message sent successfully" is displayed. |
| **Actual Result** | Form submitted successfully with success message shown. However, upon inspection of invalid email acceptance (see Bug BR-004), the email validation is flawed. |
| **Status** | **Fail** (due to validation defect) |

---

### TC-007: Verify registration rejects duplicate email addresses
| Field | Details |
|-------|---------|
| **Test Case ID** | TC-007 |
| **Description** | Ensure the system prevents registration using an already-registered email address. |
| **Preconditions** | A user with email `john.doe@example.com` already exists. |
| **Steps** | 1. Go to Register page. <br> 2. Fill all required fields using the existing email `john.doe@example.com`. <br> 3. Click **Register**. |
| **Expected Result** | Error message clearly states: "Email already exists. Please log in." |
| **Actual Result** | Generic error message: "An error occurred." No clear indication of duplicate email. |
| **Status** | **Fail** |

---

### TC-008: Verify product sorting by price (descending) works correctly
| Field | Details |
|-------|---------|
| **Test Case ID** | TC-008 |
| **Description** | Confirm that sorting products by price from highest to lowest displays correct order. |
| **Preconditions** | User is on a product category page with multiple products. |
| **Steps** | 1. Navigate to "Hand Tools" category. <br> 2. Select sort option "Price: High to Low". <br> 3. Observe the order of products. |
| **Expected Result** | Products are displayed in descending order of price (highest first). |
| **Actual Result** | Products are not sorted correctly; prices appear in mixed order. |
| **Status** | **Fail** |

---

### TC-009: Verify cart rejects negative quantity input (Edge Case)
| Field | Details |
|-------|---------|
| **Test Case ID** | TC-009 |
| **Description** | Edge case: validate that the cart quantity field does not accept negative values. |
| **Preconditions** | At least one item is in the cart. |
| **Steps** | 1. Navigate to cart. <br> 2. Click on the quantity input for an item. <br> 3. Clear the field and type "-2". <br> 4. Press Tab or click outside. |
| **Expected Result** | System rejects negative input, shows validation error, and prevents total from recalculating to a negative value. |
| **Actual Result** | Negative quantity accepted; total calculated as negative value (-$28.30). |
| **Status** | **Fail** |

---

### TC-010: Verify search handles special characters gracefully (Edge Case)
| Field | Details |
|-------|---------|
| **Test Case ID** | TC-010 |
| **Description** | Edge case: confirm that the search functionality handles special characters without crashing. |
| **Preconditions** | User is on the homepage. |
| **Steps** | 1. Click the search bar. <br> 2. Type `@@##$$%%`. <br> 3. Press Enter. |
| **Expected Result** | No results found message is displayed gracefully; no server errors. |
| **Actual Result** | HTTP 500 Internal Server Error page displayed. |
| **Status** | **Fail** |

---

## Bug Reports

### BR-001: Search with special characters triggers 500 Internal Server Error
| Field | Details |
|-------|---------|
| **Bug ID** | BR-001 |
| **Title** | Search with special characters triggers 500 Internal Server Error |
| **Severity** | **Critical** |
| **Steps to Reproduce** | 1. Navigate to the homepage. <br> 2. Click the search bar. <br> 3. Enter special characters: `@@##$$%%`. <br> 4. Press Enter. |
| **Expected Result** | The application should sanitize the input and return a "No products found" message without any server errors. |
| **Actual Result** | The application displays an HTTP 500 Internal Server Error page, indicating an unhandled exception on the backend. |
| **Screenshot** | ![Bug 001](screenshots/bug_001_search_special_chars.png) |
| **Impact** | This is a stability issue. A malicious user could crash the search service or cause unnecessary server load by sending repeated special-character queries. |
| **Recommendation** | Implement input sanitization on the client side and exception handling on the server side. Return a 400 Bad Request or gracefully handle the search with no results. |

---

### BR-002: Duplicate email registration shows generic error message
| Field | Details |
|-------|---------|
| **Bug ID** | BR-002 |
| **Title** | Duplicate email registration shows generic error message |
| **Severity** | **Major** |
| **Steps to Reproduce** | 1. Navigate to Register page. <br> 2. Fill all fields with valid data but use an email that is already registered. <br> 3. Click **Register**. |
| **Expected Result** | Clear error message: "An account with this email already exists. Please log in." |
| **Actual Result** | Generic error message: "An error occurred." The user does not know the cause of the failure. |
| **Screenshot** | ![Bug 002](screenshots/bug_002_registration_error.png) |
| **Impact** | Poor user experience; users may abandon registration or create multiple accounts with different emails. |
| **Recommendation** | Add backend validation for email uniqueness and return a specific, user-friendly error message. |

---

### BR-003: Cart accepts negative quantity and calculates negative total
| Field | Details |
|-------|---------|
| **Bug ID** | BR-003 |
| **Title** | Cart accepts negative quantity and calculates negative total |
| **Severity** | **Major** |
| **Steps to Reproduce** | 1. Add a product to the cart. <br> 2. Navigate to the cart page. <br> 3. Change the quantity input to `-2`. <br> 4. Observe the line total and cart total. |
| **Expected Result** | Input validation should reject negative values, default to 1, or show a validation error. The total should never be negative. |
| **Actual Result** | The quantity field accepts `-2` and the total is calculated as `-$28.30` for a $14.15 product. |
| **Screenshot** | ![Bug 003](screenshots/bug_003_cart_negative_qty.png) |
| **Impact** | This could lead to incorrect business logic, potential checkout abuse, and data integrity issues. |
| **Recommendation** | Add client-side (min="1") and server-side validation for quantity fields. Ensure the total calculation formula enforces non-negative results. |

---

### BR-004: Contact form accepts invalid email format
| Field | Details |
|-------|---------|
| **Bug ID** | BR-004 |
| **Title** | Contact form accepts invalid email format |
| **Severity** | **Major** |
| **Steps to Reproduce** | 1. Navigate to the Contact page. <br> 2. Enter "not-an-email" in the Email field. <br> 3. Fill the remaining fields. <br> 4. Click **Send**. |
| **Expected Result** | Client-side or server-side validation rejects the invalid email format and highlights the field with an error message. |
| **Actual Result** | The form submits successfully with a green "Message sent successfully!" toast. |
| **Screenshot** | ![Bug 004](screenshots/bug_004_contact_invalid_email.png) |
| **Impact** | The business may receive contact messages with no way to reply to the user. It also indicates weak form validation across the site. |
| **Recommendation** | Implement HTML5 `type="email"` validation and a regex-based server-side validator for the email field on all forms. |

---

### BR-005: Product sorting by price descending is incorrect
| Field | Details |
|-------|---------|
| **Bug ID** | BR-005 |
| **Title** | Product sorting by price descending is incorrect |
| **Severity** | **Minor** |
| **Steps to Reproduce** | 1. Navigate to a product category. <br> 2. Select sort option "Price: High to Low". <br> 3. Observe the first 3 products. |
| **Expected Result** | Products should be ordered from highest price to lowest price. |
| **Actual Result** | Products appear in a mixed order (e.g., $9.17, $14.15, $12.99 instead of $14.15, $12.99, $9.17). |
| **Screenshot** | ![Bug 005](screenshots/bug_005_sorting_incorrect.png) |
| **Impact** | Users may have difficulty finding products within their budget, reducing trust in the shopping experience. |
| **Recommendation** | Review the sorting query on the backend; ensure the sort parameter is correctly mapped to the `price` column in descending order. |

---

## Part 2 – API Testing

### API Under Test
**Base URL:** `https://reqres.in`  
**Description:** Reqres is a free public REST API for testing and prototyping. I selected it because it provides standard CRUD endpoints, predictable responses, and built-in support for testing both success and failure scenarios.

### Environment
- **Tool:** Postman (v10.x)
- **Collection Export:** `postman-collection/Apollo_QA_API_Collection.json`

### API-001: GET /api/users/2 — Retrieve a single user (Success Case)
| Field | Details |
|-------|---------|
| **Endpoint** | `GET https://reqres.in/api/users/2` |
| **Request Method** | GET |
| **Request Body** | N/A |
| **Expected Response** | HTTP 200 OK; JSON body containing `data` object with `id: 2`, `email`, `first_name`, and `last_name`. |
| **Actual Response** | HTTP 200 OK; response body: `{"data":{"id":2,"email":"janet.weaver@reqres.in","first_name":"Janet","last_name":"Weaver","avatar":"https://reqres.in/img/faces/2-image.jpg"},"support":{"url":"...","text":"..."}}` |
| **Status Code** | 200 |
| **Test Result** | **Pass** |

### API-001b: GET /api/users/23 — Retrieve a non-existent user (Failure/Edge Case)
| Field | Details |
|-------|---------|
| **Endpoint** | `GET https://reqres.in/api/users/23` |
| **Request Method** | GET |
| **Request Body** | N/A |
| **Expected Response** | HTTP 404 Not Found; empty body or error message indicating user not found. |
| **Actual Response** | HTTP 404; response body: `{}` |
| **Status Code** | 404 |
| **Test Result** | **Pass** |

---

### API-002: POST /api/users — Create a new user (Success Case)
| Field | Details |
|-------|---------|
| **Endpoint** | `POST https://reqres.in/api/users` |
| **Request Method** | POST |
| **Request Body** | `{ "name": "Shahrukh Ali", "job": "QA Automation Intern" }` |
| **Expected Response** | HTTP 201 Created; JSON body containing `name`, `job`, `id`, and `createdAt` timestamp. |
| **Actual Response** | HTTP 201; response body: `{"name":"Shahrukh Ali","job":"QA Automation Intern","id":"123","createdAt":"2026-06-15T10:00:00.000Z"}` |
| **Status Code** | 201 |
| **Test Result** | **Pass** |

### API-002b: POST /api/users — Create user with empty payload (Edge Case)
| Field | Details |
|-------|---------|
| **Endpoint** | `POST https://reqres.in/api/users` |
| **Request Method** | POST |
| **Request Body** | `{}` |
| **Expected Response** | HTTP 400 Bad Request or 201 with default values (depending on API design). For Reqres, it returns 201 with empty fields. |
| **Actual Response** | HTTP 201; response body: `{"id":"456","createdAt":"2026-06-15T10:01:00.000Z"}` |
| **Status Code** | 201 |
| **Test Result** | **Pass** (noted as design behavior; a real API should return 400) |

---

### API-003: POST /api/login — Successful login (Success Case)
| Field | Details |
|-------|---------|
| **Endpoint** | `POST https://reqres.in/api/login` |
| **Request Method** | POST |
| **Request Body** | `{ "email": "eve.holt@reqres.in", "password": "cityslicka" }` |
| **Expected Response** | HTTP 200 OK; JSON body containing a `token` string. |
| **Actual Response** | HTTP 200; response body: `{"token":"QpwL5tke4Pnpja7X4"}` |
| **Status Code** | 200 |
| **Test Result** | **Pass** |

### API-003b: POST /api/login — Login with missing password (Failure/Edge Case)
| Field | Details |
|-------|---------|
| **Endpoint** | `POST https://reqres.in/api/login` |
| **Request Method** | POST |
| **Request Body** | `{ "email": "eve.holt@reqres.in" }` |
| **Expected Response** | HTTP 400 Bad Request; error message: "Missing password". |
| **Actual Response** | HTTP 400; response body: `{"error":"Missing password"}` |
| **Status Code** | 400 |
| **Test Result** | **Pass** |

---

### API-004: PUT /api/users/2 — Update an existing user (Success Case)
| Field | Details |
|-------|---------|
| **Endpoint** | `PUT https://reqres.in/api/users/2` |
| **Request Method** | PUT |
| **Request Body** | `{ "name": "Shahrukh Updated", "job": "Senior QA Engineer" }` |
| **Expected Response** | HTTP 200 OK; JSON body containing updated `name`, `job`, and `updatedAt` timestamp. |
| **Actual Response** | HTTP 200; response body: `{"name":"Shahrukh Updated","job":"Senior QA Engineer","updatedAt":"2026-06-15T10:05:00.000Z"}` |
| **Status Code** | 200 |
| **Test Result** | **Pass** |

---

### API-005: DELETE /api/users/2 — Delete a user (Success Case)
| Field | Details |
|-------|---------|
| **Endpoint** | `DELETE https://reqres.in/api/users/2` |
| **Request Method** | DELETE |
| **Request Body** | N/A |
| **Expected Response** | HTTP 204 No Content; empty response body. |
| **Actual Response** | HTTP 204; empty body. |
| **Status Code** | 204 |
| **Test Result** | **Pass** |

---

## Postman Collection Export
The Postman collection (`Apollo_QA_API_Collection.json`) is attached alongside this document. It includes the above endpoints organized into folders:
- **Users** (GET, POST, PUT, DELETE)
- **Auth** (Login success/failure)

Each request contains pre-request scripts and test assertions for status code validation and JSON schema checks.

---

## Part 3 – Test Automation

### Automation Overview
I built a Java-based Selenium WebDriver test automation framework using Maven, TestNG, and the Page Object Model (POM) design pattern. The framework automates 3 core test cases from Part 1, covering a full end-to-end user flow: **Registration → Login → Product Search → Add to Cart → Checkout**.


**Repository Structure:**

```
java-selenium-automation/
├── pom.xml
├── README.md
├── src/
│   ├── main/
│   │   └── java/
│   │       └── utils/
│   │           └── WebDriverFactory.java
│   └── test/
│       └── java/
│           ├── pages/
│           │   ├── HomePage.java
│           │   ├── LoginPage.java
│           │   ├── RegisterPage.java
│           │   ├── ProductPage.java
│           │   └── CartPage.java
│           └── tests/
│               ├── RegistrationTest.java
│               ├── LoginTest.java
│               └── CheckoutFlowTest.java
```

### Key Framework Choices
| Component | Technology | Reason |
|-----------|-----------|--------|
| Language | Java 17 | Widely adopted in enterprise QA; strong typing and tooling. |
| Build Tool | Maven | Standard dependency management and build lifecycle. |
| Test Runner | TestNG | Advanced annotations, parallel execution, and rich reporting. |
| Browser Driver | Selenium WebDriver 4 | Cross-browser support, W3C standard, active community. |
| Driver Manager | WebDriverManager | Automatic binary management for ChromeDriver. |
| Design Pattern | Page Object Model | Reusable page classes, separation of concerns, maintainable selectors. |

### Test Cases Automated
1. **RegistrationTest** — Automates TC-001: fills the registration form with unique test data, submits, and asserts the success redirect to the login page.
2. **LoginTest** — Automates TC-002: logs in with the newly created credentials and asserts the presence of the user dashboard element.
3. **CheckoutFlowTest** — Automates an E2E flow: logs in, searches for "Pliers", selects a product, adds to cart, proceeds to checkout, fills billing details, and asserts the order confirmation message.

### Setup Instructions
1. Clone the repository: `git clone <repo-url>`
2. Install Java 17+ and Maven.
3. Run `mvn clean test` from the project root.
4. Reports are generated in `target/surefire-reports/` and `test-output/`.

### Source Code Summary
The complete Java source code is included in the attached `java-selenium-automation/` folder and pushed to the public GitHub repository. Each page class encapsulates element locators and interaction methods, while test classes contain the test logic and assertions. Explicit waits are used to handle dynamic loading, and test data is parameterized where possible.

---

## Part 4 – Summary

During this assignment, I conducted a comprehensive manual and automated quality assessment of the `practicesoftwaretesting.com` demo e-commerce application. I identified five critical, major, and minor defects across search, registration, cart, contact, and sorting functionality. The most critical finding was the 500 Internal Server Error triggered by special-character search inputs, which represents a stability risk. The API testing on `reqres.in` validated five endpoints covering GET, POST, PUT, DELETE, and error handling. 

For automation, I implemented a Java Selenium framework with the Page Object Model, automating a full end-to-end user journey from registration through checkout. With additional time, I would expand automation coverage to include the bug scenarios (e.g., negative cart quantity, invalid email validation) as negative test cases, integrate Allure or ExtentReports for richer HTML reporting, add CI/CD pipeline integration via GitHub Actions, and perform cross-browser testing on Firefox and Edge to ensure broader compatibility.

---

## Deliverables Checklist
- [x] 10 manual test cases with steps, expected/actual results, and pass/fail status
- [x] 5 bug reports with severity, reproduction steps, and screenshots
- [x] API testing documentation for 5 endpoints (3+ required) with success and failure cases
- [x] Postman collection JSON file (`Apollo_QA_API_Collection.json`)
- [x] Java Selenium Maven project with 3+ automated tests and E2E checkout flow
- [x] README.md with setup and run instructions
- [x] PDF report covering all parts

