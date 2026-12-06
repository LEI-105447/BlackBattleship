package iscteiul.ista.blackbattleship.suite105447.pages;

import com.codeborne.selenide.SelenideElement;
import java.time.Duration;

import static com.codeborne.selenide.Selenide.*;
import static com.codeborne.selenide.Condition.*;

/**
 * Page Object para a seleção dos modos de torneio.
 */
public class TournamentModePage {

    private final Duration timeout = Duration.ofSeconds(30);

    private final SelenideElement cookieButton =
            $(".fc-cta-do-not-consent");

    private final SelenideElement leaderboardOption =
            $x("//*[contains(@class,'choice__label') and normalize-space(.)='Leaderboard']");

    private final SelenideElement bracketOption =
            $x("//*[contains(@class,'choice__label') and normalize-space(.)='Bracket']");

    private final SelenideElement leaderboardHeading =
            $x("//*[translate(normalize-space(.),'abcdefghijklmnopqrstuvwxyz','ABCDEFGHIJKLMNOPQRSTUVWXYZ')='BATTLESHIP · LEADERBOARD']");

    private final SelenideElement bracketHeading =
            $x("//*[translate(normalize-space(.),'abcdefghijklmnopqrstuvwxyz','ABCDEFGHIJKLMNOPQRSTUVWXYZ')='BATTLESHIP · SINGLE ELIMINATION']");

    public void openPage() {
        open("https://papergames.io/en/battleship");
    }

    public void rejectCookies() {
        try {
            cookieButton.shouldBe(visible, Duration.ofSeconds(5));
            cookieButton.click();
        } catch (AssertionError ignored) {
            // O aviso de cookies pode não aparecer.
        }
    }

    public void openTournamentCreation() {
        open("https://papergames.io/en/t/create-tournament?game=Battleships");
    }

    public void selectLeaderboard() {
        leaderboardOption.shouldBe(visible, timeout).click();
    }

    public void selectBracket() {
        bracketOption.shouldBe(visible, timeout).click();
    }

    public void verifyLeaderboard() {
        leaderboardHeading.shouldBe(visible, timeout);
    }

    public void verifyBracket() {
        bracketHeading.shouldBe(visible, timeout);
    }
}