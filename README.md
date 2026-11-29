# Nitropk Android starter

A native Android (Kotlin + Jetpack Compose) starter for a task-package marketplace.

## Included
- Nitropk home screen and task package cards for ₹100, ₹110, ₹500 and ₹1,000.
- UPI payment intent addressed to `sanjay-s4974@ptyes`.
- Unique short order reference for each order.
- Pending-verification status and a basic order-history screen.

## Important limitations
- This is a starter project, not a production-ready marketplace.
- It does not verify UPI payments. A return from a UPI app is not proof of payment.
- Orders are held in app memory only and disappear when the app process is recreated.
- No admin panel, backend, task fulfilment workflow, authentication, refunds, or payment webhook is included.
- Before accepting real payments, add a secure backend and verify transactions using bank/payment-provider records. Never trust a screenshot or client-side callback alone.
- Replace the generic task package descriptions with clear, truthful descriptions of the work delivered.

## Build APK
Requirements: Android Studio (recommended), JDK 17, Android SDK 35.

1. Open this folder in Android Studio.
2. Allow Gradle sync and install any requested SDK components.
3. Select Build > Build Bundle(s) / APK(s) > Build APK(s).
4. The debug APK is normally at `app/build/outputs/apk/debug/app-debug.apk`.

Application ID: `com.nitropk.app`
Minimum Android: 6.0 (API 23)
