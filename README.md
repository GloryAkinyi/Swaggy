# Jetpack Compose MVVM App with Room (SQLite)

This project demonstrates how to build an Android app using **Jetpack Compose** and **MVVM architecture**, with **Room (SQLite)** as the local backend database for **user authentication** and **product CRUD**.  
Both product details and product images are stored directly in the Room database — making the app completely offline-capable.

---

## 🚀 Features

- **Authentication with Room (SQLite)**
  - Register new users (saved in Room/SQLite)
  - Login and session management (credentials checked against Room)

- **Product Management with Room (SQLite)**
  - Create new products
  - Read: Fetch all products from the local Room database
  - Update product details and image
  - Delete products

- **Image Handling**
  - Pick an image from device gallery
  - Store the image directly in Room:
    - As a `ByteArray` (recommended for small-medium images), or
    - As a file path reference if you want to store large images more efficiently

- **Architecture**
  - **MVVM** (Model–View–ViewModel)
  - **Room (SQLite)** as the full backend
  - **Jetpack Compose** for UI
  - Repository pattern for database operations

---
