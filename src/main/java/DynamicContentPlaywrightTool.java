import com.microsoft.playwright.Browser;
import com.microsoft.playwright.BrowserType;
import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.Playwright;


private static final String TARGET_URL = "http://itouch.cycu.edu.tw/test/vue";

void main() {
    try (Playwright playwright = Playwright.create()) {
        Browser browser = playwright.chromium().launch(new BrowserType.LaunchOptions()
                .setChannel("msedge")
                //.setHeadless(true)
               // .setArgs(java.util.List.of("--no-sandbox", "--disable-dev-shm-usage", "--disable-gpu"))
        );

        Page page = browser.newPage();
        page.setViewportSize(1280, 800);
        page.navigate(TARGET_URL);

        // Wait until async fetch completes and page marks status as loaded.
        page.waitForSelector("#status[data-loaded='true']", new Page.WaitForSelectorOptions().setTimeout(15_000));

        String title = page.locator("#page-title").innerText();
        String status = page.locator("#status").innerText();

        System.out.println("Page title: " + title);
        System.out.println("Load status: " + status);
        System.out.println();

        Locator rows = page.locator("#score-body tr");
        int rowCount = rows.count();

        System.out.println("Read " + rowCount + " rows:");
        System.out.println("----------------------------------------");

        for (int i = 0; i < rowCount; i++) {
            Locator row = rows.nth(i);
            String id = row.locator(".col-id").innerText();
            String name = row.locator(".col-name").innerText();
            String subject = row.locator(".col-subject").innerText();
            String score = row.locator(".col-score").innerText();

            System.out.printf(
                    "id: %s, name: %s, subject: %s, score: %s%n",
                    id,
                    name,
                    subject,
                    score
            );
        }

        browser.close();
    }
}