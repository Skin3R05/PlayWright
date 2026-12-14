import com.microsoft.playwright.Browser;
import com.microsoft.playwright.BrowserType;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.Playwright;
import org.testng.Assert;
import org.testng.annotations.Test;

public class practiceSoftwareTestingWebsiteTest {
    @Test
    public void shouldSearchForPliers() {
        try(Playwright pw = Playwright.create()) {
            Browser browser = pw.firefox().launch(new BrowserType.LaunchOptions().setHeadless(false).setSlowMo(5000));
            Page page = browser.newPage();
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
