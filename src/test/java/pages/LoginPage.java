package pages;

import com.microsoft.playwright.Locator;
import utils.PageUtils;
import static com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat;

public class LoginPage extends BasePage {

    private final Locator signUpButton = page.locator("#chat-header-signup-button").nth(1);
    private final Locator continueWithGoogleButton = page.locator("#google-sign-in-button");

    public void signUpButton() {
       page.waitForTimeout(3000);
        PageUtils.clickElement(signUpButton);
    }
    public void continueWithGoogleButton(){
        page.waitForTimeout(3000);
        assertThat(continueWithGoogleButton).isVisible();
    }
}
