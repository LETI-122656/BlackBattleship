package iscteiul.ista.blackbattleship;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * Testes de aceitação da história US02:
 * iniciar uma partida de Batalha Naval contra o robot.
 */
public class UserStory2Test {

    private WebDriver driver;
    private UserStory2 page;

    /**
     * Prepara o navegador antes de cada teste.
     */
    @BeforeEach
    public void setUp() {
        driver = new ChromeDriver();
        driver.manage().window().maximize();

        page = new UserStory2(driver);
        page.openGame();
    }

    /**
     * Fecha o navegador depois de cada teste.
     */
    @AfterEach
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }

    /**
     * Verifica se o jogador consegue iniciar uma partida contra o robot.
     */
    @Test
    @DisplayName("US02 - Iniciar partida contra o robot")
    public void testStartGameAgainstRobot() {

        page.chooseRobot();

        assertTrue(
                page.isNicknameVisible(),
                "O campo Nickname deveria aparecer."
        );

        page.enterNickname("Teste122656");
        page.continueToGame();

        System.out.println("JANELAS ABERTAS: " + driver.getWindowHandles().size());
        System.out.println("URL ATUAL: " + driver.getCurrentUrl());
        System.out.println("TITULO: " + driver.getTitle());

        assertTrue(
                page.isGameStarted(),
                "A mensagem Attack your opponent deveria aparecer."
        );
    }
}
