package iscteiul.ista.blackbattleship.suite128791.pages;

import com.codeborne.selenide.SelenideElement;
import com.codeborne.selenide.ex.UIAssertionError;
import org.openqa.selenium.support.FindBy;

import java.time.Duration;

import static com.codeborne.selenide.Condition.enabled;
import static com.codeborne.selenide.Condition.visible;
import static com.codeborne.selenide.Selenide.page;

/** Diálogo "Who are you?", onde se escreve o nickname. */
public class NicknameDialog {

    @FindBy(css = "mat-dialog-container input.input-xl")
    private SelenideElement input;

    @FindBy(css = "mat-dialog-container button[type='submit']")
    private SelenideElement continueButton;

    public NicknameDialog() {
        page(this);
    }

    /** Escreve o nickname, se o diálogo aparecer em 8 s. */
    public void fillIfAsked(String nickname) {
        try {
            input.shouldBe(visible, Duration.ofSeconds(8));
        } catch (UIAssertionError e) {
            return; // o diálogo não apareceu
        }
        input.sendKeys(nickname);
        continueButton.shouldBe(visible, enabled).click();
    }
}
