package iscteiul.ista.blackbattleship.us128791;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * Teste da US7: uma casa disparada fica marcada (falha ou acerto).
 * Usa apenas métodos da Page Object {@link UserStory6}.
 */
public class UserStory6Test {

    private WebDriver driver;
    private UserStory6 page;

    /** Cria o browser e abre a página inicial. */
    @BeforeEach
    public void setUp() {
        driver = new ChromeDriver();
        page = new UserStory6(driver);
        page.open();
    }

    /** Fecha o browser. */
    @AfterEach
    public void tearDown() {
        driver.quit();
    }

    /** Dispara numa casa e verifica que ela fica marcada (falha ou acerto). */
    @Test
    public void shotCellGetsMarked() {
        page.playVsRobot("Tester128791");

        java.awt.image.BufferedImage before = page.getCellImage(4, 4);
        page.shoot(4, 4);
        java.awt.image.BufferedImage after = page.getCellImage(4, 4);

        assertTrue(page.isDifferent(before, after),
                "A casa disparada devia ficar marcada (falha ou acerto)");
    }
}
