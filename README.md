# Mobile Automation – Sauce Labs My Demo App (Android)

> **Status: in progress.** Testing is complete for the Login feature only so far.

Android test project for [Sauce Labs My Demo App](https://github.com/saucelabs/my-demo-app-android) using Katalon Studio and Appium.

## Progress
- **Designed:** 65 test cases (Login 18, Cart 18, Checkout 29), 37 marked for automation.
- **Executed (recorded in the workbook):** Login feature, 13 cases: 8 passed, 5 failed (under review). Cart and Checkout not yet run.
- **Automation scripts:** available for part of the Login, Cart, Checkout and E2E scenarios.

## Contents
- `QA_Portfolio_SauceLabs_MyDemoApp_Android.xlsx` (Indonesian): test cases, test data, traceability and a simulated QA review.
- `Test Cases/`, `Scripts/`: automated tests by module.
- `Object Repository/`, `Data Files/`: mobile objects and test data.
- `androidapp/`: application under test (version 2.3.0).

## Environment used
- Xiaomi Redmi Note 8 Pro, Android 10 (real device)
- Appium 3.8.0 with UiAutomator2 driver

## How to run
1. Install Katalon Studio, Appium and the UiAutomator2 driver.
2. Enable USB debugging on an Android device and connect it.
3. Open the project in Katalon Studio.
4. In the scripts, change the APK path in `Mobile.startApplication(...)` to the location on your computer.
5. Open a test case, then run it on your device.

## Author
Salma Pratiwi
