# Selenium Interview Coding — Commands

> Run all `mvn` commands from the **project root** (the folder with `pom.xml`).
> In **PowerShell**, put quotes around the whole `-D...` argument when it contains a `.` — e.g. `"-Dtest=actions_class.*"`. Without them PowerShell splits the argument at the dot.

## Run Tests

### Run single test class
```powershell
mvn test -Dtest=ClassName
```

### Run single test class (with package)
```powershell
mvn test "-Dtest=actions_class.Drag_and_Drop"
```

### Run single test method
```powershell
mvn test "-Dtest=ClassName#methodName"
```

### Run all tests in a package
```powershell
mvn test "-Dtest=actions_class.*"
```

### Run all tests in several packages
```powershell
mvn test "-Dtest=actions_class.*,tabs_windows.*"
```

### Run all tests in project
Uses `testng.xml` if it is configured in `pom.xml` (surefire `suiteXmlFiles`); otherwise only classes named `Test*`, `*Test`, `*Tests`, `*TestCase`.
```powershell
mvn test
```

### Run with a TestNG XML file
```powershell
mvn test "-Dsurefire.suiteXmlFiles=testng.xml"
```

> Only methods marked `@Test` run with `mvn test`. Classes with `public static void main` are ignored — run those with right-click → Run Java.

## Maven Commands

### Clean and build
```powershell
mvn clean install
```

### Clean and test
```powershell
mvn clean test
```

### Compile tests only (quick check for compile errors)
```powershell
mvn clean test-compile
```

### Skip tests during build
```powershell
mvn clean install -DskipTests
```

## Environment Checks

### Java version on PATH
```powershell
java -version
```

### Maven version + the Java Maven uses (from JAVA_HOME)
```powershell
mvn -version
```

### Show JAVA_HOME in the current terminal
```powershell
$env:JAVA_HOME
```

### Set JAVA_HOME for this terminal only (temporary)
```powershell
$env:JAVA_HOME = "C:\Program Files\Java\jdk-21"
```

### Find which executable runs (every match on PATH, first one wins)
```powershell
where.exe mvn
where.exe java
where.exe chromedriver
```

> After changing environment variables in Windows, **fully restart VS Code** (check Task Manager for leftover Code.exe). Terminals keep the old values.

## Git

### See what changed
```powershell
git status
```

### Remove a file from git and disk
```powershell
git rm chromedriver.exe
```

### Check whether a file is ignored (and by which rule)
```powershell
git check-ignore -v chromedriver.exe
```

## Troubleshooting

| Error | Meaning | Fix |
|---|---|---|
| `invalid target release: 21` | Maven runs on an older JDK than `pom.xml` targets | Point `JAVA_HOME` to JDK 21, restart VS Code, check `mvn -version` |
| `chromedriver version (X) ... might not be compatible` / `SessionNotCreatedException` | An old chromedriver.exe was found on PATH or in the project | Delete it — Selenium Manager downloads the right driver |
| `SLF4J: Failed to load class "org.slf4j.impl.StaticLoggerBinder"` | No logging library installed | Harmless warning — ignore |
| `The import ... cannot be resolved` after editing `pom.xml` | VS Code has not reloaded dependencies | Right-click `pom.xml` → Reload Projects, or Ctrl+Shift+P → Java: Clean Java Language Server Workspace |

## VS Code Shortcuts

| Action | Shortcut |
|---|---|
| Run test from editor | Right-click inside test file → Run Test |
| Open terminal | ``Ctrl + ` `` (backtick) |
| Open file quickly | `Ctrl + P` → type filename |
| Problems panel | `Ctrl + Shift + M` |
| Command palette | `Ctrl + Shift + P` |
| Search in all files | `Ctrl + Shift + F` |
| Markdown preview | `Ctrl + Shift + V` |
