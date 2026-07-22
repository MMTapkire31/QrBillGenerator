# QrBillGenerator

A QR-based retail billing Android app that builds a live shopping cart and generates a final bill automatically as products are scanned.

## Overview

Designed for a mall or department-store setting: instead of manually keying in items at checkout, a cashier (or customer, in a self-checkout flow) scans each product's QR code. The item is instantly added to a live cart, the running total updates in real time, and a complete bill is generated once scanning is done.

## Features

- **Scan-to-Cart** — Scanning a product's QR code adds it directly to the active cart.
- **Real-Time Total Calculation** — The bill total updates dynamically as each item is scanned.
- **Automatic Bill Generation** — A final, itemized bill is produced once checkout is complete.
- **Local Product Database** — Product details (name, price, SKU) are stored and looked up locally via SQLite.

## Tech Stack

| Layer | Technology |
|---|---|
| Platform | Android (Java) |
| Local Storage | SQLite |
| IDE | Android Studio |

## Architecture

- **QR Scanner Module** — Captures and decodes product QR codes using the device camera.
- **Product Lookup** — Decoded QR data is matched against a local SQLite product table to fetch price and item details.
- **Cart Engine** — Maintains an in-memory/session cart, appending scanned items and recalculating the total after each scan.
- **Bill Generator** — Compiles the final cart into an itemized receipt (item, quantity, price, total).

This scan → record → summary flow is the same core pattern used in other QR-driven session/tracking systems (e.g., entry/exit logging).

## Getting Started

### Prerequisites
- Android Studio (latest stable)
- JDK 8+
- Physical device or emulator with camera support (for QR scanning)

### Setup
1. Clone the repository:
   ```bash
   git clone https://github.com/MMTapkire31/QrBillGenerator.git
   ```
2. Open the project in Android Studio.
3. Sync Gradle dependencies.
4. Run on a device/emulator with camera access to test QR scanning.

## Project Structure

```
QrBillGenerator/
├── app/
│   ├── src/main/java/...      # Scanner activity, Cart logic, Bill generation
│   ├── src/main/res/          # Layouts for cart, scan screen, bill view
│   └── AndroidManifest.xml
├── build.gradle
└── settings.gradle
```

## Future Improvements

- Cloud sync for multi-terminal billing (Firebase/REST backend)
- Digital receipt export (PDF/print)
- Barcode support alongside QR codes
- Inventory deduction on each sale

## Author

**Mayuri Tapkire**
[GitHub](https://github.com/MMTapkire31) · [LinkedIn](https://linkedin.com/in/mayuri-tapkire)

## License

This project is available for educational and portfolio purposes. Contact the author for reuse or collaboration.
