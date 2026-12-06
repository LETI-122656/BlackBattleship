package iscteiul.ista.blackbattleship;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * Testes de aceitação da US03:
 * visualizar a interface de jogo.
 */
public class UserStory3Test {

    private WebDriver driver;
    private UserStory3 page;

    @BeforeEach
    public void setUp() {
        driver = new ChromeDriver();
        driver.manage().window().maximize();

        page = new UserStory3(driver);
        page.openGame();
    }

    @AfterEach
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }

    @Test
    @DisplayName("US03 - Visualizar interface de ataque")
    public void testAttackInterfaceIsVisible() {
        page.startRobotGame();

        assertTrue(
                page.isAttackInterfaceVisible(),
                "A interface de ataque deveria aparecer após iniciar a partida."
        );
    }
}
