# Changelog — GTTMS Mobile App (`GTTMS-APP`)

All notable versioned milestones of the **GTTMS Mobile Application** (Resident/Guest PWA Companion & Driver Mobile App in Kotlin + Jetpack Compose) are documented here.

- **Repository:** https://github.com/MihoWyllt/GTTMS-APP
- **Local Android Studio Project:** `C:\Users\Miho\AndroidStudioProjects\GTTMS`
- **Stack:** Kotlin `2.3.20` · Android Gradle Plugin `9.0.1` · Jetpack Compose BOM `2026.03.01` · Gradle `9.1.0` (`compileSdk = 37`, `targetSdk = 37`, `minSdk = 24`)

---

## [v0.3.1] — 2026-12-09 (`a3b3a1c`)
### Changed / Added
- Replaced placeholder logo with the updated **GTTMS** logo set exported and cropped to clean bounds inside `app/src/main/res/drawable-nodpi/`:
  - `gttms_logo.png` (`880x399`) — white truck + GPS signal waves + rounded border for `#1113A2` Auth screens
  - `gttms_logo_blue.png` (`880x399`) — `#1113A2` blue truck variant for light surfaces
  - `gttms_badge.png` (`382x269`) — `#1113A2` oval `GTTMS` emblem badge
- Verified `assembleDebug` and `testDebugUnitTest` pass cleanly after asset updates.

---

## [v0.3.0] — 2026-12-09 (`b6a75aa`)
### Added
- Implemented all Figma-designed **Resident/Guest** and **Driver** mobile screens with simple, structured state management:
  - `ui/screens/AuthScreens.kt`:
    - `LoginScreen` (`#1113A2` background, Resident/Guest vs. Driver role selector, `Forgot Your Password?` dialog, `LOGIN`, `Sign-Up`, `Continue as Guest`)
    - `SignUpScreen` (Username, Password, Confirm Password, `+63 Phone Number`, 4-box `4-Pin OTP`, `SIGN-UP`)
  - `ui/screens/MapScreen.kt`:
    - West Bank Road corridor map (`map_bg.png`) and route overlay (`route_line.xml`)
    - `ResidentTruckDetailsSheet` (expand/collapse handle, **Truck 17**, ETA `10 Minutes`, `1km away | Currently at Pickup Point C`, `Truck Is 50% Full` progress bar)
    - `DriverRouteSheet` (**Route A**, `Start Route` → active telemetry pill `GPS Broadcast Active (5s)`, `Current Pick-Up Spot - C`, next-stop summary, stop collection progress bar, `Mark As Collected` progression, `Report Issue` dialog)
  - `ui/screens/ScheduleScreen.kt`:
    - Shared weekly `1 SUN`–`7 SAT` day selector grid, `CURRENT` card, and `COMING UP` list for both Resident (`Schedule`) and Driver (`Schedule/Routes` with clickable `View Route`)
  - `ui/screens/SettingsScreen.kt`:
    - Profile card with `Edit` dialog, Guest translucent `"Login to Access / Sign-Up"` overlay, Resident SMS notification & `"When to Alert?"` dropdown, Driver `LOCATION SHARING` & `NAVIGATION AND ALERTS` toggles, live `Dark Mode` toggle, and `Log Out`
  - `ui/GttmsApp.kt` & `MainActivity.kt` — single-state navigation across `LOGIN`, `SIGN_UP`, and `MAIN` tabs (`Map`, `Schedule`, `Settings`)
- Added `app/src/test/kotlin/com/gttms/app/GttmsModelsTest.kt` unit tests and removed unused template boilerplate.

---

## [v0.2.0] — 2026-12-09 (`8beedfd`)
### Added
- Design system & theme tokens (`ui/theme/Color.kt`, `Type.kt`, `Theme.kt`):
  - Brand colors (`#1113A2`, `#0A2F6B`, `#44526A`, `#FF8800`, `#BCBCBC`, `#D9D9D9`, `#9D9D9D`, `#FF0000`) + Light/Dark `ColorScheme`
  - Bundled `Montserrat` and `Karla` variable fonts in `app/src/main/res/font/`
- Figma visual assets & converted Android Vector Drawables:
  - `res/drawable-nodpi/gttms_logo.png`, `map_bg.png`
  - `res/drawable/ic_nav_map.xml`, `ic_nav_schedule.xml`, `ic_nav_settings.xml`, `ic_play_arrow.xml`, `ic_logout.xml`, `ic_dropdown.xml`, `route_line.xml`
- Data models & mock data (`model/GttmsModels.kt`) + reusable Figma components (`ui/components/GttmsComponents.kt`).

---

## [v0.1.0] — 2026-12-09 (`12b4213`)
### Added
- Initialized the Android Studio Jetpack Compose `empty-activity` scaffold (`com.gttms.app`) with Gradle wrapper `9.1.0` and connected remote `origin` to `MihoWyllt/GTTMS-APP`.
