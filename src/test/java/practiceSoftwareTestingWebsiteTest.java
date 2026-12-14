import com.microsoft.playwright.*;
import org.testng.Assert;
import org.testng.annotations.Test;

import java.util.List;

public class practiceSoftwareTestingWebsiteTest {
    @Test
    public void shouldSearchForPliers() {
        try(Playwright pw = Playwright.create()) {
            BrowserType.LaunchOptions options = new BrowserType.LaunchOptions()
                    .setHeadless(false)
                    .setSlowMo(200)
                    .setArgs(List.of("--window-size=1280,800"));

            Browser browser = pw.chromium().launch(options);
            BrowserContext context = browser.newContext(
                    new Browser.NewContextOptions().setViewportSize(null)
            );
            Page page = context.newPage();
            try {
                page.navigate("https://www.practicesoftwaretesting.com");
                page.locator("[placeholder=Search]").fill("Pliers");
                page.locator("button:has-text('Search')").click();

                int results = page.locator(".card-title").count();
                Assert.assertTrue(results > 1);
            } finally {
                browser.close();
            }
        }
    }
}
