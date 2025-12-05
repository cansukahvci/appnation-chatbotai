package stepDefs;

import io.cucumber.java.en.And;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import pages.ChatPage;

public class ChatStepdefs {

    private final ChatPage chatPage;
    public ChatStepdefs() {
        chatPage = new ChatPage();
    }

    @When("select ai models")
    public void newChatButton(){
        chatPage.newChatButton();
    }

    @And("write message box with {string}")
    public void writeMessageBoxWith(String message) {
        chatPage.writeMessageBox(message);
    }

    @And("send message")
    public void sendMessage() {
        chatPage.sendMessageButton();
    }

    @Then("check the answer")
    public void checkTheAnswer() {
        chatPage.checkTheAnswer();
    }
}
