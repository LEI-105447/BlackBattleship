package iscteiul.ista.blackbattleship.us128791;

import org.openqa.selenium.By;
import org.openqa.selenium.Dimension;
import org.openqa.selenium.TimeoutException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.io.File;
import java.time.Duration;

/**
 * Page Object da US28: no fim da partida o ecrã final mostra o botão "Play again!".
 *
 * <p>Fluxo: abrir o jogo, recusar os cookies, clicar em "Play vs robot" e não jogar.
 * Passados 40 s sem jogada a partida perde-se automaticamente e surge o ecrã final.</p>
 *
 * <p>As operações incluem pequenas pausas, para o ritmo se parecer com o de um
 * utilizador humano e para dar tempo a animações e a elementos que carregam
 * depois da página.</p>
 */
public class UserStory1 {

    /** Página do jogo Battleship. */
    public static final String GAME_URL = "https://papergames.io/en/battleship";

    /** Botão "Do not consent" do aviso de cookies. */
    private static final By DECLINE_COOKIES = By.cssSelector(".fc-cta-do-not-consent");

    /** Pausa curta, entre duas ações seguidas (ms). */
    private static final long SHORT_PAUSE_MS = 1000;

    /** Pausa maior, a seguir a carregar uma página (ms). */
    private static final long LONG_PAUSE_MS = 2500;

    private static final By PLAY_VS_ROBOT = By.xpath("//app-juicy-button[contains(.,'Play vs robot')]/button");
    /** Cabeçalho do meu tabuleiro ("Your boats"). */
    private static final By MY_BOARD_HEADER = By.cssSelector(".current-player .header");
    private final WebDriver driver;
    private final WebDriverWait wait;

    /** Botão "Play vs robot" (localizador gravado no Selenium IDE). */
    @FindBy(css = ".w-100:nth-child(2) > .btn > .front")
    private WebElement playVsRobotButton;

    /** Botão "Play again!" do ecrã final. */
    @FindBy(xpath = "//button[contains(.,'Play again')]")
    private WebElement playAgainButton;
    /** Campo do nickname no diálogo "Who are you?". */
    private static final By NICKNAME_INPUT = By.cssSelector("mat-dialog-container input.input-xl");

    /** Botão "Continue" do diálogo "Who are you?". */
    private static final By CONTINUE_BUTTON = By.cssSelector("mat-dialog-container button[type='submit']");


    /**
     * Cria a Page Object.
     *
     * @param driver instância do WebDriver
     */
    public UserStory1(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        PageFactory.initElements(driver, this);
    }

    /**
     * Abre a página do jogo, ajusta a janela e recusa os cookies,
     * se o aviso aparecer.
     */
    public void open() {
        driver.get(GAME_URL);
        driver.manage().window().setSize(new Dimension(550, 693));
        pause(LONG_PAUSE_MS);
        declineCookiesIfShown();
    }

    /**
     * Clica em "Do not consent" no aviso de cookies.
     * Se o aviso não aparecer em 5 segundos, não faz nada.
     */
    public void declineCookiesIfShown() {
        try {
            new WebDriverWait(driver, Duration.ofSeconds(5))
                    .until(ExpectedConditions.elementToBeClickable(DECLINE_COOKIES))
                    .click();
            pause(SHORT_PAUSE_MS); // espera que o aviso desapareça
        } catch (TimeoutException e) {
            // O aviso de cookies não apareceu; segue normalmente.
        }
    }

    /**
     * Inicia uma partida contra o robot: espera que o botão esteja clicável,
     * faz uma pausa como um utilizador e clica.
     */

    public void startGameVsRobot(String nickname) {

        wait.until(ExpectedConditions
                        .elementToBeClickable(PLAY_VS_ROBOT))
                .click();

        System.out.println("URL depois do clique: "
                + driver.getCurrentUrl());

        System.out.println("Dialogos encontrados: "
                + driver.findElements(
                By.cssSelector("mat-dialog-container")).size());

        System.out.println("Campo nickname encontrado: "
                + driver.findElements(NICKNAME_INPUT).size());

        enterNicknameIfAsked(nickname);

        pause(3000);

        System.out.println("URL final: "
                + driver.getCurrentUrl());

        System.out.println("Cabeçalhos encontrados: "
                + driver.findElements(MY_BOARD_HEADER).size());

        System.out.println("Texto da página:");
        System.out.println(driver.findElement(By.tagName("body"))
                .getText());

        // Guardar screenshot para diagnóstico
        try {
            org.openqa.selenium.OutputType.FILE.getClass();

            File screenshot = ((org.openqa.selenium.TakesScreenshot) driver)
                    .getScreenshotAs(org.openqa.selenium.OutputType.FILE);

            java.nio.file.Files.copy(
                    screenshot.toPath(),
                    java.nio.file.Path.of("debug-battleship.png"),
                    java.nio.file.StandardCopyOption.REPLACE_EXISTING
            );

        } catch (Exception e) {
            e.printStackTrace();
        }

        wait.until(ExpectedConditions
                .visibilityOfElementLocated(MY_BOARD_HEADER));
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
        // "Continue" só fica ativo depois de o site validar o nickname
        wait.until(ExpectedConditions.elementToBeClickable(CONTINUE_BUTTON)).click();
    }

    /**
     * Espera, sem clicar em nada, que o ecrã final apareça e devolve o botão
     * "Play again!". Qualquer clique contaria como jogada e reiniciava o relógio.
     *
     * @param timeout tempo máximo de espera
     * @return o botão "Play again!" visível
     */
    public WebElement waitForPlayAgain(Duration timeout) {
        return new WebDriverWait(driver, timeout)
                .until(ExpectedConditions.visibilityOf(playAgainButton));
    }

    /**
     * Pausa a execução, como um utilizador humano a ler ou a esperar pelo ecrã.
     *
     * @param millis duração da pausa em milissegundos
     */
    private void pause(long millis) {
        try {
            Thread.sleep(millis);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }
}
