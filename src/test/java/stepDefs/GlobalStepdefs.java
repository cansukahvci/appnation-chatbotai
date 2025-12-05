package stepDefs;

import io.cucumber.java.en.Given;
import pages.GlobalPage;

public class GlobalStepdefs {
    private final GlobalPage globalPage;

    public GlobalStepdefs() {
        globalPage = new GlobalPage();
    }

    @Given("visit homepage")
    public void visitHomepage() {
        globalPage.visitHomepage();
    }
}
