# Selenium Mini Project

A small Java + Selenium WebDriver automation project that demonstrates the
**Page Object Model (POM)** pattern with **JUnit 5** and **Maven**.

The tests automate several pages of
[the-internet.herokuapp.com](https://the-internet.herokuapp.com) — a public
demo site built specifically for practicing automation, so no account or
setup is needed on the site side.

**20 tests total** across 7 feature areas, each with its own Page Object.

## Project structure

```
selenium-mini-project/
├── pom.xml
├── .github/workflows/ci.yml     # GitHub Actions CI (runs tests on push/PR)
├── src/
│   ├── main/java/pages/
│   │   ├── LoginPage.java             # /login
│   │   ├── SecureAreaPage.java        # /secure (post-login page)
│   │   ├── CheckboxesPage.java        # /checkboxes
│   │   ├── DropdownPage.java          # /dropdown
│   │   ├── AddRemoveElementsPage.java # /add_remove_elements
│   │   ├── JavaScriptAlertsPage.java  # /javascript_alerts
│   │   ├── HoversPage.java            # /hovers
│   │   └── DynamicLoadingPage.java    # /dynamic_loading/1 and /2
│   └── test/java/
│       ├── base/
│       │   └── BaseTest.java          # Shared driver setup/teardown
│       └── tests/
│           ├── LoginTest.java              # 5 tests
│           ├── CheckboxesTest.java         # 2 tests
│           ├── DropdownTest.java           # 3 tests
│           ├── AddRemoveElementsTest.java  # 3 tests
│           ├── JavaScriptAlertsTest.java   # 3 tests
│           ├── HoversTest.java             # 2 tests
│           └── DynamicLoadingTest.java     # 2 tests
└── README.md
```

## Prerequisites

- Java 11+
- Maven 3.6+
- Google Chrome installed locally (WebDriverManager downloads the matching
  ChromeDriver binary automatically — no manual driver setup needed)

## Running the tests

```bash
mvn test
```

By default the browser runs **visibly** so you can watch it work. In CI
(GitHub Actions) it automatically switches to headless mode via the `CI`
environment variable — see `BaseTest.java`.

To force headless mode locally:

```bash
CI=true mvn test
```

## What's covered (20 tests)

**Login (5)**
- ✅ Successful login with valid credentials
- ✅ Error message on invalid username
- ✅ Error message on invalid password
- ✅ Error message on empty credentials
- ✅ Logout returns the user to a logged-out state

**Checkboxes (2)**
- ✅ Correct default checked/unchecked state
- ✅ Clicking a checkbox toggles its state

**Dropdown (3)**
- ✅ Default placeholder option is selected
- ✅ Selecting an option by visible text
- ✅ Selecting an option by value

**Add/Remove Elements (3)**
- ✅ Adding one element creates one delete button
- ✅ Adding multiple elements creates a matching count
- ✅ Deleting an element reduces the count

**JavaScript Alerts (3)**
- ✅ Accepting a native alert
- ✅ Dismissing a native confirm dialog
- ✅ Accepting a native prompt with entered text

**Hovers (2)**
- ✅ Page has the expected number of hoverable figures
- ✅ Hovering reveals a caption with a profile link

**Dynamic Loading (2)**
- ✅ Element hidden in the DOM becomes visible after loading (Example 1)
- ✅ Element rendered into the DOM only after loading (Example 2)

## Pushing this to GitHub

From inside the `selenium-mini-project` folder:

```bash
git init
git add .
git commit -m "Initial commit: Selenium mini project with POM"
git branch -M main
git remote add origin https://github.com/<your-username>/<your-repo-name>.git
git push -u origin main
```

Once pushed, the included GitHub Actions workflow (`.github/workflows/ci.yml`)
will automatically run the test suite on every push and pull request, and
you'll see a status badge/checkmark on your commits.

## Extending this project

Some natural next steps if you want to grow it:
- Add more page objects (e.g. a `SecureAreaPage` for the post-login page)
- Parameterize tests with `@ParameterizedTest` and a CSV of credentials
- Add screenshot-on-failure using a JUnit `TestWatcher`
- Swap ChromeDriver for cross-browser runs (Firefox, Edge) via WebDriverManager
- Integrate with Allure or ExtentReports for richer HTML test reports
