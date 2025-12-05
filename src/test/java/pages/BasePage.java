package pages;

import com.microsoft.playwright.Page;
import com.microsoft.playwright.assertions.PlaywrightAssertions;
import stepDefs.Hooks;
import utils.ConfigDataReader;
import utils.Driver;

public abstract class BasePage {
    protected Page page;

    public BasePage() {
        this.page = Driver.get();
        this.page.setDefaultTimeout(Double.parseDouble(ConfigDataReader.getConfig("default_timeout")) * 1000);
        PlaywrightAssertions.setDefaultAssertionTimeout(Double.parseDouble(ConfigDataReader.getConfig("default_assertion_timeout")) * 1000);
    }
}
