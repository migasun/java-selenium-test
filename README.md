# student_score2

A small Java + Selenium sample project that reads dynamically rendered student score rows from a web page.

## What this project does

- Opens a target page in headless Chrome.
- Waits until async data loading is complete (`data-loaded=true` on `#status`).
- Reads table rows from `#score-body`.
- Prints each student record to the console.

Main entry point: `src/main/java/ReadVueDynamicContentTool.java`

## Requirements

From the current `pom.xml`, this project is configured with:

- Java compiler source/target: `25`
- Maven dependency: `org.seleniumhq.selenium:selenium-java:4.44.0`

You will also need:

- A compatible JDK installed locally.
- Google Chrome available on the machine.
- Network access to the current target URL in code:
  - `http://itouch.cycu.edu.tw/test/vue`

## Project layout

- `src/main/java/ReadVueDynamicContentTool.java`: Selenium runner.
- `src/main/java/StudentScore.java`: simple student score model.
- `web/test/vue/index.html`: sample page that renders rows from JSON.
- `web/test/vue/data.json`: sample data used by the page.

## Build

```powershell
mvn clean package
```

## Run

Use Maven Exec Plugin directly:

```powershell
mvn org.codehaus.mojo:exec-maven-plugin:3.5.0:java -Dexec.mainClass=ReadVueDynamicContentTool
```

## Notes

- If your environment cannot access the default URL, update `TARGET_URL` in `ReadVueDynamicContentTool`.
- Headless mode is enabled by default in code (`--headless=new`).
- If Chrome startup fails in your environment, review Chrome/driver availability and OS sandbox restrictions.

