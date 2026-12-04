package iscteiul.ista.blackbattleship.us128791;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import java.time.Duration;

import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * Teste da US28: o ecrã final mostra o botão "Play again!".
 * Usa apenas métodos da Page Object {@link UserStory1}.
 */
public class UserStory1Test {

    private WebDriver driver;
    private UserStory1 page;
    private static final String NICKNAME = "Tester128791";

    /** Cria o browser, abre o jogo e recusa os cookies. */
    @BeforeEach
    public void setUp() {
        driver = new ChromeDriver();
        page = new UserStory1(driver);
        page.open();
    }

    /** Fecha o browser. */
    @AfterEach
    public void tearDown() {
        driver.quit();
    }

    /**
     * Inicia uma partida contra o robot, não joga (perde-se aos 40 s) e
     * verifica que o botão "Play again!" aparece no ecrã final.
     */
    @Test
    public void playAgainButtonAppearsAtEnd() {
        page.startGameVsRobot(NICKNAME);

        // 40 s sem jogar = derrota automática; 50 s dá 10 s de margem.
        assertTrue(page.waitForPlayAgain(Duration.ofSeconds(50)).isDisplayed(),
                "O botão Play again! devia estar visível no ecrã final");
    }
}
