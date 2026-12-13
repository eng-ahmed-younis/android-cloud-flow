# CloudFlow AI 🚀🤖

CloudFlow AI is a modern, enterprise-grade, multi-session AI chat application built for Android using **Jetpack Compose**, **MVI (Model-View-Intent)** architecture, and the **Firebase AI Logic SDK**. It empowers users to chat with cutting-edge Gemini models, manage multiple chat sessions, select custom system instructions (personas), and leverage prompt engineering seamlessly.

---

## ✨ Key Features

- **Multi-Session Chat Management**: Create, view, switch between, and delete multiple independent chat sessions.
- **Gemini Model Selection**: Choose from top-tier generative models including `Gemini 3.8 Flash`, `Gemini 3.5 Flash`, and `Gemini 1.5 Pro`.
- **Dynamic Prompt Engineering & Personas**: Instantly switch or customize system instructions and rules using preset persona chips (*Friendly Assistant*, *Android Dev Expert*, *Code Reviewer*, *Concise Summarizer*) or custom instructions.
- **MVI Architecture**: Robust, unidirectional data flow separating Intents, Actions, States, and Reducers for predictable UI behavior and testability.
- **Modern Material 3 Design**: Clean, adaptive UI built with Jetpack Compose, Material You components, dynamic color schemes, and full edge-to-edge support.
- **Firebase AI Integration**: Powered by `com.google.firebase:firebase-ai` (`GenerativeBackend.googleAI()`) with Firebase App Check security.

---

## 🏗️ Architecture & Package Structure

CloudFlow AI follows a clean, modularized architecture adhering to separation of concerns and MVI principles:

```text
com.android.cloudflow/
├── data/
│   ├── datasource/        # GeminiService & Remote Data Sources
│   └── repository/        # ChatRepositoryImpl
├── domain/
│   ├── model/             # ChatMessage, ChatSession, GeminiModel, CurrentScreen
│   ├── repository/        # ChatRepository interface
│   └── usecase/           # SendMessageUseCase
└── presentation/
    ├── mvi/               # Base MVI classes (MviBaseViewModel, Reducer, etc.)
    ├── screens/
    │   ├── chatlist/      # Chat List feature (ViewModel, Screen, MVI)
    │   ├── chat/          # Chat Detail feature (ViewModel, Screen, MVI)
    │   └── main/          # MainActivity and navigation coordination
    └── theme/             # Material 3 Color, Theme, and Typography
```

---

## 🛠️ Tech Stack

- **UI**: Jetpack Compose, Material 3, Material Icons, Compose Previews
- **Architecture**: MVI (Model-View-Intent), StateFlow, Coroutines
- **AI Backend**: Firebase AI Logic SDK (`com.google.firebase:firebase-ai`)
- **Lifecycle & ViewModel**: AndroidX Lifecycle, ViewModel Compose integration
- **Build System**: Gradle with Kotlin DSL

---

## 🚀 Getting Started

### Prerequisites
- **Android Studio**: Ladybug / Koala or newer.
- **JDK**: 17 or higher.
- **Android SDK**: API level 24 (min) to 35 (target/compile).

### Setup & Installation
1. Clone the repository or open the project folder in Android Studio.
2. Configure your Firebase project:
   - Add your `google-services.json` file to the `app/` directory.
   - Enable Firebase App Check (Debug provider is configured in `CloudFlowApp.kt` for local development).
   - Ensure your Gemini API / Firebase AI Logic backend is enabled in your Firebase console.
3. Sync project with Gradle files (`File > Sync Project with Gradle Files`).
4. Run the app on an Android emulator or physical device.

---

## 📜 License

```text
Copyright 2025 CloudFlow AI. All rights reserved.
```
