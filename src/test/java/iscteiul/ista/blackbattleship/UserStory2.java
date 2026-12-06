package iscteiul.ista.blackbattleship;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

/**
 * Page Object para iniciar uma partida de Batalha Naval contra o robot.
 */
public class UserStory2 {

    private final WebDriver driver;
    private final WebDriverWait wait;

    private final By playVsRobot =
            By.xpath("//button[.//span[normalize-space()='Play vs robot']]");

    private final By nickname =
            By.cssSelector("mat-dialog-container input.input-xl");

    private final By continueButton =
            By.xpath("//mat-dialog-container//button[contains(normalize-space(.), 'Continue')]");

    private final By attackMessage =
            By.xpath("//*[contains(normalize-space(text()),'Attack your opponent!')]");

    /**
     * Inicializa o Page Object.
     */
    public UserStory2(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(15));
    }

    /**
     * Abre a página inicial do jogo.
     */
    public void openGame() {
        driver.get("https://papergames.io/en/battleship");
    }

    /**
     * Seleciona a opção de jogar contra o robot.
     */
    public void chooseRobot() {
        wait.until(ExpectedConditions.elementToBeClickable(playVsRobot)).click();
    }

    /**
     * Verifica se o campo de identificação está visível.
     */
    public boolean isNicknameVisible() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(nickname))
                .isDisplayed();
    }

    /**
     * Introduz o nickname do jogador.
     */
    public void enterNickname(String name) {
        wait.until(ExpectedConditions.visibilityOfElementLocated(nickname))
                .sendKeys(name);
    }

    /**
     * Confirma a identificação do jogador.
     */
    public void continueToGame() {
        wait.until(ExpectedConditions.elementToBeClickable(continueButton)).click();
    }

    /**
     * Verifica se a interface de ataque da partida está visível.
     */
    public boolean isGameStarted() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(attackMessage))
                .isDisplayed();
    }
}
