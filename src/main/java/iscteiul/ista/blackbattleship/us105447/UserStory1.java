
package iscteiul.ista.blackbattleship.us105447;

import org.openqa.selenium.By;
import org.openqa.selenium.TimeoutException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

/**
 * Page Object Class da User Story 19.
 * Permite consultar a lista de amigos e os convites pendentes.
 *
 * Gerada a partir do cenário UserStoryTest1
 * de TestSuite_105447.side.
 *
 * @author 105447
 */
public class UserStory1 {

    public static final String URL =
            "https://papergames.io/en/battleship";

    private static final By DECLINE_COOKIES =
            By.cssSelector(".fc-cta-do-not-consent");

    private static final By ROBOT_BUTTON =
            By.cssSelector(".w-100:nth-child(2) > .btn .flex-grow-1");

    private static final By NICKNAME =
            By.cssSelector("mat-dialog-container input.input-xl");

    private static final By CONTINUE =
            By.xpath("//button[contains(.,'Continue')]");

    private static final By BOARDS =
            By.cssSelector("table.table-board");

    private static final By ABORT_GAME =
            By.xpath("//button[contains(.,'Abort game')]");

    private static final By CONFIRM_ABORT =
            By.cssSelector(".btn-danger");

    private static final By FRIENDS_LINK =
            By.xpath("//a[contains(@href,'/friends')]");

    private static final By NO_INVITATIONS =
            By.xpath("//*[normalize-space(text())='No pending invitations.']");

    private static final By NO_FRIENDS =
            By.xpath("//*[contains(text(),\"You don't have friends yet\")]");

    private final WebDriver driver;
    private final WebDriverWait wait;

    /**
     * @param driver WebDriver em utilização
     */
    public UserStory1(WebDriver driver) {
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
     * Inicia uma partida contra o robot e introduz
     * o nickname caso seja necessário.
     */
    public void startGameVsRobot() {
        wait.until(ExpectedConditions.elementToBeClickable(ROBOT_BUTTON))
                .click();

        wait.until(ExpectedConditions.or(
                ExpectedConditions.visibilityOfElementLocated(NICKNAME),
                ExpectedConditions.visibilityOfElementLocated(BOARDS)
        ));

        for (WebElement input : driver.findElements(NICKNAME)) {
            if (input.isDisplayed()) {
                input.clear();
                input.sendKeys("Player105447");

                wait.until(ExpectedConditions.elementToBeClickable(CONTINUE))
                        .click();
                break;
            }
        }

        wait.until(ExpectedConditions.numberOfElementsToBe(BOARDS, 2));
    }

    /**
     * Termina a partida e confirma a ação.
     */
    public void abortGame() {
        wait.until(ExpectedConditions.elementToBeClickable(ABORT_GAME))
                .click();

        wait.until(ExpectedConditions.elementToBeClickable(CONFIRM_ABORT))
                .click();
    }

    /**
     * Abre a lista de amigos através do menu.
     */
    public void openFriends() {
        wait.until(ExpectedConditions.elementToBeClickable(FRIENDS_LINK))
                .click();
    }

    /**
     * @return mensagem apresentada quando não existem convites pendentes
     */
    public String getPendingInvitationsMessage() {
        return wait.until(
                ExpectedConditions.visibilityOfElementLocated(NO_INVITATIONS)
        ).getText().trim();
    }

    /**
     * @return mensagem apresentada quando a lista de amigos está vazia
     */
    public String getEmptyFriendsMessage() {
        return wait.until(
                ExpectedConditions.visibilityOfElementLocated(NO_FRIENDS)
        ).getText().trim();
    }
}
