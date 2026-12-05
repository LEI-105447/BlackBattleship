package iscteiul.ista.blackbattleship.us128791;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * Teste da US20: "Create tournament" abre a página de criação de torneio.
 * Usa apenas métodos da Page Object {@link UserStory4}.
 */
public class UserStory4Test {

    private WebDriver driver;
    private UserStory4 page;

    /** Cria o browser e abre a página inicial. */
    @BeforeEach
    public void setUp() {
        driver = new ChromeDriver();
        page = new UserStory4(driver);
        page.open();
    }

    /** Fecha o browser. */
    @AfterEach
    public void tearDown() {
        driver.quit();
    }

    /** Abre "Create tournament" e verifica que se chegou à página de criação. */
    @Test
    public void createTournamentOpensCreationPage() {
        page.openBattleship();
        page.openCreateTournament();
        assertTrue(page.getCurrentUrl().contains("create-tournament"),
                "O URL devia indicar a página de criação de torneio");
        assertFalse(page.getTitle().isBlank(), "A página devia ter título");
    }
}
