package iscteiul.ista.blackbattleship.suite128791;

import com.codeborne.selenide.Configuration;
import com.codeborne.selenide.Selenide;
import com.codeborne.selenide.logevents.SelenideLogger;
import io.qameta.allure.selenide.AllureSelenide;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeAll;

/** Configuração comum: browser, timeout, relatório Allure e fecho do browser. */
public abstract class BaseSelenideTest {

    protected static final String NICKNAME = "Tester128791";

    @BeforeAll
    static void configureSelenide() {
        Configuration.browser = "chrome";
        Configuration.timeout = 10_000;
        SelenideLogger.addListener("AllureSelenide", new AllureSelenide());
    }

    @AfterEach
    void closeBrowser() {
        Selenide.closeWebDriver();
    }
}
