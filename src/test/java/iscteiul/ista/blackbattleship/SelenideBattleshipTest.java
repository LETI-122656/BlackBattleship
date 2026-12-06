package iscteiul.ista.blackbattleship;

import com.codeborne.selenide.Configuration;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static com.codeborne.selenide.Condition.visible;
import static com.codeborne.selenide.Selenide.*;
import static org.junit.jupiter.api.Assertions.assertNotEquals;

public class SelenideBattleshipTest {

    @BeforeEach
    public void setUp() {
        Configuration.browser = "chrome";
        Configuration.timeout = 15000;
        open("https://papergames.io/en/battleship");
    }

    @AfterEach
    public void tearDown() {
        closeWebDriver();
    }

    private void startRobotGame() {
        $x("//button[.//span[normalize-space()='Play vs robot']]")
                .shouldBe(visible)
                .click();

        $("mat-dialog-container input.input-xl")
                .shouldBe(visible)
                .setValue("122656");

        $x("//mat-dialog-container//button[contains(normalize-space(.), 'Continue')]")
                .shouldBe(visible)
                .click();

        // Confirmar que a partida abriu e o tabuleiro adversário está visível.
        $("table[id^='board_ai-']")
                .shouldBe(visible);
    }

    @Test
    @DisplayName("US02 - Iniciar uma partida contra o robô com Selenide")
    public void testStartRobotGame() {
        startRobotGame();
    }

    @Test
    @DisplayName("US03 - Visualizar o tabuleiro de ataque com Selenide")
    public void testViewAttackBoard() {
        startRobotGame();

        $("table[id^='board_ai-'] td.cell-0-0")
                .shouldBe(visible);
    }

    @Test
    @DisplayName("US04 - Disparar contra uma célula com Selenide")
    public void testFireAtCell() {
        startRobotGame();

        // Rejeitar o consentimento quando surgir.
        if (!$(".fc-dialog-overlay").exists()) {
            // Não existe janela de consentimento.
        } else {
            $x("//button[normalize-space(.)='Do not consent']")
                    .shouldBe(visible)
                    .click();

            $(".fc-dialog-overlay")
                    .shouldNotBe(visible);
        }

        var cell = $("table[id^='board_ai-'] td.cell-0-0")
                .shouldBe(visible);

        // Confirmar que a célula ainda não recebeu um disparo.
        cell.$("svg").shouldNotHave(
                com.codeborne.selenide.Condition.cssClass("no-hit")
        );

        // Disparar contra o tabuleiro adversário.
        cell.click();

        // Confirmar que o jogo registou o disparo.
        cell.$("svg").shouldHave(
                com.codeborne.selenide.Condition.cssClass("no-hit")
        );
    }
}
