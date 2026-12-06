package iscteiul.ista.blackbattleship.suite105447.tests;

import com.codeborne.selenide.Configuration;
import com.codeborne.selenide.logevents.SelenideLogger;
import io.qameta.allure.selenide.AllureSelenide;
import iscteiul.ista.blackbattleship.suite105447.pages.FriendsPage;
import iscteiul.ista.blackbattleship.suite105447.pages.GameBoardsPage;
import org.junit.jupiter.api.*;

import static com.codeborne.selenide.Selenide.*;

/**
 * Teste de aceitacao da US32:
 * verificacao dos dois tabuleiros de 100 casas.
 */
public class UserStory4GameBoardsTest {

    private FriendsPage friendsPage;
    private GameBoardsPage gameBoardsPage;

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

        friendsPage = page(FriendsPage.class);
        gameBoardsPage = page(GameBoardsPage.class);

        friendsPage.openPage();
        friendsPage.rejectCookies();
        friendsPage.startRobotGame();
    }

    @Test
    @DisplayName("US32 - Two game boards with 100 cells each")
    public void verifyGameBoards() {

        try {
            gameBoardsPage.verifyNumberOfBoards();
            gameBoardsPage.verifyFirstBoardCells();
            gameBoardsPage.verifySecondBoardCells();
        } finally {
            friendsPage.abortGame();
        }
    }

    @AfterEach
    public void tearDown() {
        closeWebDriver();
        SelenideLogger.removeListener("AllureSelenide");
    }
}