package stepDefs;

import io.cucumber.java.en.And;
import io.cucumber.java.en.Then;
import pages.AiModelsPage;

public class AiModelsStepdefs {
    private final AiModelsPage aiModelsPage;

    public AiModelsStepdefs() {
        aiModelsPage = new AiModelsPage();
    }

    @And("choose DeepSeek Model")
    public void chooseDeepSeekModel() {
        aiModelsPage.chooseDeepSeek();
    }

    @Then("verify that the ai model has changed")
    public void verifyThatTheAiModelHasChanged() {
        aiModelsPage.verifyChangeModel();
    }
}
