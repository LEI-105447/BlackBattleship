package iscteiul.ista.blackbattleship.suite128791.pages;

import com.codeborne.selenide.CollectionCondition;
import com.codeborne.selenide.ElementsCollection;
import com.codeborne.selenide.Selenide;
import com.codeborne.selenide.SelenideElement;
import org.openqa.selenium.support.FindBy;

import static com.codeborne.selenide.Condition.visible;
import static com.codeborne.selenide.Selenide.page;
import static com.codeborne.selenide.WebDriverRunner.url;

/** Página "Criar torneio" (sugestões de nome e opção de descrição). */
public class TournamentCreationPage {

    @FindBy(css = ".tf__suggestion")
    private ElementsCollection suggestions;

    /**
     * Opção "+ Add a description" (em pt-br: "Adicionar uma descrição").
     * Procura o texto "descri" sem distinguir maiúsculas, para servir às duas línguas.
     */
    @FindBy(xpath = "//*[not(self::style or self::script or self::noscript or self::title "
            + "or self::head or self::meta)][contains(translate(text(), "
            + "'ABCDEFGHIJKLMNOPQRSTUVWXYZ', 'abcdefghijklmnopqrstuvwxyz'), 'descri')]")
    private ElementsCollection descriptionOptions;

    public TournamentCreationPage() {
        page(this); // Page Factory: inicializa os campos @FindBy
    }

    public String currentUrl() {
        return url();
    }

    public String title() {
        return Selenide.title(); // qualificado: evita chamar este mesmo método
    }

    /** Indica se a opção de acrescentar uma descrição está visível. */
    public boolean isDescriptionOptionShown() {
        return descriptionOptions.findBy(visible).shouldBe(visible).isDisplayed();
    }

    /** Número de sugestões de nome (espera que apareça pelo menos uma). */
    public int suggestionCount() {
        return suggestions.shouldHave(CollectionCondition.sizeGreaterThanOrEqual(1)).size();
    }

    /** Clica na sugestão (1, 2, 3...) e devolve o seu texto. */
    public String selectSuggestion(int position) {
        suggestions.shouldHave(CollectionCondition.sizeGreaterThanOrEqual(position));
        SelenideElement suggestion = suggestions.get(position - 1).shouldBe(visible);
        String text = suggestion.getText();
        Clicks.safely(suggestion);
        return text;
    }
}