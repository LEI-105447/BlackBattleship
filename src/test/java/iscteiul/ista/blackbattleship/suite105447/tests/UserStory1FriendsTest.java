package iscteiul.ista.blackbattleship.suite105447.tests;

import com.codeborne.selenide.Configuration;
import com.codeborne.selenide.logevents.SelenideLogger;
import io.qameta.allure.selenide.AllureSelenide;
import iscteiul.ista.blackbattleship.suite105447.pages.FriendsPage;
import org.junit.jupiter.api.*;

import static com.codeborne.selenide.Selenide.*;

/**
 * Teste de aceitação da US19:
 * lista de amigos e convites pendentes.
 */
public class UserStory1FriendsTest {

    private FriendsPage friendsPage;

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
        friendsPage.openPage();
        friendsPage.rejectCookies();
    }

    @Test
    @DisplayName("US19 - Friends and pending invitations")
    public void verifyFriendsAndPendingInvitations() {
        friendsPage.startRobotGame();
        friendsPage.abortGame();
        friendsPage.openFriendsList();

        friendsPage.verifyPendingInvitations();
        friendsPage.verifyEmptyFriendsList();
    }

    @AfterEach
    public void tearDown() {
        closeWebDriver();
        SelenideLogger.removeListener("AllureSelenide");
    }
}