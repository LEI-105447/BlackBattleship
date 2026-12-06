package iscteiul.ista.blackbattleship.suite105447.pages;

import com.codeborne.selenide.SelenideElement;
import java.time.Duration;

import static com.codeborne.selenide.Selenide.*;
import static com.codeborne.selenide.Condition.*;

/**
 * Page Object para a lista de amigos e convites pendentes.
 */
public class FriendsPage {

    private final SelenideElement cookieButton =
            $(".fc-cta-do-not-consent");

    private final SelenideElement robotButton =
            $(".w-100:nth-child(2) > .btn .flex-grow-1");

    private final SelenideElement nicknameInput =
            $("mat-dialog-container input.input-xl");

    private final SelenideElement continueButton =
            $x("//button[contains(.,'Continue')]");

    private final SelenideElement secondBoard =
            $$("table.table-board").get(1);

    private final SelenideElement abortButton =
            $x("//button[contains(.,'Abort game')]");

    private final SelenideElement confirmAbortButton =
            $(".btn-danger");

    private final SelenideElement friendsLink =
            $x("//a[contains(@href,'/friends')]");

    private final SelenideElement pendingInvitations =
            $x("//*[normalize-space(text())='No pending invitations.']");

    private final SelenideElement emptyFriendsList =
            $x("//*[contains(text(),\"You don't have friends yet\")]");

    private final Duration timeout = Duration.ofSeconds(30);

    public FriendsPage openPage() {
        open("https://papergames.io/en/battleship");
        return this;
    }

    public void rejectCookies() {
        try {
            cookieButton.shouldBe(visible, Duration.ofSeconds(5));
            cookieButton.click();
        } catch (AssertionError ignored) {
            // O aviso de cookies pode não aparecer.
        }
    }

    public void startRobotGame() {
        robotButton.shouldBe(visible, timeout).click();

        $$("mat-dialog-container input.input-xl, table.table-board")
                .filterBy(visible)
                .first()
                .shouldBe(visible, timeout);

        if (nicknameInput.isDisplayed()) {
            nicknameInput.setValue("Player105447");
            continueButton.shouldBe(enabled, timeout).click();
        }

        secondBoard.shouldBe(visible, timeout);
    }

    public void abortGame() {
        abortButton.shouldBe(visible, timeout).click();
        confirmAbortButton.shouldBe(visible, timeout).click();
    }

    public void openFriendsList() {
        friendsLink.shouldBe(visible, timeout).click();
    }

    public void verifyPendingInvitations() {
        pendingInvitations.shouldBe(visible, timeout)
                .shouldHave(exactText("No pending invitations."));
    }

    public void verifyEmptyFriendsList() {
        emptyFriendsList.shouldBe(visible, timeout)
                .shouldHave(text(
                        "You don't have friends yet, why don't you invite someone to play with you?"
                ));
    }
}