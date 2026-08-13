# Experiment 2 – Android Activity Lifecycle

**Name:** Isha Kumari  
**USN:** 25MCAR0098  
**Experiment:** 2  
**Topic:** Implement Android Activity Lifecycle using Lifecycle Methods  
**Technology:** Android Studio, Kotlin, XML, Android SDK

## 1. Aim

To implement and demonstrate the **Android Activity Lifecycle** using lifecycle callback methods such as `onCreate()`, `onStart()`, `onResume()`, `onPause()`, `onStop()`, and `onDestroy()`.

## 2. Objective

- Understand the Android Activity Lifecycle.
- Implement lifecycle callback methods in Kotlin.
- Observe the order in which lifecycle methods are executed.
- Use Android Studio Logcat to monitor lifecycle events.
- Understand what happens when an Activity starts, moves to the background, and resumes.

## 3. Concept / Technology

An **Activity** represents a single screen or user interface in an Android application. Android manages the Activity through different lifecycle states and automatically calls lifecycle methods as the Activity changes state.

| Method | Purpose |
|---|---|
| `onCreate()` | Called when the Activity is created. Used for initial setup and loading the layout. |
| `onStart()` | Called when the Activity becomes visible. |
| `onResume()` | Called when the Activity comes to the foreground and the user can interact with it. |
| `onPause()` | Called when the Activity is losing focus or is partially covered. |
| `onStop()` | Called when the Activity is no longer visible. |
| `onDestroy()` | Called when the Activity instance is being destroyed. |

### Normal Lifecycle Flow

```text
onCreate()
    ↓
onStart()
    ↓
onResume()
    ↓
Activity Running
    ↓
onPause()
    ↓
onStop()
    ↓
onDestroy()
```

When a stopped Activity returns to the foreground:

```text
onStop()
    ↓
onStart()
    ↓
onResume()
```

>
## 4. Scenario Used

The screen displays:

**Activity Lifecycle**

and a status message showing the currently executed lifecycle method.

The application also writes lifecycle events to **Logcat** using the `LIFECYCLE` tag. This allows the lifecycle transitions to be observed while interacting with the Android emulator.

## 5. Implementation

The lifecycle methods were implemented in `MainActivity.kt`.

```kotlin
override fun onCreate(savedInstanceState: Bundle?) {
    super.onCreate(savedInstanceState)
    setContentView(R.layout.activity_main)

    statusText = findViewById(R.id.statusText)

    Log.d("LIFECYCLE", "onCreate() called")
    statusText.text = "onCreate() called"
}

override fun onStart() {
    super.onStart()

    Log.d("LIFECYCLE", "onStart() called")
    statusText.text = "onStart() called"
}

override fun onResume() {
    super.onResume()

    Log.d("LIFECYCLE", "onResume() called")
    statusText.text = "onResume() called"
}

override fun onPause() {
    super.onPause()

    Log.d("LIFECYCLE", "onPause() called")
}

override fun onStop() {
    super.onStop()

    Log.d("LIFECYCLE", "onStop() called")
}

override fun onDestroy() {
    super.onDestroy()

    Log.d("LIFECYCLE", "onDestroy() called")
}
```

## 6. Project Folder and File Structure

```text
Experiment2/
│
├── app/
│   └── src/
│       └── main/
│           ├── java/
│           │   └── com/
│           │       └── example/
│           │           └── experiment2/
│           │               └── MainActivity.kt
│           │
│           ├── res/
│           │   └── layout/
│           │       └── activity_main.xml
│           │
│           └── AndroidManifest.xml
│
├── build.gradle / build.gradle.kts
├── settings.gradle / settings.gradle.kts
└── README.md
```

### Important Files

- **`MainActivity.kt`** – Contains the Activity code and lifecycle methods.
- **`activity_main.xml`** – Defines the user interface.
- **`AndroidManifest.xml`** – Contains the Activity configuration and launcher Activity.
- **`README.md`** – Documents the experiment.
## 7. Test Cases

### Test Case 1 – Activity Launch

**Objective:** Verify lifecycle callbacks when the application is launched.

**Steps:**
1. Run the application.
2. Observe the Activity on the emulator.
3. Open Logcat.
4. Filter Logcat using `LIFECYCLE`.

**Expected Result:**

```text
onCreate() called
onStart() called
onResume() called
```

**Screenshot:**

![Test Case 1 - Activity Launch](./Screenshots/test-case-1-launch.png)

---

### Test Case 2 – Activity Goes to Background

**Objective:** Verify lifecycle callbacks when the Activity is moved to the background.

**Steps:**
1. Launch the application.
2. Wait until `onResume()` is displayed.
3. Press the Home button on the emulator.
4. Observe Logcat.

**Expected Result:**

```text
onPause() called
onStop() called
```

**Screenshot:**

![Test Case 2 - Activity Goes to Background](./Screenshots/test-case-2-background.png)

---

### Test Case 3 – Activity Resumes

**Objective:** Verify lifecycle callbacks when the user returns to the application.

**Steps:**
1. Start the application.
2. Press the Home button.
3. Open the application again from Recent Apps.
4. Observe Logcat.

**Expected Result:**

```text
onStart() called
onResume() called
```

**Screenshot:**

![Test Case 3 - Activity Resumes - USN and Name](./Screenshots/test-case-3-resume-usn.png)

---

## 8. Output

Lifecycle events can be verified through Android Studio Logcat using the `LIFECYCLE` filter.

### Output Screenshot

![Application Output](./Screenshots/output.png)

---

## 9. Test Summary

| Test Case | Action | Expected Lifecycle Events | Result |
|---|---|---|---|
| TC1 | Launch application | `onCreate → onStart → onResume` | Pass |
| TC2 | Press Home / move app to background | `onPause → onStop` | Pass |
| TC3 | Return to application | `onStart → onResume` | Pass |

## 10. Learning Outcome

After completing this experiment, I understood:

- How Android manages an Activity throughout its lifetime.
- The purpose of different lifecycle callback methods.
- The difference between visible, active, paused, and stopped states.
- How to implement lifecycle methods in Kotlin.
- How to use Logcat to observe Android application behavior.
- How user actions affect the Activity lifecycle.

## 11. Conclusion

The Android Activity Lifecycle was successfully implemented using Kotlin. The lifecycle methods `onCreate()`, `onStart()`, `onResume()`, `onPause()`, `onStop()`, and `onDestroy()` were implemented and their execution was observed using Android Studio Logcat.

The experiment demonstrates how Android manages an Activity as the user interacts with the application and how lifecycle callbacks can be used to perform appropriate operations at different stages of an Activity's lifetime.

## 12. Student Details

**Name:** Isha Kumari  
**USN:** 25MCAR0098  
**Experiment:** 2 – Android Activity Lifecycle