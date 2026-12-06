package iscteiul.ista.blackbattleship.suite128791;

import iscteiul.ista.blackbattleship.suite128791.pages.BattleshipPage;
import iscteiul.ista.blackbattleship.suite128791.pages.GameRoomPage;
import org.junit.jupiter.api.Test;

import java.util.HashSet;
import java.util.OptionalInt;
import java.util.Set;

import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.junit.jupiter.api.Assertions.fail;

/** US11: apanhar uma prenda ("?") acrescenta uma arma às armas do jogador. */
public class UserStory5GiftWeaponTest extends BaseSelenideTest {

    @Test
    public void giftAddsWeapon() {
        GameRoomPage room = new BattleshipPage().openMaximized().playVsRobot(NICKNAME);
        room.waitForMyTurn();

        Set<Integer> shot = new HashSet<>();
        int next = 0;

        for (int i = 0; i < 100; i++) {
            OptionalInt gift = room.findQuestionMark(shot);
            int index;
            if (gift.isPresent()) {
                index = gift.getAsInt();
            } else {
                do {
                    index = (next++ * 37) % 100;
                } while (shot.contains(index));
            }
            shot.add(index);

            int before = room.getWeaponsTotal();
            room.shoot(index / 10, index % 10);

            if (gift.isPresent()) {
                assertTrue(room.getWeaponsTotal() > before,
                        "Ao disparar no ? o total de armas devia aumentar");
                return;
            }
        }
        fail("Não apareceu nenhum ? na grelha");
    }
}
