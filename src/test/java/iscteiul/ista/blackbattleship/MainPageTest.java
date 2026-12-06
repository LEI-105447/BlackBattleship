package iscteiul.ista.blackbattleship;
import org.junit.jupiter.api.*;
import static org.junit.jupiter.api.Assertions.*;
import org.openqa.selenium.By;
import org.openqa.selenium.TimeoutException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class MainPageTest {
    private WebDriver driver;
    private MainPage mainPage;

    @BeforeEach
    public void setUp() {
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://www.jetbrains.com/");

        mainPage = new MainPage(driver);

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        try {
            wait.until(ExpectedConditions.elementToBeClickable(mainPage.cookieAllowButton));
            mainPage.closePopUp();
        } catch (TimeoutException ignored) {
            // o banner não apareceu, segue em frente
        }
    }

@AfterEach    public void tearDown() {
        driver.quit();
    }

    @Test
    public void search() throws InterruptedException {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        wait.until(ExpectedConditions.elementToBeClickable(mainPage.searchButton)).click();
        //Thread.sleep(60000);
        wait.until(ExpectedConditions.visibilityOf(mainPage.searchField)).sendKeys("Selenium");

        wait.until(ExpectedConditions.elementToBeClickable(mainPage.fullSearchButton)).click();
        wait.until(ExpectedConditions.visibilityOf(mainPage.searchPageField));

        assertEquals("Selenium", mainPage.searchPageField.getAttribute("value"));
    }

    @Test
    public void toolsMenu() {
        mainPage.toolsMenu.click();

        WebElement menuPopup = driver.findElement(By.cssSelector("div[data-test='main-submenu']"));
        assertTrue(menuPopup.isDisplayed());
    }

    @Test
    public void navigationToAllTools() {
        mainPage.seeDeveloperToolsButton.click();
        mainPage.findYourToolsButton.click();

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        wait.until(ExpectedConditions.urlContains("/products"));

        assertTrue(driver.getCurrentUrl().contains("/products"));
        assertEquals("All Developer Tools and Products by JetBrains", driver.getTitle());
    }
}
