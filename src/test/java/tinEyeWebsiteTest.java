import com.microsoft.playwright.Browser;
import com.microsoft.playwright.BrowserType;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.Playwright;
import org.testng.Assert;

public class tinEyeWebsiteTest {
    public static void main(String[] args) {
        try(Playwright pw = Playwright.create()) {
            Browser browser = pw.firefox().launch(
                    new BrowserType.LaunchOptions().setHeadless(false).setSlowMo(1000));
            Page page = browser.newPage();
            page.navigate("https://tineye.com");
            String title = page.title();
            if(!"TinEye Reverse Image Search".equals(title)){
                throw new AssertionError("Unexpected page title: " + title);
            }
            String h1 = page.locator("h1").innerText();
            if(!"Reverse Image Search".equals(h1)){
                throw new AssertionError("Unexpected page head: " + h1);
            }

            String firstUrl = page.url();
            page.navigate("https://google.com");
            String secondUrl = page.url();

            Assert.assertEquals(page.url(), secondUrl);
            page.goBack();
            Assert.assertEquals(page.url(), firstUrl);
            page.goForward();
            Assert.assertEquals(page.url(), secondUrl);

            System.out.println("TEST PASSED");
            page.close();
            browser.close();
        }
    }
}
