package iscteiul.ista.blackbattleship.us128791;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.TimeoutException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import javax.imageio.ImageIO;
import java.awt.image.BufferedImage;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.UncheckedIOException;
import java.time.Duration;
import java.util.List;

/** Page Object da US7: uma casa disparada fica marcada como falha ou acerto. */
public class UserStory6 {

    public static final String GAME_URL = "https://papergames.io/en/battleship";

    private static final By DECLINE_COOKIES = By.cssSelector(".fc-cta-do-not-consent");
    private static final By PLAY_VS_ROBOT =
            By.xpath("//app-juicy-button[contains(.,'Play vs robot')]/button");
    private static final By NICKNAME_INPUT =
            By.cssSelector("mat-dialog-container input.input-xl");
    private static final By CONTINUE_BUTTON =
            By.cssSelector("mat-dialog-container button[type='submit']");
    private static final By ATTACK_TITLE =
            By.xpath("//*[contains(text(),'Attack your opponent')]");

    private final WebDriver driver;
    private final WebDriverWait wait;

    public UserStory6(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    /** Abre o jogo com a janela maximizada e recusa os cookies. */
    public void open() {
        driver.get(GAME_URL);
        driver.manage().window().maximize();
        pause(2500);
        declineCookiesIfShown();
    }

    /** Inicia uma partida contra o robot e espera pela nossa vez. */
    public void playVsRobot(String nickname) {
        wait.until(ExpectedConditions.elementToBeClickable(PLAY_VS_ROBOT)).click();
        enterNicknameIfAsked(nickname);
        waitForMyTurn();
    }

    /** Dispara numa casa (linha e coluna de 0 a 9). */
    public void shoot(int row, int column) {
        WebElement header = waitForMyTurn();
        int width = header.getRect().getWidth();
        int height = header.getRect().getHeight();
        double cell = width / 10.0;

        int x = (int) Math.round((column + 0.5) * cell - width / 2.0);
        int y = (int) Math.round(height / 2.0 + (row + 0.5) * cell);

        new Actions(driver).moveToElement(header, x, y).click().perform();
        pause(2500);
    }

    /** Imagem do centro de uma casa, sem o rato por cima. */
    public BufferedImage getCellImage(int row, int column) {
        WebElement header = waitForMyTurn();
        new Actions(driver).moveToElement(header).perform(); // tira a mira da casa
        pause(500);

        List<?> box = (List<?>) ((JavascriptExecutor) driver).executeScript(
                "const r = arguments[0].getBoundingClientRect();"
                        + "const s = window.devicePixelRatio;"
                        + "return [r.left * s, r.bottom * s, r.width * s];",
                header);
        double left = ((Number) box.get(0)).doubleValue();
        double top = ((Number) box.get(1)).doubleValue();
        double cell = ((Number) box.get(2)).doubleValue() / 10.0;

        return takeScreenshot().getSubimage(
                (int) (left + (column + 0.3) * cell),
                (int) (top + (row + 0.3) * cell),
                (int) (cell * 0.4),
                (int) (cell * 0.4));
    }

    /** Indica se duas imagens da mesma casa são visivelmente diferentes. */
    public boolean isDifferent(BufferedImage before, BufferedImage after) {
        int width = Math.min(before.getWidth(), after.getWidth());
        int height = Math.min(before.getHeight(), after.getHeight());
        int changed = 0;
        for (int x = 0; x < width; x++) {
            for (int y = 0; y < height; y++) {
                if (before.getRGB(x, y) != after.getRGB(x, y)) {
                    changed++;
                }
            }
        }
        return changed > width * height * 0.05;
    }

    private BufferedImage takeScreenshot() {
        byte[] png = ((TakesScreenshot) driver).getScreenshotAs(OutputType.BYTES);
        try {
            return ImageIO.read(new ByteArrayInputStream(png));
        } catch (IOException e) {
            throw new UncheckedIOException(e);
        }
    }

    /** Espera pela nossa vez e devolve a barra vermelha inteira. */
    private WebElement waitForMyTurn() {
        WebElement title = new WebDriverWait(driver, Duration.ofSeconds(30))
                .until(ExpectedConditions.visibilityOfElementLocated(ATTACK_TITLE));
        return (WebElement) ((JavascriptExecutor) driver).executeScript(
                "let e = arguments[0];"
                        + "while (e.parentElement) {"
                        + "  const r = e.parentElement.getBoundingClientRect();"
                        + "  if (r.height >= r.width * 0.4) break;"
                        + "  e = e.parentElement; }"
                        + "return e;",
                title);
    }

    private void declineCookiesIfShown() {
        try {
            new WebDriverWait(driver, Duration.ofSeconds(5))
                    .until(ExpectedConditions.elementToBeClickable(DECLINE_COOKIES))
                    .click();
            pause(1000);
        } catch (TimeoutException e) {
            // O aviso não apareceu.
        }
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