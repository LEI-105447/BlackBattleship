
package iscteiul.ista.blackbattleship.us105447;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import static org.junit.jupiter.api.Assertions.assertEquals;

/**
 * Page Test Class da User Story 32.
 * Verifica que existem dois tabuleiros
 * com 100 casas cada.
 *
 * Gerada a partir do cenário UserStoryTest4
 * de TestSuite_105447.side.
 *
 * @author 105447
 */
public class UserStory4Test {

    private WebDriver driver;
    private UserStory4 page;

    /**
     * Abre o navegador e a página do Battleship.
     */
    @BeforeEach
    public void setUp() {
        driver = new ChromeDriver();
        driver.manage().window().maximize();

        page = new UserStory4(driver);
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
     * Verifica que existem dois tabuleiros
     * e que cada um contém exatamente 100 casas.
     */
    @Test
    public void shouldShowTwoBoardsWith100CellsEach() {

        page.startGameVsRobot();

        try {
            assertEquals(
                    2,
                    page.countBoards(),
                    "Devem existir exatamente dois tabuleiros."
            );

            assertEquals(
                    100,
                    page.countPlayerCells(),
                    "O tabuleiro do jogador deve ter 100 casas."
            );

            assertEquals(
                    100,
                    page.countOpponentCells(),
                    "O tabuleiro do adversário deve ter 100 casas."
            );

        } finally {
            page.abortGame();
        }
    }
}
