# CineBook

Selenium + TestNG + Maven project (Page Object Model) for a **movie ticket booking** website.

## Folder structure
```
CineBook
├── docs/                         project documentation
├── src/main/java/com/cinebook
│   ├── config/TestConfig.java    waits + demo site server
│   └── pages/                    BasePage, HomePage, CalculatorPage, ContactPage
├── src/test/java/com/cinebook
│   ├── base/BaseTest.java        opens / closes Chrome
│   └── tests/                    Navigation, TextAndButton, ClickAndKeys,
│                                 CheckboxAndRadio, ManageAndWindow
├── src/test/resources/site/      demo website: index.html + checkbox-demo.html
├── pom.xml
├── README.md
└── testng.xml
```

## Run
Needs JDK 17 or 21, Maven and Google Chrome.

- Eclipse: File > Import > Maven > Existing Maven Projects, then right-click `testng.xml` > Run As > TestNG Suite
- Command line: `mvn clean test`
- Without a visible browser (most stable): `mvn clean test -Dheadless=true`

Expected result: `Tests run: 8, Failures: 0, Errors: 0, Skipped: 0` and `BUILD SUCCESS`.

## If Chrome closes or freezes during the run
- Use JDK 17 or 21 (Java 25 is very new).
- Before a new run, end old `chrome.exe` and `chromedriver.exe` processes in Task Manager.
- Do not click or type in other windows while the tests are running.
