package iscteiul.ista.blackbattleship;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * Testes de aceitação da US04:
 * efetuar um disparo contra uma posição do adversário.
 */
public class UserStory4Test {

    private WebDriver driver;
    private UserStory4 page;

    @BeforeEach
    public void setUp() {
        driver = new ChromeDriver();
        driver.manage().window().maximize();

        page = new UserStory4(driver);
        page.openGame();
    }

    @AfterEach
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }

    @Test
    @DisplayName("US04 - Disparar contra uma célula do tabuleiro")
    public void testFireAtCell() {
        page.startRobotGame();

        assertTrue(
                page.isFirstCellVisible(),
                "A primeira célula do tabuleiro deveria estar visível."
        );

        page.fireAtFirstCell();

        assertTrue(
                page.wasShotRegistered(),
                "O disparo deveria alterar o estado da célula."
        );
    }
}
