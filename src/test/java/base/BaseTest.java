package base;

import com.microsoft.playwright.*;
import com.microsoft.playwright.options.WaitUntilState;
import org.testng.ITestResult;
import org.testng.annotations.*;
import utilities.ConfigReader;
import java.nio.file.*;
import java.util.UUID;

public abstract class BaseTest {
    // Every TestNG worker has its own Playwright, Browser, Context and Page.
    private static class Session {
        Playwright playwright;
        Browser browser;
        BrowserContext context;
        Page page;
    }
    private static final ThreadLocal<Session> SESSIONS = new ThreadLocal<>();

    protected Page page() {
        return SESSIONS.get().page;
    }

    @BeforeMethod(alwaysRun = true)
    @Parameters("browser")
    public void setUp(@Optional("chromium") String browserName) {
        Session s = new Session();
        SESSIONS.set(s);
        s.playwright = Playwright.create();

        BrowserType type = switch (browserName.toLowerCase()) {
            case "chromium", "chrome" -> s.playwright.chromium();
            case "firefox" -> s.playwright.firefox();
            case "webkit" -> s.playwright.webkit();
            default -> throw new IllegalArgumentException("Unknown browser: " + browserName);
        };

        s.browser = type.launch(new BrowserType.LaunchOptions()
                .setHeadless(ConfigReader.flag("headless")));

        s.context = s.browser.newContext(new Browser.NewContextOptions()
                .setViewportSize(1440, 1000));

        s.page = s.context.newPage();
        s.page.setDefaultTimeout(ConfigReader.number("timeout") * 1000.0);
        s.page.setDefaultNavigationTimeout(60000);
        s.page.onConsoleMessage(msg ->
        System.out.println("Browser Console: " + msg.text()));

s.page.onPageError(error ->
        System.out.println("Browser Error: " + error));

s.page.onRequestFailed(request ->
        System.out.println("Failed Request: "
                + request.url() + " | " + request.failure()));

s.page.onFrameNavigated(frame -> {
    if (frame == s.page.mainFrame()) {
        System.out.println("Navigated to: " + frame.url());
    }
});
        s.page.navigate(ConfigReader.get("url"),
                new Page.NavigateOptions().setWaitUntil(WaitUntilState.DOMCONTENTLOADED));

        System.out.println("START " + browserName + " | Thread " + Thread.currentThread().getId());
    }

    @AfterMethod(alwaysRun = true)
    public void tearDown(ITestResult result) {
        Session s = SESSIONS.get();
        if (s == null) return;
        try {
            if (!result.isSuccess() && s.page != null && !s.page.isClosed()) {
                Path dir = Path.of("target", "screenshots");
                Files.createDirectories(dir);
                Path file = dir.resolve(result.getName() + "-" + UUID.randomUUID() + ".png");
                s.page.screenshot(new Page.ScreenshotOptions().setPath(file).setFullPage(true));
                System.out.println("Failure screenshot: " + file);
            }
        } catch (Exception ex) {
            System.err.println("Screenshot unavailable: " + ex.getClass().getSimpleName());
        } finally {
            try {
                if (s.context != null) s.context.close();
            } finally {
                try {
                    if (s.browser != null) s.browser.close();
                } finally {
                    try {
                        if (s.playwright != null) s.playwright.close();
                    } finally {
                        SESSIONS.remove();
                    }
                }
            }
        }
        System.out.println("END " + result.getName() + " | Status " + result.getStatus());
    }
}
