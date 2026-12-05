# Service Guide (`Army-App`)

Android application built in **Google AI Studio** (`com.aistudio.serviceguide.rvktnm`) and managed on GitHub (`davidmgrandy3-a11y/Army-App`), prepared for Android App Bundle (`.aab`) builds and **Google Play Console** distribution.

## Overview

- **Package Name:** `com.aistudio.serviceguide.rvktnm`
- **Repository:** `davidmgrandy3-a11y/Army-App` (`main` branch)
- **Distribution:** Signed `.aab` release builds uploaded to Google Play Console (internal/beta testing and production tracks)

## Repository Structure

```text
Army-App/
├── .github/
│   └── workflows/
│       └── main.yml        # GitHub Actions CI/CD workflow for building/signing .aab
├── app/                    # Android application module and source files
├── gradle/                 # Gradle wrapper configuration and version catalog
├── build.gradle.kts        # Root Gradle build script
├── settings.gradle.kts       # Project and module settings
└── README.md
