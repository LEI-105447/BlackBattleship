
package iscteiul.ista.blackbattleship.us105447;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * Page Test Class da User Story 25.
 * Verifica o acesso à página My tournaments
 * e a ausência de torneios do jogador.
 *
 * Gerada a partir do cenário UserStoryTest3
 * de TestSuite_105447.side.
 *
 * @author 105447
 */
public class UserStory3Test {

    private WebDriver driver;
    private UserStory3 page;

    /**
     * Abre o navegador e prepara uma sessão de jogador
     * antes de aceder à página dos torneios.
     */
    @BeforeEach
    public void setUp() {
        driver = new ChromeDriver();
        driver.manage().window().maximize();

        // Registar um jogador antes de consultar os torneios.
        UserStory1 registration = new UserStory1(driver);
        registration.open();
        registration.startGameVsRobot();
        registration.abortGame();

        page = new UserStory3(driver);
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
     * Verifica que a página dos torneios é apresentada
     * e que o jogador não tem torneios.
     */
    @Test
    public void shouldShowEmptyTournamentsList() {

        page.openMyTournaments();

        assertEquals(
                "My tournaments",
                page.getPageTitle()
        );

        assertTrue(
                page.getEmptyTournamentsMessage()
                        .contains("You don't have any tournaments yet."),
                "O jogador não devia ter torneios."
        );
    }
}
