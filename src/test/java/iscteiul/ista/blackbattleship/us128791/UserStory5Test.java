package iscteiul.ista.blackbattleship.us128791;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import static org.junit.jupiter.api.Assertions.assertTrue;
import java.util.HashSet;
import java.util.OptionalInt;
import java.util.Set;

import static org.junit.jupiter.api.Assertions.fail;

/**
 * Teste da US11: apanhar uma prenda acrescenta uma arma às armas do jogador.
 * Usa apenas métodos da Page Object {@link UserStory5}.
 */
public class UserStory5Test {

    private static final int MAX_SHOTS = 25;

    private WebDriver driver;
    private UserStory5 page;

    /** Cria o browser e abre a página inicial. */
    @BeforeEach
    public void setUp() {
        driver = new ChromeDriver();
        page = new UserStory5(driver);
        page.open();
    }

    /** Fecha o browser. */
    @AfterEach
    public void tearDown() {
        driver.quit();
    }

    /**
     /** Quando aparece um "?", dispara nele e verifica que o total de armas aumenta. */
    @Test
    public void giftAddsWeapon() {
        page.playVsRobot("Tester128791");

        Set<Integer> shot = new HashSet<>();
        int next = 0;

        for (int i = 0; i < 100; i++) {
            OptionalInt gift = page.findQuestionMark(shot);
            int index;
            if (gift.isPresent()) {
                index = gift.getAsInt();
            } else {
                do {
                    index = (next++ * 37) % 100;
                } while (shot.contains(index));
            }
            shot.add(index);

            int before = page.getWeaponsTotal();
            page.shoot(index / 10, index % 10);

            if (gift.isPresent()) {
                assertTrue(page.getWeaponsTotal() > before,
                        "Ao disparar no ? o total de armas devia aumentar");
                return;
            }
        }
        fail("Não apareceu nenhum ? na grelha");
    }
}
