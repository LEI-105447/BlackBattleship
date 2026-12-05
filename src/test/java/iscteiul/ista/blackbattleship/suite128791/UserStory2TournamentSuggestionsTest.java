package iscteiul.ista.blackbattleship.suite128791;

import iscteiul.ista.blackbattleship.suite128791.pages.BattleshipPage;
import iscteiul.ista.blackbattleship.suite128791.pages.TournamentCreationPage;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

/** US30: a criação de torneio mostra sugestões de nome que se podem escolher. */
public class UserStory2TournamentSuggestionsTest extends BaseSelenideTest {

    @Test
    public void createTournamentSuggestions() {
        TournamentCreationPage creation = new BattleshipPage()
                .openPortugueseHome()
                .selectBattleshipCard()
                .openCreateTournament();

        assertTrue(creation.currentUrl().contains("create-tournament"),
                "Devia estar na página de criação de torneio");

        assertTrue(creation.isDescriptionOptionShown(),
                "Devia aparecer a opção de acrescentar uma descrição");

        int total = creation.suggestionCount();
        assertTrue(total >= 3, "Devia haver pelo menos 3 sugestões de nome, mas há " + total);

        for (int position = 1; position <= 3; position++) {
            String text = creation.selectSuggestion(position);
            assertFalse(text.isBlank(), "A sugestão " + position + " não devia estar vazia");
        }
    }
}
