# 🛍️ Product Explorer

An Android application built with **Kotlin and Jetpack Compose** that allows users to explore products using a REST API, search product listings and manage favorites.

## 📱 Project Overview

Product Explorer was developed as an Android application project to demonstrate API integration, JSON parsing, local database management and modern Android development using MVVM architecture.

The application retrieves product information from the DummyJSON API and uses Room for local database functionality.

## ✨ Features

- Browse products retrieved from a REST API.
- Search for products.
- Display product information in a Jetpack Compose interface.
- Manage favorite products.
- Use Room database for local data storage.
- Handle loading and error states.
- Organize application logic using MVVM architecture.

## 🛠️ Technologies Used

| Technology | Purpose |
|---|---|
| Kotlin | Main programming language |
| Jetpack Compose | User interface |
| Retrofit | REST API communication |
| Gson | JSON parsing |
| Room Database | Local database |
| Kotlin Coroutines | Asynchronous operations |
| StateFlow | Reactive UI state management |
| ViewModel | UI-related data management |
| MVVM | Application architecture |
| Git & GitHub | Version control |

## 🌐 API Integration

**DummyJSON Products API**

API endpoint: https://dummyjson.com/products

The application uses Retrofit to retrieve product data and Gson to parse JSON responses.

## 🏗️ Architecture

The application follows the MVVM (Model-View-ViewModel) architecture with a Repository layer.

- **UI Layer:** Jetpack Compose screens.
- **ViewModel:** Manages application state using StateFlow.
- **Repository:** Handles product data operations.
- **Remote Data Source:** Retrieves product information through Retrofit.
- **Local Data Source:** Uses Room for database operations.

## 🚀 Getting Started

1. Clone this repository.
2. Open the project in Android Studio.
3. Allow Gradle to synchronize dependencies.
4. Run the application using an Android emulator or connected Android device.

## 🎓 Project Background

Developed as part of an Android Application Development course project.

The project provided hands-on experience with REST API integration, database management, Kotlin programming, Jetpack Compose and MVVM architecture.

## 📸 App Screenshots

| Product Listing | Product Search |
|---|---|
| ![Product Listing](Product%20explorer1.png) | ![Product Search](product%20explorer%202.png) |

| Product Details | My Favourites |
|---|---|
| ![Product Details](product%20explorer%203.png) | ![My Favourites](product%20explorer%204.png) |
## 👩‍💻 Developer

**Asma Arsalan**

GitHub: https://github.com/asmaarsalan
