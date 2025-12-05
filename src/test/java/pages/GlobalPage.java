package pages;

import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.options.WaitForSelectorState;
import utils.ConfigDataReader;
import utils.PageUtils;
import utils.ResourceDataReader;

public class GlobalPage extends BasePage {

    private final LoginPage loginPage = new LoginPage();
    private final ResourceDataReader reader = new ResourceDataReader();

    public void visitHomepage() {
        page.navigate(ConfigDataReader.getConfig("baseUrl"));

    }

}
