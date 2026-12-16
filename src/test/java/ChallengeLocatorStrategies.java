import com.microsoft.playwright.Browser;
import com.microsoft.playwright.BrowserType;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.Playwright;
import com.microsoft.playwright.options.AriaRole;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import static com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat;

public class ChallengeLocatorStrategies {
    private Playwright playwright;
    private Browser browser;

    @BeforeClass
    public void setUp(){
        playwright = Playwright.create();
        browser = playwright.chromium().launch(new BrowserType.LaunchOptions()
                .setHeadless(false)
                .setSlowMo(500));
    }
    @AfterClass
    public void tearDown(){
        if (browser != null) {
            browser.close();
        }
        if (playwright != null) {
            playwright.close();
        }
    }

    @Test
    public void challengeLocatorTest(){
        try(Page page = browser.newPage()) {
            page.navigate(Constants.DEMOQA_PRACTICE_FORM_URL);
            page.getByPlaceholder("First Name").fill("Koba");
            page.locator("[id = 'userEmail']").fill("Koba@gmail.com");
            page.locator("xpath=//*[@id=\"userNumber\"]").fill("555667788");
            assertThat(page.
                    getByText("Practice Form", new Page.GetByTextOptions().setExact(true)).first())
                    .isVisible();
        }
    }
}
