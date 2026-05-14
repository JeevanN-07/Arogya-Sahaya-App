# 🩺 Arogya-Sahaya — Health Helper


---

## 📖 Overview

**Arogya-Sahaya** (Sanskrit: *Health Helper*) is a comprehensive Android health companion app that empowers users to manage their personal health data, track medications, log vitals, and access emergency services — all from one place.

It acts as a **Digital Health Pass**: a single source of truth for your health information, designed to be shared with doctors, carried everywhere, and relied upon in emergencies.

---

## ✨ Features

### 🔐 Authentication & Onboarding
- **Google Sign-In** — One-tap login via Android Credential Manager
- **Email / Password** — Traditional sign-up and login
- **Profile Setup Wizard** — Guided flow to capture Name, Age, Gender, Blood Group, Phone, and Allergies

### 🪪 Digital Health Pass
- Dynamic ID card UI with avatar, core health details, blood group, and allergies
- **Export as PDF** or share access with doctors and family members
- **Real-time sync** powered by Firestore snapshot listeners

### 💊 Medication Management (Pill Reminder)
- Add medicines with Dosage, Frequency (`Daily` / `Weekly` / `As Needed`), Reminder Time, and Notes
- Visual **Daily Schedule Timeline** of upcoming doses
- **Mark as Taken** — logs exact consumption timestamp
- **Snooze** — pushes reminder forward by 10 minutes

### 📊 Vitals Logging
| Vital | Unit |
|-------|------|
| Blood Pressure | mmHg |
| Heart Rate | bpm |
| Blood Sugar | mg/dL |
| Weight | kg |

### 🆘 Emergency SOS
- One-tap **TRIGGER SOS** button on the health pass screen
- Sends real-time location alerts to designated emergency contacts or local medical services

### 🏕️ Health Camps
- Dedicated screen listing upcoming local health camps, vaccination drives, and community medical events

---

## 🏗️ Architecture

This project follows **MVVM (Model-View-ViewModel)** architecture with a clean separation of concerns.

```
app/
├── data/
│   ├── model/
│   │   ├── UserProfile.kt
│   │   └── Medication.kt
│   └── repository/
│       ├── UserRepository.kt
│       └── MedicationRepository.kt
├── ui/
│   ├── auth/
│   │   ├── LoginScreen.kt
│   │   └── AuthViewModel.kt
│   ├── healthpass/
│   │   ├── HealthPassScreen.kt
│   │   └── HealthPassViewModel.kt
│   ├── medication/
│   │   ├── MedicationScreen.kt
│   │   └── MedicationViewModel.kt
│   ├── vitals/
│   │   ├── VitalsScreen.kt
│   │   └── VitalsViewModel.kt
│   └── theme/
│       ├── Color.kt
│       ├── Type.kt
│       └── Theme.kt
└── MainActivity.kt
```

### Layer Responsibilities

| Layer | Responsibility |
|-------|----------------|
| **Models** | Data classes mirroring Firestore documents (`UserProfile`, `Medication`) |
| **Repositories** | Firebase I/O via Coroutines `await()` and `callbackFlow` for real-time updates |
| **ViewModels** | Manage UI state, handle user intent, survive configuration changes |
| **Views** | Pure Composable functions observing ViewModel state — zero business logic |

---

## 🛠️ Tech Stack

| Category | Technology |
|----------|-----------|
| Language | Kotlin |
| UI Framework | Jetpack Compose (Material Design 3) |
| Navigation | Jetpack Compose Navigation (`NavHost`) |
| State Management | `StateFlow` + `ViewModel` |
| Authentication | Firebase Authentication |
| Database | Cloud Firestore (NoSQL, real-time) |
| Async | Kotlin Coroutines + `callbackFlow` |
| Architecture | MVVM |

---

## 🗄️ Firestore Schema

```
Firestore
├── users/
│   └── {uid}/                    ← UserProfile document
│       ├── name: String
│       ├── age: Int
│       ├── gender: String
│       ├── bloodGroup: String
│       ├── phone: String
│       └── allergies: List<String>
│
└── medications/
    └── {medicationId}/           ← Medication document
        ├── uid: String           ← Links to users/{uid}
        ├── name: String
        ├── dosage: String
        ├── frequency: String
        ├── reminderTime: Timestamp
        ├── notes: String
        └── lastTakenAt: Timestamp
```

---

## 🔒 Security

- **Firestore Security Rules** — Users can only read, write, or modify documents matching their authenticated `uid`
- **No local plain-text storage** — All sensitive health data is stored exclusively on Firebase's secure cloud infrastructure
- **Firebase Auth session management** — Tokens handled automatically with secure refresh

```js
// Firestore Security Rules
rules_version = '2';
service cloud.firestore {
  match /databases/{database}/documents {
    match /users/{uid} {
      allow read, write: if request.auth.uid == uid;
    }
    match /medications/{docId} {
      allow read, write: if request.auth.uid == resource.data.uid;
    }
  }
}
```

---

## 🚀 Getting Started

### Prerequisites
- Android Studio Hedgehog (2023.1.1) or later
- Android SDK 26+
- A Firebase project with Authentication and Firestore enabled

### Setup

1. **Clone the repository**
   ```bash
   git clone https://github.com/your-org/arogya-sahaya.git
   cd arogya-sahaya
   ```

2. **Connect Firebase**
   - Go to [Firebase Console](https://console.firebase.google.com) and create a new project
   - Add an Android app with your package name
   - Download `google-services.json` and place it in the `app/` directory

3. **Enable Firebase services**
   - Authentication → Enable Google Sign-In and Email/Password
   - Firestore → Create database in production mode
   - Apply the security rules from the section above

4. **Build and run**
   ```bash
   ./gradlew assembleDebug
   ```
   Or open the project in Android Studio and click **Run**.

---

## 🗺️ Roadmap

### ✅ Phase 1 (Current)
- [x] Google & Email authentication
- [x] Digital Health Pass (profile card)
- [x] Medication management with reminders
- [x] Vitals logging
- [x] Emergency SOS trigger
- [x] Health camps screen

### 🔜 Phase 2
- [ ] **Local Notifications** — AlarmManager-based alerts even when the app is closed
- [ ] **Wearable Integration** — Sync vitals from smartwatches via Health Connect API
- [ ] **Doctor Portal** — QR code-based secure read-only access for medical professionals
- [ ] **Vitals Trend Graphs** — Visual charts showing health data over time

---

## 📄 License

This project is licensed under the MIT License. See the [LICENSE](LICENSE) file for details.

---

## 🤝 Contributing

Contributions, issues, and feature requests are welcome! Feel free to open an issue or submit a pull request.

---

<p align="center">Made with ❤️ for better health management · <b>Arogya-Sahaya</b></p>
