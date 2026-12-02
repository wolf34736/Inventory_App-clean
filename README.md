# Inventory & Sales Tracker (Android)

A native Android app (Java) for recording sales and inventory at weekly farmers markets. It was built for a small business, Handmade by Malee, to replace a slow Google Form workflow. One tap on **Send** logs a sale to a Google Sheet, so nobody has to retype or copy numbers by hand.

> This is a public, cleaned-up version of the app. The private Google Apps Script URL has been removed, so you will need to add your own (see [Setup](#setup)).

## Why I built it

The business was recording sales through a Google Form on a phone, which was slow when customers were lined up at a booth. This app puts the most common choices (product, size, payment method, and so on) in dropdowns, so a typical sale takes a few taps instead of a lot of typing.

## Features

- **Fast entry with dropdowns** for order source, product, type, size, fit, and payment method.
- **Free-text fields** for price, design, product color, character, and notes.
- **Batch entry:** enter a quantity and the app adds one row per unit, which is handy when a customer buys several of the same item.
- **Input validation:** a missing quantity defaults to 1, and a non-numeric or zero quantity is corrected to 1 with a message to the user.
- **Automatic timestamps:** each row is stamped with the date and time when it is sent.
- **Automated reporting:** every sale is appended to a Google Sheet, so the owner can see sales and inventory without any manual copying.
- **Feedback on send:** toast messages confirm each submission or show an error, and the form resets after a successful send so the next entry starts clean (this prevents duplicate entries).

## How it works

```
Android app (Java)
   |  HTTP POST (Volley, form-encoded fields)
   v
Google Apps Script web app
   |  appendRow(...)
   v
Google Sheet  ->  sales and inventory reporting
```

1. The user fills in the form in `MainActivity` and taps **Send**.
2. `send()` collects the answers, validates the quantity, and calls `appendRow()` once per unit.
3. `appendRow()` builds a POST request with [Volley](https://github.com/google/volley) and sends the fields (timestamp, date, order, price, product, design, type, size, color, fit, character, payment, notes) to a Google Apps Script web app.
4. The script appends the values as a new row in the Google Sheet.

## Tech stack

- Java 11, Android Studio, Gradle (Kotlin DSL)
- AndroidX AppCompat, Material Components, ConstraintLayout
- Volley 1.2.1 for networking
- Google Apps Script and Google Sheets on the back end

## Project structure

```
app/src/main/
  java/com/example/myapplication/MainActivity.java   # form logic, validation, network call
  res/layout/activity_main.xml                        # entry screen layout
  AndroidManifest.xml                                 # INTERNET permission, launcher activity
```

## Setup

### 1. Create the Google Sheet and Apps Script

1. Create a Google Sheet and add a header row. For example: `timestamp, date, order, price, product, design, type, size, productColor, fit, character, payment, notes`.
2. In the sheet, open **Extensions > Apps Script** and paste a script like this example (adjust the sheet name and column order to match your header row):

```javascript
function doPost(e) {
  const sheet = SpreadsheetApp.getActiveSpreadsheet().getActiveSheet();
  const p = e.parameter;
  sheet.appendRow([
    p.timestamp, p.date, p.order, p.price, p.product, p.design,
    p.type, p.size, p.productColor, p.fit, p.character, p.payment, p.notes
  ]);
  return ContentService.createTextOutput("OK");
}
```

3. Choose **Deploy > New deployment > Web app**, set access to the people who should be able to submit, and copy the web app URL.

### 2. Point the app at your script

In `MainActivity.java`, find the `appendRow` method and replace the placeholder URL with your web app URL:

```java
"https://script.google.com/",  // replace with your Apps Script web app URL
```

> Do not commit your real URL to a public repository. Anyone with the link can write to your sheet.

### 3. Build and run

1. Open the project in Android Studio and let Gradle sync.
2. Run on an emulator or a physical device.

**Note:** `minSdk` is currently set to 35 (Android 15) in `app/build.gradle.kts`. If you want to run it on older devices, lower this value and test.

## Customizing for your own business

The dropdown options (order sources, products, types, sizes, fit, and payment methods) are defined as string arrays at the top of `MainActivity.onCreate()`. Edit those arrays to match your own catalog.

## Known limitations and ideas for improvement

- Submissions require an internet connection. An offline queue that saves entries locally and syncs when the connection returns would be a natural next step.
- Rows in a batch are sent as separate requests. Sending them in one request would be faster and would allow a single confirmation.
- The default app name and package (`My Application`, `com.example.myapplication`) could be renamed.
- Adding unit tests for the quantity validation logic would make it safer to change.

## Author

Tommy Wright - [LinkedIn](https://www.linkedin.com/in/tommy-wright3rd/) - [GitHub](https://github.com/wolf34736)
