package iscteiul.ista.blackbattleship.us128791;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * Teste da US29: sair da sala regressa à página do jogo.
 * Usa apenas métodos da Page Object {@link UserStory3}.
 */
public class UserStory3Test {

    private WebDriver driver;
    private UserStory3 page;

    /** Cria o browser e abre a página inicial. */
    @BeforeEach
    public void setUp() {
        driver = new ChromeDriver();
        page = new UserStory3(driver);
        page.open();
    }

    /** Fecha o browser. */
    @AfterEach
    public void tearDown() {
        driver.quit();
    }

    /** Entra numa sala, sai dela e verifica que volta à página do jogo. */
    @Test
    public void leaveRoomReturnsToGamePage() {
        page.enterRoom("Tester128791");
        page.leaveRoom();
        assertTrue(page.isOnGamePage(), "Devia ter regressado à página do jogo");
    }
}
