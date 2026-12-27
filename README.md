# Selenium basics in Java

Twelve short programs, each showing one part of Selenium WebDriver.

| Program | What it shows |
|---|---|
| `FirstSeleniumExample` | Opening pages, back, forward and refresh |
| `BasicOperations` | Clearing a field and typing in it |
| `AdvanceOperatios` | Drag and drop, hover, right click and double click |
| `ImplicitWait`, `ExplicitWait`, `FluentWaitExample` | Three ways to wait for a slow page |
| `HandleAlerts` | Simple, confirmation and prompt alerts |
| `HandleFrame` | Clicking inside a frame that is inside another frame |
| `HandleMultiTabWin` | Switching between tabs and windows |
| `JSExample` | Scrolling with JavaScript |
| `StaticWebTable`, `DynamicWebTable` | Reading a table, also when its rows and columns move |

## Try the demo

You need **Java 17 or newer** and **Google Chrome**. Maven downloads itself on the first run.

```bash
git clone https://github.com/ParthGawli37/Java-Automation-ITV.git
cd Java-Automation-ITV
./mvnw compile exec:java          # Windows: mvnw.cmd compile exec:java
```

Chrome opens once for each program, and the list at the end shows which ones worked. It takes about a minute.

| What to run | Command |
|---|---|
| All programs | `./mvnw compile exec:java` |
| One program | `./mvnw compile exec:java "-Dexec.mainClass=selenium.HandleAlerts"` |
| Without showing the browser | add `-Dheadless=true` |
| On the public practice sites | add `-Dsite=live` |

In Eclipse, import it with **File > Import > Existing Maven Projects**, then run any program as a Java application.

## Built to keep working

- The programs use small practice pages bundled in `resources/demo-site`, so they do not break when a public
  website changes or is down.
- The Maven version and every library version are fixed, so a later run uses the same code as today.
- Selenium finds the matching browser driver by itself. No driver path is stored in the project.
- A GitHub Actions workflow runs all the programs on every change and once a month.

If a future Chrome is too new for the Selenium version used here, raise the `selenium-java` version in `pom.xml`.

Author: Parth Gawli
