package iscteiul.ista.blackbattleship;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

/**
 * Page Object da US03: visualizar o tabuleiro durante uma partida.
 */
public class UserStory3 {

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

    public UserStory3(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(15));
    }

    public void openGame() {
        driver.get("https://papergames.io/en/battleship");
    }

    public void startRobotGame() {
        wait.until(ExpectedConditions.elementToBeClickable(playVsRobot)).click();

        wait.until(ExpectedConditions.visibilityOfElementLocated(nickname))
                .sendKeys("TesteUS03");

        wait.until(ExpectedConditions.elementToBeClickable(continueButton)).click();
    }

    public boolean isAttackInterfaceVisible() {
        return wait.until(
                ExpectedConditions.visibilityOfElementLocated(attackMessage)
        ).isDisplayed();
    }
}
