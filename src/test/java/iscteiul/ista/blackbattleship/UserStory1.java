package iscteiul.ista.blackbattleship;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

/**
 * Page Object da US01: aceder à página inicial do jogo.
 */
public class UserStory1 {

    private final WebDriver driver;
    private final WebDriverWait wait;

    private final By playVsRobot =
            By.xpath("//button[.//span[normalize-space()='Play vs robot']]");

    public UserStory1(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(15));
    }

    public void openGame() {
        driver.get("https://papergames.io/en/battleship");
    }

    public boolean isHomePageVisible() {
        return wait.until(
                ExpectedConditions.visibilityOfElementLocated(playVsRobot)
        ).isDisplayed();
    }

    public boolean hasCorrectTitle() {
        return driver.getTitle().contains("Battleship");
    }
}
