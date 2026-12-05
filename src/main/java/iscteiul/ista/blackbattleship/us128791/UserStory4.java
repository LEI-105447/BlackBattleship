package iscteiul.ista.blackbattleship.us128791;

import org.openqa.selenium.Dimension;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

/**
 * Page Object da US20: abrir "Create tournament" a partir da página do jogo.
 */
public class UserStory4 {

    /** Página inicial (pt-br), tal como gravada. */
    public static final String HOME_URL = "https://papergames.io/pt-br/";

    private final WebDriver driver;
    private final WebDriverWait wait;

    /** Cartão do jogo "Batalha Naval". */
    @FindBy(css = ".game-item:nth-child(1) .img-fluid")
    private WebElement battleshipGameCard;

    /** Botão/ligação "Create tournament" (localizador gravado). */
    @FindBy(css = ".position-relative > .front")
    private WebElement createTournamentButton;

    /**
     * Cria a Page Object.
     *
     * @param driver instância do WebDriver
     */
    public UserStory4(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        PageFactory.initElements(driver, this);
    }

    /** Abre a página inicial e ajusta a janela. */
    public void open() {
        driver.get(HOME_URL);
        driver.manage().window().setSize(new Dimension(550, 693));
    }

    /** Abre a página do jogo Batalha Naval. */
    public void openBattleship() {
        wait.until(ExpectedConditions.elementToBeClickable(battleshipGameCard)).click();
    }

    /** Clica em "Create tournament" e espera que a página de criação abra. */
    public void openCreateTournament() {
        wait.until(ExpectedConditions.elementToBeClickable(createTournamentButton)).click();
        wait.until(ExpectedConditions.urlContains("create-tournament"));
    }

    /**
     * Devolve o URL atual.
     *
     * @return URL atual do browser
     */
    public String getCurrentUrl() {
        return driver.getCurrentUrl();
    }

    /**
     * Devolve o título atual da página.
     *
     * @return título da página
     */
    public String getTitle() {
        return driver.getTitle();
    }
}
