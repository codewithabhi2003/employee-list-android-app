# Employee App (Assignment 2)

Reads JSON from https://aamras.com/dummy/EmployeeDetails.json, shows the
`employees` array in a ListView (name + salary). Tapping a row opens a second
activity with that employee's name, age and salary.

## Files
- app/src/main/java/com/example/employeeapp/MainActivity.java  - download, parse, ListView
- app/src/main/java/com/example/employeeapp/DetailActivity.java - single employee screen
- app/src/main/java/com/example/employeeapp/Employee.java       - model
- app/src/main/res/layout/activity_main.xml, activity_detail.xml
- .github/workflows/build-apk.yml - builds the APK online

## Option A: Android Studio
1. File > Open > select the EmployeeApp folder (the one with settings.gradle).
2. Wait for Gradle sync (internet needed). Install API 34 if asked.
3. Run on an emulator or a USB phone.

## Option B: No Android Studio (VS Code + GitHub)
1. Open the EmployeeApp folder in VS Code.
2. Create a free GitHub account and a new empty repository.
3. In the VS Code terminal:
   git init
   git add .
   git commit -m "Employee app"
   git branch -M main
   git remote add origin https://github.com/<your-username>/<repo>.git
   git push -u origin main
4. On GitHub open Actions, wait 3-5 minutes for "Build APK", then download
   app-debug-apk from Artifacts.
5. Unzip it, copy app-debug.apk to your phone and install it
   (allow "Install unknown apps"). An emulator like BlueStacks/LDPlayer also works.

## Test
- The list should show 7 employees: James, Robert, Emma, Mohammed, Kumar, Ganesh, Krish.
- Tap one: the detail screen shows Name, Age, Salary.
- Turn off internet and reopen: a Toast shows "Failed to load data".

## Host / share
- Debug APK: upload app-debug.apk to Google Drive or GitHub Releases and share the link.
- Signed release: Build > Generate Signed App Bundle / APK (Android Studio).
- Google Play: Play Console account ($25 one-time fee), upload the signed .aab.
