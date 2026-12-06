package iscteiul.ista.blackbattleship.suite128791.pages;

import com.codeborne.selenide.SelenideElement;
import org.openqa.selenium.Dimension;
import org.openqa.selenium.support.FindBy;

import static com.codeborne.selenide.Condition.visible;
import static com.codeborne.selenide.Selenide.open;
import static com.codeborne.selenide.Selenide.page;
import static com.codeborne.selenide.Selenide.webdriver;
import static com.codeborne.selenide.WebDriverConditions.urlContaining;
import static com.codeborne.selenide.WebDriverRunner.getWebDriver;

/** Página do jogo Battleship (e a página inicial pt-br que leva até ela). */
public class BattleshipPage {

    public static final String GAME_URL = "https://papergames.io/en/battleship";
    public static final String HOME_URL_PT = "https://papergames.io/pt-br/";

    private final ConsentDialog consent = new ConsentDialog();
    private final NicknameDialog nickname = new NicknameDialog();

    @FindBy(xpath = "//app-juicy-button[contains(.,'Play vs robot')]/button")
    private SelenideElement playVsRobotButton;

    @FindBy(css = ".game-item:nth-child(1) .img-fluid")
    private SelenideElement battleshipCard;

    @FindBy(linkText = "Criar torneio")
    private SelenideElement createTournamentLink;

    public BattleshipPage() {
        page(this); // Page Factory: inicializa os campos @FindBy
    }

    /** Abre o jogo (en) com janela pequena e recusa os cookies. */
    public BattleshipPage openSmall() {
        open(GAME_URL);
        resizeSmall();
        consent.declineIfShown();
        return this;
    }

    /** Abre o jogo (en) com janela maximizada e recusa os cookies. */
    public BattleshipPage openMaximized() {
        open(GAME_URL);
        getWebDriver().manage().window().maximize();
        consent.declineIfShown();
        return this;
    }

    /** Abre a página inicial pt-br com janela pequena. */
    public BattleshipPage openPortugueseHome() {
        open(HOME_URL_PT);
        resizeSmall();
        return this;
    }

    /** Abre o cartão "Batalha Naval" da página inicial. */
    public BattleshipPage selectBattleshipCard() {
        Clicks.safely(battleshipCard);
        return this;
    }

    /** Clica em "Play vs robot", preenche o nickname se pedido e devolve a sala. */
    public GameRoomPage playVsRobot(String nick) {
        playVsRobotButton.shouldBe(visible).click();
        nickname.fillIfAsked(nick);
        return new GameRoomPage();
    }

    /** Clica em "Criar torneio" e espera pela página de criação. */
    public TournamentCreationPage openCreateTournament() {
        Clicks.safely(createTournamentLink);
        webdriver().shouldHave(urlContaining("create-tournament"));
        return new TournamentCreationPage();
    }

    /** Indica se o botão "Play vs robot" está visível (página do jogo). */
    public boolean isPlayVsRobotVisible() {
        return playVsRobotButton.shouldBe(visible).isDisplayed();
    }

    private void resizeSmall() {
        getWebDriver().manage().window().setSize(new Dimension(550, 693));
    }
}
