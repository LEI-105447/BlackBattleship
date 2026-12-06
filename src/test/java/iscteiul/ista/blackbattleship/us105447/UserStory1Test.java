
package iscteiul.ista.blackbattleship.us105447;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import static org.junit.jupiter.api.Assertions.assertEquals;

/**
 * Page Test Class da User Story 19.
 * Verifica a lista de amigos e os convites pendentes.
 *
 * Gerada a partir do cenário UserStoryTest1
 * de TestSuite_105447.side.
 *
 * @author 105447
 */
public class UserStory1Test {

    private WebDriver driver;
    private UserStory1 page;

    /**
     * Abre o navegador e a página do Battleship.
     */
    @BeforeEach
    public void setUp() {
        driver = new ChromeDriver();
        driver.manage().window().maximize();

        page = new UserStory1(driver);
        page.open();
    }

    /**
     * Fecha o navegador após a execução do teste.
     */
    @AfterEach
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }

    /**
     * Verifica que um novo jogador não tem amigos
     * nem convites pendentes.
     */
    @Test
    public void shouldShowEmptyFriendsAndPendingInvitations() {

        page.startGameVsRobot();
        page.abortGame();
        page.openFriends();

        assertEquals(
                "No pending invitations.",
                page.getPendingInvitationsMessage()
        );

        assertEquals(
                "You don't have friends yet, why don't you invite someone to play with you?",
                page.getEmptyFriendsMessage()
        );
    }
}