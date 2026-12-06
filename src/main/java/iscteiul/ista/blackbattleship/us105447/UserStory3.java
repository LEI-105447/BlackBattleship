
package iscteiul.ista.blackbattleship.us105447;

import org.openqa.selenium.By;
import org.openqa.selenium.TimeoutException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

/**
 * Page Object Class da User Story 25.
 * Permite aceder à página dos torneios do jogador.
 *
 * Gerada a partir do cenário UserStoryTest3
 * de TestSuite_105447.side.
 *
 * @author 105447
 */
public class UserStory3 {

    public static final String URL =
            "https://papergames.io/en/battleship";

    private static final By DECLINE_COOKIES =
            By.cssSelector(".fc-cta-do-not-consent");

    private static final By MY_TOURNAMENTS =
            By.linkText("My tournaments");

    private static final By PAGE_TITLE =
            By.xpath("//h1[normalize-space(.)='My tournaments']");

    private static final By EMPTY_TOURNAMENTS =
            By.xpath("//*[contains(text(),\"You don't have any tournaments yet.\")]");

    private final WebDriver driver;
    private final WebDriverWait wait;

    /**
     * @param driver WebDriver em utilização
     */
    public UserStory3(WebDriver driver) {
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
     * Acede à página dos torneios através do menu lateral.
     */
    public void openMyTournaments() {
        wait.until(
                ExpectedConditions.elementToBeClickable(MY_TOURNAMENTS)
        ).click();
    }

    /**
     * @return título da página dos torneios
     */
    public String getPageTitle() {
        return wait.until(
                ExpectedConditions.visibilityOfElementLocated(PAGE_TITLE)
        ).getText().trim();
    }

    /**
     * @return mensagem apresentada quando não existem torneios
     */
    public String getEmptyTournamentsMessage() {
        return wait.until(
                ExpectedConditions.visibilityOfElementLocated(EMPTY_TOURNAMENTS)
        ).getText().trim();
    }
}
