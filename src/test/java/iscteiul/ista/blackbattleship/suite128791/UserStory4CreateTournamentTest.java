package iscteiul.ista.blackbattleship.suite128791;

import iscteiul.ista.blackbattleship.suite128791.pages.BattleshipPage;
import iscteiul.ista.blackbattleship.suite128791.pages.TournamentCreationPage;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

/** US20: "Create tournament" abre a página de criação de torneio. */
public class UserStory4CreateTournamentTest extends BaseSelenideTest {

    @Test
    public void createTournamentOpensCreationPage() {
        TournamentCreationPage creation = new BattleshipPage()
                .openPortugueseHome()
                .selectBattleshipCard()
                .openCreateTournament();

        assertTrue(creation.currentUrl().contains("create-tournament"),
                "O URL devia indicar a página de criação de torneio");
        assertFalse(creation.title().isBlank(), "A página devia ter título");
    }
}
