
package iscteiul.ista.blackbattleship.us105447;

import org.openqa.selenium.By;
import org.openqa.selenium.TimeoutException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

/**
 * Page Object Class da User Story 22.
 * Permite alternar entre os modos de torneio
 * Leaderboard e Bracket.
 *
 * Gerada a partir do cenário UserStoryTest2
 * de TestSuite_105447.side.
 *
 * @author 105447
 */
public class UserStory2 {

    public static final String URL =
            "https://papergames.io/en/battleship";

    private static final String TOURNAMENT_URL =
            "https://papergames.io/en/t/create-tournament?game=Battleships";

    private static final By DECLINE_COOKIES =
            By.cssSelector(".fc-cta-do-not-consent");

    private static final By BRACKET_OPTION =
            By.xpath("//*[contains(@class,'choice__label') and normalize-space(.)='Bracket']");

    private static final By LEADERBOARD_OPTION =
            By.xpath("//*[contains(@class,'choice__label') and normalize-space(.)='Leaderboard']");

    private static final By LEADERBOARD_TITLE =
            By.xpath("//*[translate(normalize-space(.),'abcdefghijklmnopqrstuvwxyz','ABCDEFGHIJKLMNOPQRSTUVWXYZ')='BATTLESHIP · LEADERBOARD']");

    private static final By BRACKET_TITLE =
            By.xpath("//*[translate(normalize-space(.),'abcdefghijklmnopqrstuvwxyz','ABCDEFGHIJKLMNOPQRSTUVWXYZ')='BATTLESHIP · SINGLE ELIMINATION']");

    private final WebDriver driver;
    private final WebDriverWait wait;

    /**
     * @param driver WebDriver em utilização
     */
    public UserStory2(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(30));
    }

    /**
     * Abre a página inicial do Battleship.
     */
    public void open() {
        driver.get(URL);
        declineCookiesIfShown();
    }

    /**
     * Recusa os cookies caso o aviso seja apresentado.
     */
    public void declineCookiesIfShown() {
        try {
            new WebDriverWait(driver, Duration.ofSeconds(5))
                    .until(ExpectedConditions.elementToBeClickable(DECLINE_COOKIES))
                    .click();
        } catch (TimeoutException e) {
            // O aviso de cookies não foi apresentado.
        }
    }

    /**
     * Abre a página de criação de torneios.
     */
    public void openTournamentCreation() {
        driver.get(TOURNAMENT_URL);
    }

    /**
     * Seleciona o modo Bracket.
     */
    public void selectBracket() {
        wait.until(
                ExpectedConditions.elementToBeClickable(BRACKET_OPTION)
        ).click();
    }

    /**
     * Seleciona o modo Leaderboard.
     */
    public void selectLeaderboard() {
        wait.until(
                ExpectedConditions.elementToBeClickable(LEADERBOARD_OPTION)
        ).click();
    }

    /**
     * @return título apresentado no modo Leaderboard
     */
    public String getLeaderboardTitle() {
        return wait.until(
                ExpectedConditions.visibilityOfElementLocated(LEADERBOARD_TITLE)
        ).getText().trim();
    }

    /**
     * @return título apresentado no modo Bracket
     */
    public String getBracketTitle() {
        return wait.until(
                ExpectedConditions.visibilityOfElementLocated(BRACKET_TITLE)
        ).getText().trim();
    }
}
