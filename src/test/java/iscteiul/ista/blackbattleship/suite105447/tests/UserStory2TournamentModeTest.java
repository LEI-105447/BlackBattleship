package iscteiul.ista.blackbattleship.suite105447.tests;

import com.codeborne.selenide.Configuration;
import com.codeborne.selenide.logevents.SelenideLogger;
import io.qameta.allure.selenide.AllureSelenide;
import iscteiul.ista.blackbattleship.suite105447.pages.TournamentModePage;
import org.junit.jupiter.api.*;

import static com.codeborne.selenide.Selenide.*;

/**
 * Teste de aceitação da US22:
 * seleção dos modos de torneio.
 */
public class UserStory2TournamentModeTest {

    private TournamentModePage tournamentPage;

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

        tournamentPage = page(TournamentModePage.class);
        tournamentPage.openPage();
        tournamentPage.rejectCookies();
        tournamentPage.openTournamentCreation();
    }

    @Test
    @DisplayName("US22 - Tournament mode selection")
    public void verifyTournamentModes() {

        tournamentPage.selectLeaderboard();
        tournamentPage.verifyLeaderboard();

        tournamentPage.selectBracket();
        tournamentPage.verifyBracket();

        tournamentPage.selectLeaderboard();
        tournamentPage.verifyLeaderboard();
    }

    @AfterEach
    public void tearDown() {
        closeWebDriver();
        SelenideLogger.removeListener("AllureSelenide");
    }
}