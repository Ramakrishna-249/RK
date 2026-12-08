# RK

## Software Testing – Registration Page

Java 17, Selenium 4.31.0, TestNG 7.11.0 and Maven.

This educational project recreates the supplied registration screenshot with intentional defects. It does not connect to an external website or collect real credentials.

## Execute in GitHub Codespaces

1. Click Code > Codespaces > Create codespace on main.
2. Open Terminal > New Terminal.
3. Run `java -version` and `mvn -version`. Java 17 or newer is required. If Maven is missing, run `sudo apt-get update && sudo apt-get install -y maven`.
4. On an x86-64 Ubuntu codespace, install Chrome if missing:

   ```bash
   curl -fsSL https://dl.google.com/linux/direct/google-chrome-stable_current_amd64.deb -o /tmp/chrome.deb
   sudo apt-get update
   sudo apt-get install -y /tmp/chrome.deb
   export CHROME_BIN=/usr/bin/google-chrome
   ```

5. Run `mvn clean test` from the repository root.

Selenium Manager resolves ChromeDriver automatically (network access required). Chrome runs headlessly.

## View the HTML page

Run `python3 -m http.server 8000 --directory src/main/resources`. Open port 8000 from the Ports tab and navigate to /registration.html. Stop the server with Ctrl+C.

## Expected results

10 tests, 0 failures, 0 errors, 0 skipped when the browser environment and demo work as intended. Nine tests confirm intentional defects; one checks controls. This is an expected result, not an executed Maven result. See target/surefire-reports/ for actual reports.

See [defect report](docs/defects.md). The source screenshot is in the original downloadable project archive.
