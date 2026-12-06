package iscteiul.ista.blackbattleship.suite105447.tests;

import com.codeborne.selenide.Configuration;
import com.codeborne.selenide.logevents.SelenideLogger;
import io.qameta.allure.selenide.AllureSelenide;
import iscteiul.ista.blackbattleship.suite105447.pages.FriendsPage;
import iscteiul.ista.blackbattleship.suite105447.pages.MyTournamentsPage;
import org.junit.jupiter.api.*;

import static com.codeborne.selenide.Selenide.*;

/**
 * Teste de aceitação da US25:
 * consulta dos torneios do jogador.
 */
public class UserStory3MyTournamentsTest {

    private MyTournamentsPage tournamentsPage;

    @BeforeEach
    public void setUp() {
        Configuration.browser = "chrome";
        Configuration.browserSize = "1920x1080";
        Configuration.timeout = 30000;

        SelenideLogger.addListener(
                "AllureSelenide",
                new AllureSelenide()
                        .screenshots(true)
                        .savePageSource(true)
        );

        FriendsPage friendsPage = page(FriendsPage.class);

        friendsPage.openPage();
        friendsPage.rejectCookies();
        friendsPage.startRobotGame();
        friendsPage.abortGame();

        tournamentsPage = page(MyTournamentsPage.class);
        tournamentsPage.openPage();
    }

    @Test
    @DisplayName("US25 - My tournaments")
    public void verifyMyTournaments() {
        tournamentsPage.openMyTournaments();
        tournamentsPage.verifyPageHeading();
        tournamentsPage.verifyEmptyTournaments();
    }

    @AfterEach
    public void tearDown() {
        closeWebDriver();
        SelenideLogger.removeListener("AllureSelenide");
    }
}