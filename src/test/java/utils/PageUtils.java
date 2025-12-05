package utils;

import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.assertions.PlaywrightAssertions;


public class PageUtils {


    public static void clickElement(Locator locator) {
        locator.click();
    }

}
