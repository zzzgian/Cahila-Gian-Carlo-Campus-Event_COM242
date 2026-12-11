# Test Log · Campus Events (Android Intents)

## Test Environment
- **IDE:** Android Studio
- **Emulator / API Level:** Medium Phone API 35 (Google Play / AOSP)

## Test Results

| Test Case | Input / Action | Expected Result | Actual Result | Status |
|-----------|----------------|-----------------|---------------|--------|
| **Automated Self-Check** | Run `LabSelfCheckTest.java` (`t01`–`t08`) | All 8 instrumented tests pass | All 8 tests (`t01`–`t08`) passed | PASS |
| **Valid Input (Standard)** | Title: `Campus Tech Expo`, Seats: `40` | Opens `EventDetailsActivity` showing `Campus Tech Expo`, `Seats: 40`, `National University Manila`; map button enabled | Displayed exact title, `Seats: 40`, venue, and enabled map button | PASS |
| **Valid Input (Boundary 0)** | Title: `Campus Tech Expo`, Seats: `0` | Opens `EventDetailsActivity` showing `Seats: 0` | Displayed `Seats: 0` | PASS |
| **Invalid Title (Spaces)** | Title: `"   "`, Seats: `40` | Shows `"Enter an event title"` error on `eventInput` and stays on `MainActivity` | Error shown; remained on form | PASS |
| **Invalid Seats (Blank)** | Title: `Campus Tech Expo`, Seats: `""` | Shows `"Enter a whole number of 0 or more"` error on `seatInput` | Error shown; remained on form | PASS |
| **Invalid Seats (Overflow)** | Title: `Campus Tech Expo`, Seats: `2147483648` | Catches `NumberFormatException`, shows `"Enter a whole number of 0 or more"` | Error shown; no crash | PASS |
| **Missing Extras** | Temporarily commented out `SEATS` and `VENUE` `putExtra` calls | Shows `Seats unavailable`, `Venue unavailable`, and disables `openMap` button | Displayed both fallbacks and disabled `openMap` (lines restored afterward) | PASS |
| **Implicit Map Handoff (With Maps)** | Tap **Open venue in Maps** with Google Maps installed | Launches Maps searching for `National University Manila` | Google Maps opened pinned at National University Manila | PASS |
| **Implicit Map Handoff (No Maps)** | Tap **Open venue in Maps** on AOSP image without map handler | Catches `ActivityNotFoundException` and shows Toast `"No map app available."` | Displayed `"No map app available."` Toast without crashing | PASS |

## Reflection

An **explicit Intent** specifies the exact target component class inside the application (`new Intent(MainActivity.this, EventDetailsActivity.class)`), which guarantees navigation to a known internal screen and allows typed data (`String` and `int`) to be passed reliably via `putExtra()` and retrieved with default fallbacks. In contrast, an **implicit Intent** declares a general action (`Intent.ACTION_VIEW`) and a data URI (`geo:0,0?q=...`) without naming a specific package, letting the Android OS resolve any external app capable of handling map queries. Because external handlers are not guaranteed to exist on every device or emulator image, wrapping `startActivity()` in a `try-catch (ActivityNotFoundException)` block ensures the app degrades gracefully with a user-facing message instead of crashing.