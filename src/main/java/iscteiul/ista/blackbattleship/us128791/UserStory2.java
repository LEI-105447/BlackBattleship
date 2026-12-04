package iscteiul.ista.blackbattleship.us128791;

import org.openqa.selenium.By;
import org.openqa.selenium.Dimension;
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
 *
 * <p>Cenário: a partir da página inicial, abrir o jogo "Batalha Naval",
 * abrir "Criar torneio" e interagir com as sugestões de nome do torneio.</p>
 *
 * <p>Esta classe concentra todos os localizadores CSS/XPath e as operações
 * sobre a página. As asserções ficam na classe de testes
 * {@code UserStory2Test}.</p>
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

    /**
     * Cria a Page Object e inicializa os elementos anotados com {@code @FindBy}.
     *
     * @param driver instância do WebDriver já criada pelo teste
     */
    public UserStory2(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, TIMEOUT);
        PageFactory.initElements(driver, this);
    }

    /**
     * Abre a página inicial do site e define a dimensão da janela
     * (equivalente aos comandos {@code open} e {@code setWindowSize} gravados).
     */
    public void open() {
        driver.get(HOME_URL);
        driver.manage().window().setSize(new Dimension(550, 693));
    }

    /**
     * Abre a página do jogo "Batalha Naval" a partir da página inicial.
     */
    public void openBattleship() {
        wait.until(ExpectedConditions.elementToBeClickable(battleshipGameCard)).click();
    }

    /**
     * Clica em "Criar torneio" e espera que a página de criação carregue.
     */
    public void openCreateTournament() {
        wait.until(ExpectedConditions.elementToBeClickable(createTournamentLink)).click();
        wait.until(ExpectedConditions.urlContains("create-tournament"));
    }

    /**
     * Devolve as sugestões de nome do torneio, depois de estas estarem visíveis.
     *
     * @return lista de elementos de sugestão (nunca vazia se a espera tiver sucesso)
     */
    public List<WebElement> getNameSuggestions() {
        wait.until(ExpectedConditions.visibilityOfAllElementsLocatedBy(By.cssSelector(".tf__suggestion")));
        return nameSuggestions;
    }

    /**
     * Escolhe uma sugestão de nome para o torneio.
     *
     * @param position posição da sugestão, começando em 1
     * @return o texto da sugestão escolhida
     */
    public String selectSuggestion(int position) {
        WebElement suggestion = wait.until(ExpectedConditions.elementToBeClickable(
                getNameSuggestions().get(position - 1)));
        String text = suggestion.getText();
        suggestion.click();
        return text;
    }

    /**
     * Devolve o URL atual do browser.
     *
     * @return URL atual
     */
    public String getCurrentUrl() {
        return driver.getCurrentUrl();
    }
}
