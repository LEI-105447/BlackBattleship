
package iscteiul.ista.blackbattleship.us105447;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import static org.junit.jupiter.api.Assertions.assertEquals;

/**
 * Page Test Class da User Story 22.
 * Verifica a alternância entre os modos de torneio
 * Leaderboard e Bracket.
 *
 * Gerada a partir do cenário UserStoryTest2
 * de TestSuite_105447.side.
 *
 * @author 105447
 */
public class UserStory2Test {

    private WebDriver driver;
    private UserStory2 page;

    /**
     * Abre o navegador e a página do Battleship.
     */
    @BeforeEach
    public void setUp() {
        driver = new ChromeDriver();
        driver.manage().window().maximize();

        page = new UserStory2(driver);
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
     * Verifica o modo inicial do torneio e a
     * alternância entre Bracket e Leaderboard.
     */
    @Test
    public void shouldSwitchBetweenTournamentModes() {

        page.openTournamentCreation();

        assertEquals(
                "BATTLESHIP · LEADERBOARD",
                page.getLeaderboardTitle()
        );

        page.selectBracket();

        assertEquals(
                "BATTLESHIP · SINGLE ELIMINATION",
                page.getBracketTitle()
        );

        page.selectLeaderboard();

        assertEquals(
                "BATTLESHIP · LEADERBOARD",
                page.getLeaderboardTitle()
        );
    }
}
