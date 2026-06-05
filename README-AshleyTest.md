# Ashley Furniture simple automated test (TestNG + Selenium)

Files added under the `HybrideFrameEclipse` project as a minimal example test using the project's hybrid-style layout:

- `src/main/java/com/qa/pages/AshleyHomePage.java`  - page object for the home page
- `src/test/java/com/qa/base/BaseTest.java`        - simple WebDriver/TestNG bootstrap
- `src/test/java/com/qa/tests/AshleyHomePageTest.java` - a TestNG test that opens the site, accepts cookies and searches
- `src/test/resources/config.properties`          - basic configuration (base.url, chrome.driver.path, headless)
- `testng.xml`                                    - TestNG suite to run the test

Quick setup and run
1. Ensure the project `pom.xml` contains Selenium and TestNG dependencies. Example dependencies to add if not present:

```xml
<!-- add into your <dependencies> -->
<dependency>
  <groupId>org.seleniumhq.selenium</groupId>
  <artifactId>selenium-java</artifactId>
  <version>4.11.0</version>
</dependency>
<dependency>
  <groupId>org.testng</groupId>
  <artifactId>testng</artifactId>
  <version>7.8.0</version>
  <scope>test</scope>
</dependency>
```

Optionally add WebDriverManager to avoid managing chromedriver manually:

```xml
<dependency>
  <groupId>io.github.bonigarcia</groupId>
  <artifactId>webdrivermanager</artifactId>
  <version>5.4.1</version>
</dependency>
```

2. Put `chromedriver.exe` somewhere and update `src/test/resources/config.properties` with `chrome.driver.path=C:\\path\\to\\chromedriver.exe` or add chromedriver to your PATH. Alternatively add WebDriverManager dependency and modify `BaseTest` to use it.

3. Run the suite from command line (from project root):

Windows cmd:
```
mvn test -Dsurefire.suiteXmlFiles=testng.xml
```

Or run the `AshleyHomePageTest` from your IDE as TestNG test.

Notes and next steps:
- Selectors in `AshleyHomePage` are best-effort and may need tuning if the site changes (use browser inspector to refine CSS/XPath).
- Add explicit waits and better error handling for production-ready tests.
- Integrate with existing framework utilities (reporting, logging, data-driven inputs) as needed.
