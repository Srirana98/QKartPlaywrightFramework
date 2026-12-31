# QKart E-Commerce Automation — Playwright Java

Training application: https://crio-qkart-frontend-qa.vercel.app/

This is the Playwright Java equivalent of the QKart Selenium assignment. Java 17, Playwright 1.49.0, Maven, TestNG 7.9.0 and Page Object Model. There is no Selenium or WebDriverManager dependency. Bundled Chromium and Firefox are used for parallel execution. Confirm the Playwright substitution with the trainer because the original assignment names Selenium and implicit waits.

## From scratch or import

The **STEP_BY_STEP_GUIDE.md** contains every source/config file in creation order, explanations, executable commands for Windows, Eclipse instructions, testing and Git submission. For a quick start: extract ZIP; Eclipse > File > Import > Maven > Existing Maven Projects > select this folder. Right-click project > Maven > Update Project.

## Run

Install JDK 17, Maven 3.9.x, Eclipse and Git. In Command Prompt or PowerShell, change to the directory containing pom.xml.

```bash
java -version
javac -version
mvn -version
git --version
mvn clean test-compile
mvn test "-DsuiteFile=offline.xml"
mvn test-compile exec:java "-Dexec.mainClass=com.microsoft.playwright.CLI" "-Dexec.classpathScope=test" "-Dexec.args=install chromium firefox"
mvn test "-DsuiteFile=smoke.xml"
mvn test
mvn test "-DsuiteFile=parallel.xml"
```

offline.xml: 3 offline utility tests, no browser. smoke.xml: Classes 1–3, six homepage methods. testng.xml: all six assignment classes (9 methods), Chromium. parallel.xml: Chromium and Firefox simultaneously, 18 methods. Config supports -Dheadless=true. For direct Eclipse TestNG execution install TestNG for Eclipse and right-click the XML > Run As > TestNG Suite. Browser install is required first.

**Browser safety:** fresh demo account for each shopping test and browser, fictional addresses, no actual purchase. No browser credentials or actual addresses in Git. Do not repeatedly register accounts unnecessarily. Class4 uses assignment demo login only and never changes its cart.

## Results and evidence

- TestNG XML and HTML reports in target/surefire-reports/ (or test-output/ when using the Eclipse TestNG runner).
- Failure screenshots in target/screenshots/.
- Compilation checked targeting Java 17 with the pinned libraries. Offline TestNG utility checks passed 3/3 using direct TestNG execution with downloaded jars. Full Maven build and browser automation not run here.
- Previous public UI inspection (30 Dec 2026): guest homepage 14 DOM images/4 links, correct QKart title and placeholder, exact product names and sizes. Authenticated cart/checkout locators derived from the public frontend bundle and require local validation. Counts may change.
- Potential duplicate-cart message discrepancy: assignment text differs from deployed frontend's text. The test intentionally fails if the required wording differs. No runtime defect confirmed here.
- The original assignment did not state a separate browser title for checkout. Tests expect QKart plus /checkout URL, then validate addresses; update baseline if trainer supplies a different expected title.

## Git

Create an empty GitHub repository first. Run the commands in the full guide. No remote GitHub repository has been created here. Use PROJECT_REPORT_TEMPLATE.md and TEST_CASES.md when recording real local results.
