package iscteiul.ista.blackbattleship.suite128791.pages;

import com.codeborne.selenide.ClickOptions;
import com.codeborne.selenide.SelenideElement;

import static com.codeborne.selenide.Condition.visible;

/** Clique robusto: centra o elemento e, se algo estiver por cima, clica por JavaScript. */
public final class Clicks {

    private Clicks() {
    }

    public static void safely(SelenideElement element) {
        element.shouldBe(visible).scrollIntoView("{block: 'center', inline: 'nearest'}");
        try {
            element.click();
        } catch (RuntimeException e) {
            element.click(ClickOptions.usingJavaScript());
        }
    }
}
