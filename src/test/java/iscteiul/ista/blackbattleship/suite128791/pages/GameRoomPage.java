package iscteiul.ista.blackbattleship.suite128791.pages;

import com.codeborne.selenide.SelenideElement;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.Rectangle;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

import javax.imageio.ImageIO;
import java.awt.image.BufferedImage;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.UncheckedIOException;
import java.time.Duration;
import java.util.List;
import java.util.OptionalInt;
import java.util.Set;
import java.util.stream.IntStream;

import static com.codeborne.selenide.Condition.visible;
import static com.codeborne.selenide.Selenide.$;
import static com.codeborne.selenide.Selenide.actions;
import static com.codeborne.selenide.Selenide.executeJavaScript;
import static com.codeborne.selenide.Selenide.page;
import static com.codeborne.selenide.Selenide.screenshot;
import static com.codeborne.selenide.Selenide.sleep;
import static com.codeborne.selenide.Selenide.webdriver;
import static com.codeborne.selenide.WebDriverConditions.urlContaining;

/** Sala de jogo: espera, sair da sala, ecrã final, disparos, prendas e armas. */
public class GameRoomPage {

    @FindBy(xpath = "//button[contains(translate(., 'ABCDEFGHIJKLMNOPQRSTUVWXYZ', "
            + "'abcdefghijklmnopqrstuvwxyz'), 'abort game')]")
    private SelenideElement leaveRoomButton;

    @FindBy(css = ".btn-danger")
    private SelenideElement confirmLeave;

    @FindBy(xpath = "//button[contains(.,'Play again')]")
    private SelenideElement playAgainButton;

    @FindBy(xpath = "//*[contains(text(),'Attack your opponent')]")
    private SelenideElement attackTitle;

    public GameRoomPage() {
        page(this); // Page Factory: inicializa os campos @FindBy
    }

    // ---- entrada e saída da sala -------------------------------------------------

    /** Espera que o URL passe a /r/&lt;id&gt;. */
    public GameRoomPage waitUntilInRoom() {
        webdriver().shouldHave(urlContaining("/r/"));
        return this;
    }

    /** Espera (até 20 s) pelo botão de sair da sala. */
    public GameRoomPage waitForLeaveButton() {
        leaveRoomButton.shouldBe(visible, Duration.ofSeconds(20));
        return this;
    }

    /** Sai da sala e confirma no diálogo. */
    public void leaveRoom() {
        leaveRoomButton.shouldBe(visible).click();
        confirmLeave.shouldBe(visible).click();
    }

    // ---- ecrã final --------------------------------------------------------------

    /** Espera, sem clicar em nada, pelo botão "Play again!". */
    public SelenideElement waitForPlayAgain(Duration timeout) {
        return playAgainButton.shouldBe(visible, timeout);
    }

    // ---- jogo --------------------------------------------------------------------

    /** Espera pela nossa vez e devolve a barra vermelha inteira. */
    public SelenideElement waitForMyTurn() {
        attackTitle.shouldBe(visible, Duration.ofSeconds(30));
        WebElement bar = executeJavaScript(
                "let e = arguments[0];"
                        + "while (e.parentElement) {"
                        + "  const r = e.parentElement.getBoundingClientRect();"
                        + "  if (r.height >= r.width * 0.4) break;"
                        + "  e = e.parentElement; }"
                        + "return e;",
                attackTitle.toWebElement());
        return $(bar);
    }

    /** Dispara numa casa (linha e coluna de 0 a 9). */
    public void shoot(int row, int column) {
        SelenideElement header = waitForMyTurn();
        Rectangle rect = header.getRect();
        double cell = rect.getWidth() / 10.0;

        int x = (int) Math.round((column + 0.5) * cell - rect.getWidth() / 2.0);
        int y = (int) Math.round(rect.getHeight() / 2.0 + (row + 0.5) * cell);

        actions().moveToElement(header.toWebElement(), x, y).click().perform();
        sleep(2500); // animação do disparo e do "?"
    }

    // ---- prendas e armas (US11) --------------------------------------------------

    /** Procura um "?" vermelho na grelha inimiga, ignorando casas já disparadas. */
    public OptionalInt findQuestionMark(Set<Integer> alreadyShot) {
        double[] grid = gridBox();
        BufferedImage screen = takeScreenshot();
        return IntStream.range(0, 100)
                .filter(index -> !alreadyShot.contains(index))
                .filter(index -> hasQuestionMark(screen, grid, index))
                .findFirst();
    }

    /** Soma os números apresentados na barra das armas. */
    public int getWeaponsTotal() {
        List<?> counters = executeJavaScript(
                "const h = arguments[0].getBoundingClientRect();"
                        + "const top = h.bottom + h.width, bottom = top + h.width * 0.25;"
                        + "return Array.from(document.querySelectorAll('body *'))"
                        + ".filter(e => e.children.length === 0 && /^\\d+$/.test(e.textContent.trim()))"
                        + ".filter(e => { const r = e.getBoundingClientRect();"
                        + "  const x = r.left + r.width / 2, y = r.top + r.height / 2;"
                        + "  return r.width > 0 && x >= h.left && x <= h.right && y >= top && y <= bottom; })"
                        + ".map(e => e.textContent.trim());",
                waitForMyTurn().toWebElement());

        if (counters.isEmpty()) {
            throw new IllegalStateException("Não foram encontrados os contadores das armas");
        }
        return counters.stream().mapToInt(c -> Integer.parseInt(c.toString())).sum();
    }

    // ---- casas marcadas (US7) ----------------------------------------------------

    /** Imagem do centro de uma casa, sem o rato por cima. */
    public BufferedImage getCellImage(int row, int column) {
        actions().moveToElement(waitForMyTurn().toWebElement()).perform(); // tira a mira
        sleep(500);

        double[] grid = gridBox();
        double cell = grid[2] / 10.0;

        return takeScreenshot().getSubimage(
                (int) (grid[0] + (column + 0.3) * cell),
                (int) (grid[1] + (row + 0.3) * cell),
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

    // ---- auxiliares --------------------------------------------------------------

    /** Esquerda, topo e largura da grelha inimiga, em píxeis do screenshot. */
    private double[] gridBox() {
        List<?> box = executeJavaScript(
                "const r = arguments[0].getBoundingClientRect();"
                        + "const s = window.devicePixelRatio;"
                        + "return [r.left * s, r.bottom * s, r.width * s];",
                waitForMyTurn().toWebElement());
        return new double[]{
                ((Number) box.get(0)).doubleValue(),
                ((Number) box.get(1)).doubleValue(),
                ((Number) box.get(2)).doubleValue()};
    }

    private BufferedImage takeScreenshot() {
        byte[] png = screenshot(OutputType.BYTES);
        try {
            return ImageIO.read(new ByteArrayInputStream(png));
        } catch (IOException e) {
            throw new UncheckedIOException(e);
        }
    }

    private boolean hasQuestionMark(BufferedImage screen, double[] grid, int index) {
        double cell = grid[2] / 10.0;
        int startX = (int) (grid[0] + (index % 10 + 0.1) * cell);
        int startY = (int) (grid[1] + (index / 10 + 0.1) * cell);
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

    private boolean isRed(int rgb) {
        int r = (rgb >> 16) & 0xFF;
        int g = (rgb >> 8) & 0xFF;
        int b = rgb & 0xFF;
        return r > 190 && g < 90 && b < 70;
    }
}
