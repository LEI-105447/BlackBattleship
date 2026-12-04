package iscteiul.ista.blackbattleship.us128791;

import org.openqa.selenium.By;
import org.openqa.selenium.Dimension;
import org.openqa.selenium.TimeoutException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

/**
 * Page Object da US29: sair de uma sala sem jogar e regressar à página do jogo.
 */
public class UserStory3 {

    /** Página do jogo Battleship (em inglês, como na US29). */
    public static final String GAME_URL = "https://papergames.io/en/battleship";

    private static final By DECLINE_COOKIES = By.cssSelector(".fc-cta-do-not-consent");
    private static final By PLAY_VS_ROBOT =
            By.xpath("//app-juicy-button[contains(.,'Play vs robot')]/button");
    private static final By NICKNAME_INPUT =
            By.cssSelector("mat-dialog-container input.input-xl");
    private static final By CONTINUE_BUTTON =
            By.cssSelector("mat-dialog-container button[type='submit']");
    private static final By LEAVE_ROOM = By.xpath(
            "//button[contains(translate(., 'ABCDEFGHIJKLMNOPQRSTUVWXYZ', "
                    + "'abcdefghijklmnopqrstuvwxyz'), 'abort game')]");
    private static final By CONFIRM_LEAVE = By.cssSelector(".btn-danger");

    private final WebDriver driver;
    private final WebDriverWait wait;


    public UserStory3(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    /** Abre a página do jogo e recusa os cookies, se o aviso aparecer. */
    public void open() {
        driver.get(GAME_URL);
        driver.manage().window().setSize(new Dimension(550, 693));
        pause(2500);
        try {
            new WebDriverWait(driver, Duration.ofSeconds(5))
                    .until(ExpectedConditions.elementToBeClickable(DECLINE_COOKIES))
                    .click();
            pause(1000);
        } catch (TimeoutException e) {
            // O aviso não apareceu.
        }
    }

    /** Inicia uma partida contra o robot e espera pelo botão "Abort game". */
    public void enterRoom(String nickname) {
        wait.until(ExpectedConditions.elementToBeClickable(PLAY_VS_ROBOT)).click();
        enterNicknameIfAsked(nickname);
        new WebDriverWait(driver, Duration.ofSeconds(20))
                .until(ExpectedConditions.visibilityOfElementLocated(LEAVE_ROOM));
    }

    /** Clica em "Leave room" e confirma no diálogo. */
    public void leaveRoom() {
        wait.until(ExpectedConditions.elementToBeClickable(LEAVE_ROOM)).click();
        wait.until(ExpectedConditions.elementToBeClickable(CONFIRM_LEAVE)).click();
    }

    /** Indica se o botão "Play vs robot" voltou a estar visível. */
    public boolean isOnGamePage() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(PLAY_VS_ROBOT))
                .isDisplayed();
    }

    private void enterNicknameIfAsked(String nickname) {
        WebElement input;
        try {
            input = new WebDriverWait(driver, Duration.ofSeconds(8))
                    .until(ExpectedConditions.visibilityOfElementLocated(NICKNAME_INPUT));
        } catch (TimeoutException e) {
            return; // o diálogo não apareceu
        }
        input.sendKeys(nickname);
        wait.until(ExpectedConditions.elementToBeClickable(CONTINUE_BUTTON)).click();
    }

    private void pause(long millis) {
        try {
            Thread.sleep(millis);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }
}