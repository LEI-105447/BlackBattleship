package iscteiul.ista.blackbattleship.suite105447.pages;

import com.codeborne.selenide.ElementsCollection;
import java.time.Duration;

import static com.codeborne.selenide.Selenide.*;
import static com.codeborne.selenide.CollectionCondition.*;

/**
 * Page Object para a verificacao dos tabuleiros
 * de uma partida de Battleship.
 */
public class GameBoardsPage {

    private final Duration timeout = Duration.ofSeconds(30);

    private final ElementsCollection boards =
            $$("table.table-board");

    private final ElementsCollection firstBoardCells =
            $$x("(//table[contains(@class,'table-board')])[1]"
                    + "//td[contains(@class,'cell-')]");

    private final ElementsCollection secondBoardCells =
            $$x("(//table[contains(@class,'table-board')])[2]"
                    + "//td[contains(@class,'cell-')]");

    public void verifyNumberOfBoards() {
        boards.shouldHave(size(2), timeout);
    }

    public void verifyFirstBoardCells() {
        firstBoardCells.shouldHave(size(100), timeout);
    }

    public void verifySecondBoardCells() {
        secondBoardCells.shouldHave(size(100), timeout);
    }
}