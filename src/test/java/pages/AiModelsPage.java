package pages;

import com.microsoft.playwright.Locator;
import utils.PageUtils;

import static com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat;

public class AiModelsPage extends BasePage {

    private final Locator chooseDeepSeek = page.locator("[id='model-list-model-item']").nth(9);
    private final Locator verifyChangeModel = page.locator("#chat-breadcrumb-assistant-item >> text=DeepSeek");


    public void chooseDeepSeek(){
        PageUtils.clickElement(chooseDeepSeek);
    }

    public void verifyChangeModel(){
        assertThat(verifyChangeModel).isVisible();
        assertThat(verifyChangeModel).hasText("DeepSeek");
    }
}
