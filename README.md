# Shishu-Sneh Android

<div align="center">
  <img src="https://img.shields.io/badge/Android-3DDC84?style=for-the-badge&logo=android&logoColor=white" />
  <img src="https://img.shields.io/badge/Kotlin-7F52FF?style=for-the-badge&logo=kotlin&logoColor=white" />
  <img src="https://img.shields.io/badge/Jetpack%20Compose-4285F4?style=for-the-badge&logo=jetpackcompose&logoColor=white" />
  <img src="https://img.shields.io/badge/Firebase-FFCA28?style=for-the-badge&logo=firebase&logoColor=black" />
</div>

<br/>

> **"A digital elder for your baby's first year."**

A native Android app for mothers to track their baby's growth, vaccinations, and developmental milestones — built with Jetpack Compose and Firebase.

---

## ✨ Features

- 📈 **Growth Tracker** — Log weight & height, visualized as a smooth area chart
- 💉 **Vaccination Schedule** — Full NIP schedule auto-generated from birth date
- 🏆 **Milestone Tracker** — Age-appropriate developmental milestones with completion tracking
- 🍼 **Feeding Tips** — Age-based feeding guidance that updates as baby grows
- 🔒 **Anonymous Auth** — No login needed; data is securely tied to your device

---

## 🛠️ Tech Stack

| Layer | Technology |
|---|---|
| UI | Jetpack Compose + Material 3 |
| State | ViewModel + StateFlow |
| Database | Firebase Firestore (real-time) |
| Auth | Firebase Anonymous Auth |
| Min SDK | Android 8.0 (API 26) |

---

## 🚀 Getting Started

### Prerequisites
- Android Studio Hedgehog or newer
- JDK 8+
- A Firebase project

### Firebase Setup (one-time)
1. Go to [Firebase Console](https://console.firebase.google.com) → your project
2. **Authentication** → Sign-in method → Enable **Anonymous**
3. **Project Settings** → Add Android app → package `com.shishusneh.app`
4. Download `google-services.json` → place it in `app/`

### Run
```bash
git clone https://github.com/Likhitha-HS/shishu-sneh-android.git
cd shishu-sneh-android
# Add your google-services.json to app/
./gradlew assembleDebug
```

---

## 📱 Screens

| Dashboard | Growth | Wellness |
|---|---|---|
| Growth chart, next vaccine, feeding tip, milestones | Add weight/height readings, view history | Toggle vaccinations & developmental milestones |

---

## 📁 Project Structure

```
app/src/main/java/com/shishusneh/app/
├── data/
│   ├── constants/     # Vaccination schedule & milestone definitions
│   ├── model/         # Kotlin data classes (BabyProfile, WeightEntry, etc.)
│   └── repository/    # FirestoreRepository with Kotlin Flows
├── ui/
│   ├── components/    # GlassCard, GrowthChart
│   ├── navigation/    # AppNavigation
│   ├── screens/       # Dashboard, Growth, Wellness, Onboarding
│   ├── theme/         # Color, Type, Theme
│   └── viewmodel/     # MainViewModel, GrowthViewModel, etc.
├── MainActivity.kt
└── ShishuSnehApplication.kt
```

---

## 📄 License

MIT License — feel free to fork and adapt for your own projects.
