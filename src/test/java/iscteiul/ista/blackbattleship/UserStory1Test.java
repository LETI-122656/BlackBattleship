package iscteiul.ista.blackbattleship;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * Testes de aceitação da US01:
 * aceder à página inicial do jogo.
 */
public class UserStory1Test {

    private WebDriver driver;
    private UserStory1 page;

    @BeforeEach
    public void setUp() {
        driver = new ChromeDriver();
        driver.manage().window().maximize();

        page = new UserStory1(driver);
        page.openGame();
    }

    @AfterEach
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }

    @Test
    @DisplayName("US01 - Visualizar a página inicial")
    public void testHomePageLoads() {
        assertTrue(
                page.isHomePageVisible(),
                "O botão Play vs robot deveria estar visível."
        );

        assertTrue(
                page.hasCorrectTitle(),
                "O título da página deveria conter Battleship."
        );
    }
}
