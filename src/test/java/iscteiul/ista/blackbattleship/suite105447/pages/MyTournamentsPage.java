package iscteiul.ista.blackbattleship.suite105447.pages;

import com.codeborne.selenide.SelenideElement;
import org.openqa.selenium.By;
import java.time.Duration;

import static com.codeborne.selenide.Selenide.*;
import static com.codeborne.selenide.Condition.*;

/**
 * Page Object para a consulta dos torneios do jogador.
 */
public class MyTournamentsPage {

    private final Duration timeout = Duration.ofSeconds(30);

    private final SelenideElement myTournamentsLink =
            $(By.linkText("My tournaments"));

    private final SelenideElement tournamentsHeading =
            $x("//h1[normalize-space(.)='My tournaments']");

    private final SelenideElement emptyTournamentsMessage =
            $x("//*[contains(text(),\"You don't have any tournaments yet.\")]");

    public void openPage() {
        open("https://papergames.io/en/battleship");
    }

    public void openMyTournaments() {
        myTournamentsLink.shouldBe(visible, timeout).click();
    }

    public void verifyPageHeading() {
        tournamentsHeading.shouldBe(visible, timeout)
                .shouldHave(exactText("My tournaments"));
    }

    public void verifyEmptyTournaments() {
        emptyTournamentsMessage.shouldBe(visible, timeout)
                .shouldHave(text("You don't have any tournaments yet."));
    }
}