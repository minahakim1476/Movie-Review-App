# 🎬 Movie Review App

A modern **Native Android** application built with **Kotlin** and **Jetpack Compose** that enables users to discover movies, explore detailed information, write reviews, and manage personalized watchlists. The application follows the **MVVM architecture** and integrates Firebase services alongside a movie REST API to provide a seamless user experience.

---

## 📱 Features

- 🔐 User Authentication with Firebase
- 🎥 Browse Trending and Popular Movies
- 🔍 Search Movies
- 📄 View Detailed Movie Information
- ⭐ Read and Write Movie Reviews
- ❤️ Add or Remove Movies from Watchlist
- 👤 User Profile Management
- 🎯 Personalized Movie Recommendations
- ⚙️ App Settings
- ✨ Modern Material 3 UI built with Jetpack Compose

---

## 🏗️ Architecture

The project follows the **MVVM (Model-View-ViewModel)** architecture to ensure a clean, scalable, and maintainable codebase.

```
Presentation (Compose UI)
        │
ViewModel
        │
Repository
        │
Remote API / Firebase
```

---

## 🛠️ Tech Stack

### Language
- Kotlin

### UI
- Jetpack Compose
- Material 3
- Navigation Compose

### Architecture
- MVVM

### Networking
- Retrofit
- OkHttp

### Backend
- Firebase Authentication
- Cloud Firestore

### Image Loading
- Coil

### Local Storage
- Jetpack DataStore

### JSON Parsing
- Kotlin Serialization
- Gson

### Version Control
- Git
- GitHub

---

## 📂 Project Structure

```
app
├── data
│   ├── remote
│   ├── repository
│   └── model
│
├── ui
│   ├── screens
│   ├── components
│   ├── navigation
│   └── theme
│
├── viewmodel
│
└── utils
```

---

## 🚀 Getting Started

### Prerequisites

- Android Studio Hedgehog or newer
- Android SDK
- Kotlin
- Firebase Project
- TMDB API Key (or the movie API used)

### Installation

1. Clone the repository

```bash
git clone https://github.com/minahakim1476/Movie-Review-App.git
```

2. Open the project in Android Studio.

3. Add your Firebase configuration:

```
google-services.json
```

4. Add your Movie API key.

5. Sync Gradle.

6. Run the application.

---

## 📸 Screenshots

> Add screenshots here

| Home | Details | Watchlist | Profile |
|------|----------|-----------|---------|
| Screenshot | Screenshot | Screenshot | Screenshot |

---

## 🔮 Future Improvements

- Offline support using Room Database
- Push Notifications
- Dark Mode improvements
- Favorite Genres
- Social Login (Google)
- Movie Trailers
- Pagination
- Unit & UI Testing

---

## 📚 What I Learned

During this project, I gained hands-on experience with:

- Building modern Android applications using Jetpack Compose
- Implementing MVVM architecture
- REST API integration using Retrofit
- Firebase Authentication & Firestore
- State management in Compose
- Navigation Compose
- Managing asynchronous operations
- Writing clean and maintainable Kotlin code

---

## 👨‍💻 Author

**Mina Hakim**

GitHub: https://github.com/minahakim1476

LinkedIn: *(Add your LinkedIn profile here)*

---

## 📄 License

This project is intended for educational and portfolio purposes.
