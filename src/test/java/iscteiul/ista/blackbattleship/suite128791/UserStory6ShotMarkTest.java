package iscteiul.ista.blackbattleship.suite128791;

import iscteiul.ista.blackbattleship.suite128791.pages.BattleshipPage;
import iscteiul.ista.blackbattleship.suite128791.pages.GameRoomPage;
import org.junit.jupiter.api.Test;

import java.awt.image.BufferedImage;

import static org.junit.jupiter.api.Assertions.assertTrue;

/** US7: uma casa disparada fica marcada como falha ou acerto. */
public class UserStory6ShotMarkTest extends BaseSelenideTest {

    @Test
    public void shotCellGetsMarked() {
        GameRoomPage room = new BattleshipPage().openMaximized().playVsRobot(NICKNAME);
        room.waitForMyTurn();

        BufferedImage before = room.getCellImage(4, 4);
        room.shoot(4, 4);
        BufferedImage after = room.getCellImage(4, 4);

        assertTrue(room.isDifferent(before, after),
                "A casa disparada devia ficar marcada (falha ou acerto)");
    }
}
