package iscteiul.ista.blackbattleship.suite128791;

import iscteiul.ista.blackbattleship.suite128791.pages.BattleshipPage;
import iscteiul.ista.blackbattleship.suite128791.pages.GameRoomPage;
import org.junit.jupiter.api.Test;

import java.time.Duration;

import static org.junit.jupiter.api.Assertions.assertTrue;

/** US28: o ecrã final mostra o botão "Play again!". */
public class UserStory1PlayAgainTest extends BaseSelenideTest {

    @Test
    public void playAgainButtonAppearsAtEnd() {
        GameRoomPage room = new BattleshipPage().openSmall().playVsRobot(NICKNAME);
        room.waitUntilInRoom();

        // Sem jogar, a partida perde-se por inatividade e surge "Play again!".
        assertTrue(room.waitForPlayAgain(Duration.ofSeconds(50)).isDisplayed(),
                "O botão Play again! devia estar visível no ecrã final");
    }
}
