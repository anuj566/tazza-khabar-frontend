# 📰 Taaza Khabar - Android Frontend

**Taaza Khabar** is a modern news aggregator application built with **Android (Kotlin)** and **Jetpack Compose**. It provides users with real-time news updates, categorized feeds, and a seamless reading experience.

This repository contains the **Frontend** code for the application. The backend is built with Python and handles data aggregation and API services.

## ✨ Features

* **Real-time News Feed:** Fetches the latest headlines from the server.
* **Category Filtering:** Browse news by specific topics (Politics, Technology, Sports, etc.) via the `CategoryScreen`.
* **Detailed View:** Read full articles with a clean, distraction-free UI in `NewsDetailScreen`.
* **Smart Navigation:** Smooth navigation using a custom `AppDrawer` and Dashboard.
* **Modern UI:** Built entirely using **Jetpack Compose** for a reactive and beautiful user interface.
* **MVVM Architecture:** Clean separation of concerns using ViewModels and Repositories.

## 🛠️ Tech Stack

* **Language:** Kotlin
* **UI Toolkit:** Jetpack Compose
* **Architecture:** MVVM (Model-View-ViewModel)
* **Asynchronous:** Kotlin Coroutines & Flow
* **Networking:** Retrofit / OkHttp (for API calls)
* **Build System:** Gradle (Kotlin DSL)

## 📂 Project Structure

com.myawesomegames.taazzakhabar
├── data/                  # Data layer (Models, Repositories)
│   ├── Article.kt         # Data model for news items
│   ├── ArticleHolder.kt   # Data holder
│   └── NewsRepository.kt  # Single source of truth for data
├── ui/                    # UI layer (Screens, Components)
│   ├── AppDrawer.kt       # Navigation drawer component
│   ├── CategoryScreen.kt  # Filter by category
│   ├── DashboardScreen.kt # Main landing screen
│   ├── NewsListScreen.kt  # List view for news articles
│   ├── NewsDetailScreen.kt# Full article view
│   └── theme/             # App theming (Colors, Type)
└── MainActivity.kt        # Entry point of the application

🚀 Getting Started
Prerequisites
Android Studio Ladybug (or newer)

JDK 17 or higher

Installation
Clone the repository:

Bash

git clone [https://github.com/anuj566/taaza-khabar-frontend](https://github.com/anuj566/taaza-khabar-frontend)
Open in Android Studio: Open Android Studio -> File -> Open -> Select the cloned folder.

Sync Gradle: Let Android Studio download the necessary dependencies.

⚠️ Backend Configuration (Important)
This project relies on a Python Backend to serve news data. The backend repository is currently private.

To run the app locally, you must point the app to a valid API endpoint.

Open the file where your Base URL is defined (usually Constants.kt or inside di/NetworkModule.kt).

Update the BASE_URL to point to your local server (e.g., http://10.0.2.2:5000/ for localhost emulator) or your deployed server URL.

🤝 Contributing
Contributions are always welcome!

Fork the project.

Create your feature branch (git checkout -b feature/AmazingFeature).

Commit your changes (git commit -m 'Add some AmazingFeature').

Push to the branch (git push origin feature/AmazingFeature).

Open a Pull Request.

👤 Author
Anuj

GitHub: anuj566

Built with ❤️ and Kotlin.
