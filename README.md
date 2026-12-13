# Gold Zakat Calculator

An Android app that calculates zakat on gold. Enter the weight, choose whether the gold is kept or worn, and provide the current price per gram to see the amount due.

## Features

- Zakat calculation for both **kept** and **worn** gold, each with its own uruf (threshold)
- Shows total gold value, zakat payable value and total zakat in RM
- Error messages for empty inputs
- Share the project link from the app menu
- About screen with developer details

## How the calculation works

| Gold usage | Uruf |
|---|---|
| Keep | 85 g |
| Wear | 200 g |

```
Total gold value    = weight × price per gram
Zakat payable value = max(weight − uruf, 0) × price per gram
Total zakat         = zakat payable value × 2.5%
```

**Example:** 300 g of kept gold at RM500 per gram (an illustrative price)

- Total gold value: 300 × 500 = RM150,000.00
- Zakat payable value: (300 − 85) × 500 = RM107,500.00
- Total zakat: 107,500 × 2.5% = RM2,687.50

> Uruf values can differ between states and authorities. Please confirm with your local zakat centre before making a payment.

## Tech stack

- **Language:** Java
- **UI:** XML layouts, AppCompat, Material Components, CardView
- **Minimum SDK:** 24 (Android 7.0)
- **Target SDK:** 36
- **Build:** Gradle 9.3.1, Android Gradle Plugin 9.1.1

## Getting started

1. Clone this repository (green **Code** button above).
2. Open the folder in a recent version of Android Studio that supports Android Gradle Plugin 9.1.
3. Let Gradle sync.
4. Run the app on an emulator or a device with Android 7.0 or later.

## Project structure

```
app/src/main/
├── java/com/example/individualassignmentzakat/
│   ├── MainActivity.java     # Input, validation and calculation
│   └── AboutActivity.java    # Developer details and project link
├── res/layout/               # Screen layouts
├── res/menu/                 # Share and About menu
└── AndroidManifest.xml
```

## Author

**Muhammad Danial Hakim Bin Zulkifly**
GitHub: [@hakimdanialz-create](https://github.com/hakimdanialz-create)

Built as an individual assignment for ICT602.
