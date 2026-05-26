import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.List;

public class ReadVueDynamicContentTool {

    private static final String TARGET_URL = "http://itouch.cycu.edu.tw/test/vue";

    public static void main(String[] args) {
        ChromeOptions options = new ChromeOptions();

//        // 如果在伺服器或 Docker 環境執行，建議使用 headless
//        options.addArguments("--headless=new");
//        options.addArguments("--no-sandbox");
//        options.addArguments("--disable-dev-shm-usage");
//        options.addArguments("--disable-gpu");
//        options.addArguments("--window-size=1280,800");

        WebDriver driver = new ChromeDriver(options);

        try {
            driver.get(TARGET_URL);

            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));

            // 等待 status 的 data-loaded="true"，代表 fetch(data.json) 完成
            wait.until(ExpectedConditions.attributeToBe(
                    By.id("status"),
                    "data-loaded",
                    "true"
            ));

            String title = driver.findElement(By.id("page-title")).getText();
            String status = driver.findElement(By.id("status")).getText();

            System.out.println("頁面標題: " + title);
            System.out.println("載入狀態: " + status);
            System.out.println();

            List<WebElement> rows = driver.findElements(By.cssSelector("#score-body tr"));

            System.out.println("讀取到 " + rows.size() + " 筆資料:");
            System.out.println("----------------------------------------");

            for (WebElement row : rows) {
                String id = row.findElement(By.cssSelector(".col-id")).getText();
                String name = row.findElement(By.cssSelector(".col-name")).getText();
                String subject = row.findElement(By.cssSelector(".col-subject")).getText();
                String score = row.findElement(By.cssSelector(".col-score")).getText();

                System.out.printf(
                        "編號: %s, 姓名: %s, 科目: %s, 成績: %s%n",
                        id,
                        name,
                        subject,
                        score
                );
            }

        } finally {
            driver.quit();
        }
    }
}