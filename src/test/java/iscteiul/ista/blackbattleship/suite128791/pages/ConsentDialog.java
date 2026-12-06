package iscteiul.ista.blackbattleship.suite128791.pages;

import com.codeborne.selenide.SelenideElement;
import com.codeborne.selenide.ex.UIAssertionError;
import org.openqa.selenium.support.FindBy;

import java.time.Duration;

import static com.codeborne.selenide.Condition.visible;
import static com.codeborne.selenide.Selenide.page;

/** Aviso de cookies ("Do not consent"). */
public class ConsentDialog {

    @FindBy(css = ".fc-cta-do-not-consent")
    private SelenideElement decline;

    public ConsentDialog() {
        page(this); // Page Factory: inicializa os campos @FindBy
    }

    /** Recusa os cookies, se o aviso aparecer em 5 s. */
    public void declineIfShown() {
        try {
            decline.shouldBe(visible, Duration.ofSeconds(5)).click();
        } catch (UIAssertionError e) {
            // O aviso não apareceu.
        }
    }
}
