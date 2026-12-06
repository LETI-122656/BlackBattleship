package iscteiul.ista.blackbattleship;

import com.codeborne.selenide.Configuration;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static com.codeborne.selenide.Condition.visible;
import static com.codeborne.selenide.Selenide.*;

public class SelenideUserStory1Test {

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

    @Test
    @DisplayName("US01 - Aceder ao jogo Battleship com Selenide")
    public void testAccessBattleship() {
        $x("//button[.//span[normalize-space()='Play vs robot']]")
                .shouldBe(visible);
    }
}
