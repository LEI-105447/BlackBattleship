package iscteiul.ista.blackbattleship.us128791;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Rectangle;
import org.openqa.selenium.TimeoutException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.List;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;

import javax.imageio.ImageIO;
import java.awt.image.BufferedImage;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.UncheckedIOException;
import java.util.OptionalInt;
import java.util.Set;
import java.util.stream.IntStream;

/** Page Object da US11: apanhar uma prenda acrescenta uma arma ao jogador. */
public class UserStory5 {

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

    public UserStory5(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    /** Abre o jogo com a janela maximizada e recusa os cookies. */
    public void open() {
        driver.get(GAME_URL);
        driver.manage().window().maximize();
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

    /** Inicia uma partida contra o robot e espera pela nossa vez. */
    public void playVsRobot(String nickname) {
        wait.until(ExpectedConditions.elementToBeClickable(PLAY_VS_ROBOT)).click();
        enterNicknameIfAsked(nickname);
        waitForMyTurn();
    }

    /** Dispara numa casa (linha e coluna de 0 a 9). */
    public void shoot(int row, int column) {
        WebElement header = waitForMyTurn();
        Rectangle rect = header.getRect();
        double cell = rect.getWidth() / 10.0;

        // O deslocamento é medido a partir do centro do cabeçalho.
        int x = (int) Math.round((column + 0.5) * cell - rect.getWidth() / 2.0);
        int y = (int) Math.round(rect.getHeight() / 2.0 + (row + 0.5) * cell);

        new Actions(driver).moveToElement(header, x, y).click().perform();
        pause(2500); // animação do disparo e do "?"
    }

    /**
     * Procura um "?" vermelho na grelha inimiga, ignorando as casas já disparadas.
     *
     * @return índice da casa (linha * 10 + coluna), se houver um "?"
     */
    public OptionalInt findQuestionMark(Set<Integer> alreadyShot) {
        Rectangle grid = getGridArea();
        BufferedImage screen = takeScreenshot();

        return IntStream.range(0, 100)
                .filter(index -> !alreadyShot.contains(index))
                .filter(index -> hasQuestionMark(screen, grid, index))
                .findFirst();
    }

    /** Área da grelha, em píxeis do screenshot. */
    private Rectangle getGridArea() {
        WebElement header = waitForMyTurn();
        List<?> box = (List<?>) ((JavascriptExecutor) driver).executeScript(
                "const r = arguments[0].getBoundingClientRect();"
                        + "const s = window.devicePixelRatio;"
                        + "return [r.left * s, r.bottom * s, r.width * s];",
                header);

        int left = ((Number) box.get(0)).intValue();
        int top = ((Number) box.get(1)).intValue();
        int side = ((Number) box.get(2)).intValue();
        return new Rectangle(left, top, side, side); // x, y, altura, largura
    }

    /** Tira um screenshot da página. */
    private BufferedImage takeScreenshot() {
        byte[] png = ((TakesScreenshot) driver).getScreenshotAs(OutputType.BYTES);
        try {
            return ImageIO.read(new ByteArrayInputStream(png));
        } catch (IOException e) {
            throw new UncheckedIOException(e);
        }
    }

    /** Indica se a casa tem vermelho suficiente para ser um "?". */
    private boolean hasQuestionMark(BufferedImage screen, Rectangle grid, int index) {
        double cell = grid.getWidth() / 10.0;
        int startX = (int) (grid.getX() + (index % 10 + 0.1) * cell);
        int startY = (int) (grid.getY() + (index / 10 + 0.1) * cell);
        int size = (int) (cell * 0.8);

        int red = 0;
        for (int x = startX; x < Math.min(startX + size, screen.getWidth()); x++) {
            for (int y = startY; y < Math.min(startY + size, screen.getHeight()); y++) {
                if (isRed(screen.getRGB(x, y))) {
                    red++;
                }
            }
        }
        return red > size * size * 0.06;
    }

    /** Indica se um píxel tem o vermelho do "?". */
    private boolean isRed(int rgb) {
        int r = (rgb >> 16) & 0xFF;
        int g = (rgb >> 8) & 0xFF;
        int b = rgb & 0xFF;
        return r > 190 && g < 90 && b < 70;
    }
    /** Soma os números apresentados na barra das armas. */
    public int getWeaponsTotal() {
        WebElement header = waitForMyTurn();
        List<?> counters = (List<?>) ((JavascriptExecutor) driver).executeScript(
                "const h = arguments[0].getBoundingClientRect();"
                        + "const top = h.bottom + h.width, bottom = top + h.width * 0.25;"
                        + "return Array.from(document.querySelectorAll('body *'))"
                        + ".filter(e => e.children.length === 0 && /^\\d+$/.test(e.textContent.trim()))"
                        + ".filter(e => { const r = e.getBoundingClientRect();"
                        + "  const x = r.left + r.width / 2, y = r.top + r.height / 2;"
                        + "  return r.width > 0 && x >= h.left && x <= h.right && y >= top && y <= bottom; })"
                        + ".map(e => e.textContent.trim());",
                header);

        if (counters.isEmpty()) {
            throw new IllegalStateException("Não foram encontrados os contadores das armas");
        }
        return counters.stream().mapToInt(c -> Integer.parseInt(c.toString())).sum();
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