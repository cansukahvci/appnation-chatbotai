package pages;

import com.microsoft.playwright.Locator;
import utils.PageUtils;

import static com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat;


public class ChatPage extends BasePage {

    private final Locator newChatButton = page.locator("#model-list-model-item").getByText("GPT-5 Nano");
    private final Locator writeMessageBox = page.locator("#chat-input-textarea");
    private final Locator sendMessageButton = page.locator("#chat-input-send-button");
    private final Locator checkTheAnswer = page.locator("#8f2f5683-9df4-4a7b-a512-6864d6a8ba72");

    public void newChatButton(){
        PageUtils.clickElement(newChatButton);
    }

    public void writeMessageBox(String text) {
        writeMessageBox.click();
        writeMessageBox.fill(text);
    }

    public void sendMessageButton() {
        PageUtils.clickElement(sendMessageButton);
    }

    public void checkTheAnswer(){
        page.waitForTimeout(5000);
        assertThat(checkTheAnswer).isVisible();

    }
}

