package pages;

import com.microsoft.playwright.*;
import java.util.*;
import utilities.ConfigReader;

import static com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat;

public final class Toast {

    private Toast() {}

    private static final String ALERT =
            "[role='alert']:visible, " +
            "[id^='notistack-snackbar']:visible, " +
            ".SnackbarContent-root:visible, " +
            ".notistack-MuiContent:visible, " +
            ".MuiSnackbarContent-message:visible";

    public static String normalize(String text) {

        return text.trim()
                .replaceAll("\\s+", " ")
                .replaceAll("[.!]$", "")
                .toLowerCase(Locale.ROOT);
    }

    public static void waitForPreviousMessages(Page page) {

        assertThat(page.locator(ALERT)).hasCount(
                0,
                new com.microsoft.playwright.assertions
                        .LocatorAssertions.HasCountOptions()
                        .setTimeout(15000));

    }

    public static String waitForMessage(
            Page page, String expected) {

        Set<String> observed = new LinkedHashSet<>();

        long deadline = System.nanoTime()
                + ConfigReader.number("toastTimeout")
                * 1_000_000_000L;

        System.out.println("Waiting for toast: " + expected);

        while (System.nanoTime() < deadline) {

            for (String raw :
                    page.locator(ALERT).allInnerTexts()) {

                String msg = raw.trim();

                if (!msg.isEmpty() && observed.add(msg)) {

                    System.out.println(
                            "Observed notification: " + msg);
                }

                if (normalize(msg).equals(normalize(expected))) {

                    return msg;
                }
            }

            page.waitForTimeout(100);
        }

        throw new AssertionError(
                "Expected toast: " + expected
                + " | Observed: " + observed);
    }
}