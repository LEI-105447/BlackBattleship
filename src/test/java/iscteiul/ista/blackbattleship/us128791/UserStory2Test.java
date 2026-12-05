package iscteiul.ista.blackbattleship.us128791;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * Classe de testes (JUnit 5) do cenário UserStory2.
 *
 * <p>Usa apenas os métodos da Page Object {@link UserStory2}; não contém
 * localizadores. Cenário: abrir "Batalha Naval", abrir "Criar torneio" e
 * escolher as sugestões de nome do torneio.</p>
 */
public class UserStory2Test {

    private WebDriver driver;
    private UserStory2 page;

    /**
     * Cria o browser e a Page Object e abre a página inicial.
     */
    @BeforeEach
    public void setUp() {
        driver = new ChromeDriver();
        page = new UserStory2(driver);
        page.open();
    }

    /**
     * Fecha o browser no fim de cada teste.
     */
    @AfterEach
    public void tearDown() {
        driver.quit();
    }

    /**
     * Verifica que a página "Criar torneio" abre, mostra sugestões de nome
     * e que é possível escolher a 1.ª, 2.ª e 3.ª sugestões.
     */
    @Test
    public void createTournamentSuggestions() {
        page.openBattleship();
        page.openCreateTournament();

        assertTrue(page.getCurrentUrl().contains("create-tournament"),
                "Devia estar na página de criação de torneio");

        int total = page.getNameSuggestions().size();
        assertTrue(total >= 3,
                "Devia haver pelo menos 3 sugestões de nome, mas há " + total);

        for (int position = 1; position <= 3; position++) {
            String text = page.selectSuggestion(position);
            assertFalse(text.isBlank(), "A sugestão " + position + " não devia estar vazia");
        }
    }
}
