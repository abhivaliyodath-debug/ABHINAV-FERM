# ABHINAV FERM

Android point-of-sale starter for a men's clothing store.

## Current starter scope
- Android application shell and dashboard
- Product, inventory, sales history and reports entry points
- Gradle Android build configuration
- GitHub Actions workflow to build a debug APK

## Build
The GitHub Actions workflow is defined at `.github/workflows/android-build.yml`.
A successful run publishes an artifact named `ABHINAV-FERM-debug-apk`.

## Important
This is an initial UI/build starter, not yet a production POS. Product persistence, billing calculations, barcode scanning, PDF invoices, authentication, backup and sync still need implementation and testing.
