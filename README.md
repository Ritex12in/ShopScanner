# 📦 ShopScanner App

A mobile business operations app built with **Kotlin + Jetpack Compose** . It simulates a B2B order management system and a barcode QC scanner.

---

## ✨ Features

### 🛒 Order Management
- Browse a product catalogue fetched from an API (simulated with coroutine delay)
- Select **Customer Type** — Dealer (15% off) or Retail (full price)
- Enter quantity with **MOQ (Minimum Order Quantity) validation** — inline error per product
- Prices auto-recalculate when customer type is switched, even for items already in cart
- Cart summary with line totals and grand total
- Place order — generates a unique Order ID

### 📷 Barcode Scanner
- Real-time scanning via **CameraX + ML Kit**
- Manual barcode entry fallback (for devices without camera or during testing)
- Validation rule: last digit **even → ✅ Valid**, odd → **❌ Invalid**
- Shows matched product name from the catalogue if barcode is recognised

### 🔌 API Integration
- `MockApiService` simulates a network call with an 800ms delay
- Structured identically to a Retrofit service — swap one file to go live
- Product-to-barcode mapping handled server-side (in the service layer)

---


## 🛠️ Tech Stack

| Layer        | Library                            |
|--------------|------------------------------------|
| Language     | Kotlin                             |
| UI           | Jetpack Compose + Material 3       |
| Navigation   | Navigation Compose                 |
| State        | ViewModel + StateFlow              |
| Camera       | CameraX (camera2, lifecycle, view) |
| Barcode      | ML Kit Barcode Scanning            |
| Permissions  | Accompanist Permissions            |
| Async        | Kotlin Coroutines                  |
| HTTP (ready) | Retrofit 2 + OkHttp                |
| Min SDK      | 24 (Android 7.0)                   |

---

## 🚀 Getting Started

### Setup

1. Clone the repo
   ```bash
   git clone https://github.com/your-username/oytra-internal-app.git
   cd shopscanner
   ```

2. Open in Android Studio → let Gradle sync

3. Run on a device or emulator
   ```
   Run → Run 'app'
   ```

> **Camera note:** Use a physical device for real barcode scanning. The emulator supports the manual entry fallback.

---

## 📱 App Flow

```
Home
 ├── Order Management
 │    └── Product List (fetched from API)
 │         └── Order Screen
 │              ├── Select Customer Type (Dealer / Retail)
 │              ├── Add products with quantity + MOQ validation
 │              ├── Cart summary with grand total
 │              └── Place Order → confirmation dialog
 └── Barcode Scanner
      ├── Live camera scan (CameraX + ML Kit)
      ├── Manual entry fallback
      └── Result card (Valid / Invalid + product name)
```

---

## 🧠 Key Design Decisions

**`CustomerType` as an enum with `discountFactor`**
Adding a new customer tier later (e.g. Wholesale at 25% off) is a single line change.

**MOQ validation returns `String?`**
`null` = OK, non-null = error message. Keeps all validation logic in the ViewModel, zero business logic in the UI.

**`MockApiService` mirrors a real Retrofit interface**
When a real backend is ready, only `MockApiService` changes — no ViewModels or screens need to be touched.

**`StateFlow` over `LiveData`**
Fully Kotlin-native, no lifecycle imports needed in the data layer, and works cleanly with `collectAsState()` in Compose.

---

## 🔮 Future Improvements

- [ ] Replace `MockApiService` with Retrofit + Firebase / JSON Server
- [ ] Hilt for dependency injection across ViewModels
- [ ] Room database for order history (survives process death)
- [ ] Paging 3 for large product catalogues
- [ ] Unit tests for MOQ logic (`OrderViewModel`) and barcode validation (`ProductRepository`)
- [ ] Offline mode — cache API response in Room, show stale-data banner

---

## 📄 Permissions Required

```xml
<uses-permission android:name="android.permission.CAMERA" />
<uses-permission android:name="android.permission.INTERNET" />
<uses-feature android:name="android.hardware.camera" android:required="false" />
```

Camera permission is requested at runtime on the scanner screen. The app degrades gracefully — if permission is denied, the manual entry fallback is still fully functional.

---