package iscteiul.ista.blackbattleship;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

/**
 * Page Object da US04: disparar contra uma posição do adversário.
 */
public class UserStory4 {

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

    private final By firstCell =
            By.cssSelector("table[id^='board_ai-'] td.cell-0-0");

    public UserStory4(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(15));
    }

    public void openGame() {
        driver.get("https://papergames.io/en/battleship");
    }

    public void startRobotGame() {
        wait.until(ExpectedConditions.elementToBeClickable(playVsRobot)).click();

        wait.until(ExpectedConditions.visibilityOfElementLocated(nickname))
                .sendKeys("TesteUS04");

        wait.until(ExpectedConditions.elementToBeClickable(continueButton)).click();

        wait.until(ExpectedConditions.visibilityOfElementLocated(attackMessage));
    }

    public boolean isFirstCellVisible() {
        return wait.until(
                ExpectedConditions.visibilityOfElementLocated(firstCell)
        ).isDisplayed();
    }

    public void fireAtFirstCell() {
        // Rejeitar cookies quando a janela de consentimento estiver presente.
        By rejectCookies = By.xpath(
                "//button[normalize-space(.)='Do not consent']"
        );

        if (!driver.findElements(By.cssSelector(".fc-dialog-overlay")).isEmpty()) {
            wait.until(ExpectedConditions.elementToBeClickable(rejectCookies)).click();

            wait.until(ExpectedConditions.invisibilityOfElementLocated(
                    By.cssSelector(".fc-dialog-overlay")
            ));
        }

        // Efetuar um disparo real na primeira célula do tabuleiro.
        wait.until(ExpectedConditions.elementToBeClickable(firstCell)).click();
    }

    public boolean wasShotRegistered() {
        return wait.until(driver -> {
            WebElement cell = driver.findElement(firstCell);
            String classes = cell.getAttribute("class");

            return classes != null
                    && !classes.matches(".*\\bnull\\b.*");
        });
    }
}
