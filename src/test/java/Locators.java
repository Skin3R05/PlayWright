import com.microsoft.playwright.*;
import com.microsoft.playwright.options.AriaRole;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import static com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat;

public class Locators {
    private Playwright playwright;
    private Browser browser;

    @BeforeClass
    public void setup() {
        playwright = Playwright.create();
        browser = playwright.chromium().launch(
                new BrowserType.LaunchOptions()
                        .setHeadless(false)
                        .setSlowMo(2000)
        );
    }

    @AfterClass
    public void teardown() {
        if (browser != null) {
            browser.close();
        }
        if (playwright != null) {
            playwright.close();
        }

    }

    @Test
    public void searchForHammerBySearchFieldTest() {
        try(Page page = browser.newPage()) {
            page.navigate(Constants.PRACTICE_SOFTWARE_TESTING_URL);
            page.getByPlaceholder("Search").fill("Hammer");
            page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName("Search")).click();
        }
    }

    @Test
    public void searchForHummerByCategoryTest() {
        try(Page page = browser.newPage()) {
            page.navigate(Constants.PRACTICE_SOFTWARE_TESTING_URL);
            page.getByRole(AriaRole.CHECKBOX, new Page.GetByRoleOptions().setName("Hammer")).click();
        }
    }

    @Test
    public void isTextVisibleTest() {
        try(Page page = browser.newPage()) {
            page.navigate(Constants.PRACTICE_SOFTWARE_TESTING_URL);
            assertThat(page.getByText("Practice Black Box Testing & Bug Hunting", new Page.GetByTextOptions().setExact(true))).isVisible();
            }
    }

    @Test
    public void openCardTest() {
        try(Page page = browser.newPage()) {
            page.navigate(Constants.PRACTICE_SOFTWARE_TESTING_URL);
            page.getByRole(AriaRole.HEADING, new Page.GetByRoleOptions().setName("Bolt Cutters")).click();
        }
    }

    @Test
    public void openCardByFilteringTest() {
        try(Page page = browser.newPage()) {
            page.navigate(Constants.PRACTICE_SOFTWARE_TESTING_URL);
            page.getByRole(AriaRole.HEADING)
                    .filter(new Locator.FilterOptions().setHasText("Bolt Cutters"))
                    .click();
        }
    }
}
