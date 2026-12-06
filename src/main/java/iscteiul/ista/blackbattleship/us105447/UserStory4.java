
package iscteiul.ista.blackbattleship.us105447;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

/**
 * Page Object Class da User Story 32.
 * Permite consultar os tabuleiros do jogador
 * e do adversário durante uma partida.
 *
 * Gerada a partir do cenário UserStoryTest4
 * de TestSuite_105447.side.
 *
 * @author 105447
 */
public class UserStory4 {

    private static final By BOARDS =
            By.cssSelector("table.table-board");

    private static final By SECOND_BOARD =
            By.xpath("(//table[contains(@class,'table-board')])[2]");

    private static final By PLAYER_CELLS =
            By.xpath("(//table[contains(@class,'table-board')])[1]//td[contains(@class,'cell-')]");

    private static final By OPPONENT_CELLS =
            By.xpath("(//table[contains(@class,'table-board')])[2]//td[contains(@class,'cell-')]");

    private final WebDriver driver;
    private final WebDriverWait wait;
    private final UserStory1 game;

    /**
     * @param driver WebDriver em utilização
     */
    public UserStory4(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(30));
        this.game = new UserStory1(driver);
    }

    /**
     * Abre a página inicial do Battleship.
     */
    public void open() {
        game.open();
    }

    /**
     * Inicia uma partida contra o robot e espera
     * que os tabuleiros sejam apresentados.
     */
    public void startGameVsRobot() {
        game.startGameVsRobot();

        wait.until(
                ExpectedConditions.visibilityOfElementLocated(SECOND_BOARD)
        );

        wait.until(
                ExpectedConditions.presenceOfAllElementsLocatedBy(PLAYER_CELLS)
        );

        wait.until(
                ExpectedConditions.presenceOfAllElementsLocatedBy(OPPONENT_CELLS)
        );
    }

    /**
     * @return número de tabuleiros apresentados
     */
    public int countBoards() {
        return driver.findElements(BOARDS).size();
    }

    /**
     * @return número de casas do tabuleiro do jogador
     */
    public int countPlayerCells() {
        return driver.findElements(PLAYER_CELLS).size();
    }

    /**
     * @return número de casas do tabuleiro do adversário
     */
    public int countOpponentCells() {
        return driver.findElements(OPPONENT_CELLS).size();
    }

    /**
     * Termina a partida e confirma a ação.
     */
    public void abortGame() {
        game.abortGame();
    }
}
