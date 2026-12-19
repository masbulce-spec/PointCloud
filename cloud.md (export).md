# cloud.md - project rules

Every update to the photo to point cloud Android app must follow these rules. Read this file and the plan document before writing or changing any code.

## 1. Process rules

- Plan first. Before any new feature, update the plan document, then write code.
- Ask first. If the database schema, user load or hosting choice is unclear, ask before coding.
- One phase at a time. Finish and test a phase before starting the next one.
- Every change that breaks a rule here must first be written into this file with a reason.

## 2. Tech stack

- App language: Kotlin.
- Engine: C++ through the Android NDK.
- UI: Jetpack Compose.
- Camera: CameraX.
- Viewer: OpenGL ES or Filament.
- Local database: Room on SQLite.
- Minimum Android version: to be decided, recorded here when chosen.
- Test phone: Motorola Edge 50 Fusion, 8 GB RAM.

## 3. Code structure

- Three layers: ui, domain, data. The UI never talks to the database or engine directly.
- The C++ engine sits behind one small Kotlin interface, so it can be swapped or moved to a PC or server later.
- Heavy work never runs on the main thread. Processing runs in a foreground service.
- Each feature gets its own package. No giant files.

## 4. Performance and memory rules

- Resize photos before processing, about 1200 to 1500 pixels wide.
- Safe limit on the test phone is about 30 to 60 photos per job. Above that, process in batches and warn the user.
- Processing must be pausable and resumable, and must survive the app being closed.
- Release native memory explicitly. Test for leaks on every phase.

## 5. Data and storage rules

- Originals, resized photos and point cloud files live in app storage, one folder per project.
- The database stores only records and paths, never the big files.
- Export formats: PLY first, LAS later.
- Measuring always requires a set scale. Without a scale, show measurements as unscaled units and say so.

## 6. Git and GitHub workflow

- Code is written locally, committed in small steps, and pushed to GitHub.
- Commit message format: short, present tense, one change each.
- Main branch always builds. New work happens on feature branches.
- Never commit keys, passwords or local config files.

## 7. Testing rules

- Keep a small fixed test set of photos, one small object and one wall, to check every engine change.
- Record time, peak memory and phone temperature for each test run in the plan document.

## 8. Costs and scope

- Personal use only. No accounts, no ads, no subscriptions unless the plan document says otherwise.
- No paid services in phase one. Cloud or server processing is added only after phase 6 is decided.
