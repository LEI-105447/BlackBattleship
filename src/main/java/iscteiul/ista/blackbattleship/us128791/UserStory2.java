package iscteiul.ista.blackbattleship.us128791;

import org.openqa.selenium.By;
import org.openqa.selenium.Dimension;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.List;

/**
 * Page Object (padrão POM) para o cenário UserStory2 do site
 * <a href="https://papergames.io">papergames.io</a>.
 */
public class UserStory2 {

    /** Endereço da página inicial (versão pt-br), tal como gravado no Selenium IDE. */
    public static final String HOME_URL = "https://papergames.io/pt-br/";

    private static final Duration TIMEOUT = Duration.ofSeconds(10);

    private final WebDriver driver;
    private final WebDriverWait wait;

    /** Cartão do jogo "Batalha Naval" na página inicial. */
    @FindBy(css = ".game-item:nth-child(1) .img-fluid")
    private WebElement battleshipGameCard;

    /** Ligação "Criar torneio" na página do jogo. */
    @FindBy(linkText = "Criar torneio")
    private WebElement createTournamentLink;

    /** Sugestões de nome para o torneio (botões da página de criação). */
    @FindBy(css = ".tf__suggestion")
    private List<WebElement> nameSuggestions;

    public UserStory2(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, TIMEOUT);
        PageFactory.initElements(driver, this);
    }

    public void open() {
        driver.get(HOME_URL);
        driver.manage().window().setSize(new Dimension(550, 693));
    }

    public void openBattleship() {
        WebElement card = wait.until(ExpectedConditions.elementToBeClickable(battleshipGameCard));
        clickSafely(card);
    }

    public void openCreateTournament() {
        WebElement link = wait.until(ExpectedConditions.elementToBeClickable(createTournamentLink));
        clickSafely(link);
        wait.until(ExpectedConditions.urlContains("create-tournament"));
    }

    public List<WebElement> getNameSuggestions() {
        wait.until(ExpectedConditions.visibilityOfAllElementsLocatedBy(By.cssSelector(".tf__suggestion")));
        return nameSuggestions;
    }

    public String selectSuggestion(int position) {
        WebElement suggestion = wait.until(ExpectedConditions.visibilityOf(
                getNameSuggestions().get(position - 1)));
        String text = suggestion.getText();
        clickSafely(suggestion);
        return text;
    }

    public String getCurrentUrl() {
        return driver.getCurrentUrl();
    }

    /**
     * Centra o elemento no ecrã e executa o clique mesmo que exista um banner
     * de cookies ou rodapé fixo sobreposto na janela reduzida.
     */
    private void clickSafely(WebElement element) {
        JavascriptExecutor js = (JavascriptExecutor) driver;
        js.executeScript("arguments[0].scrollIntoView({block: 'center', inline: 'nearest'});", element);
        try {
            element.click();
        } catch (Exception e) {
            js.executeScript("arguments[0].click();", element);
        }
    }
}