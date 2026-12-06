package iscteiul.ista.blackbattleship.suite128791;

import iscteiul.ista.blackbattleship.suite128791.pages.BattleshipPage;
import iscteiul.ista.blackbattleship.suite128791.pages.GameRoomPage;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertTrue;

/** US29: "Leave room" fecha a sala e regressa à página do jogo. */
public class UserStory3LeaveRoomTest extends BaseSelenideTest {

    @Test
    public void leaveRoomReturnsToGamePage() {
        BattleshipPage home = new BattleshipPage().openSmall();
        GameRoomPage room = home.playVsRobot(NICKNAME);
        room.waitForLeaveButton();
        room.leaveRoom();

        assertTrue(home.isPlayVsRobotVisible(), "Devia ter regressado à página do jogo");
    }
}
