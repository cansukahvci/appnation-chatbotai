package stepDefs;

import io.cucumber.java.en.And;
import pages.LoginPage;

public class LoginStepdefs {
    private final LoginPage loginPage;

    public LoginStepdefs() {
        loginPage = new LoginPage();
    }

    @And("click sign up button")
    public void clickSignUpButton() {
        loginPage.signUpButton();
    }

    @And("verify continue with Google button")
    public void clickContinueWithGoogleButton(){
        loginPage.continueWithGoogleButton();
    }
}



