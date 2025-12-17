package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class LoginPage {

    private WebDriver driver;
    private WebDriverWait wait;

    // ===== Locators =====
    private By usernameField = By.cssSelector("input[placeholder='Username']");
    private By passwordField = By.cssSelector("input[placeholder='Password']");
    private By loginButton   = By.xpath("//button[normalize-space()='Login']");

    // ===== Constructor =====
    public LoginPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    // ===== Internal Wait Helper =====
    private void waitForVisibility(By locator) {
        wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
    }

    private void waitForClickable(By locator) {
        wait.until(ExpectedConditions.elementToBeClickable(locator));
    }

    // ===== Page Actions =====
    public void enterUsername(String username) {
        waitForVisibility(usernameField);
        driver.findElement(usernameField).sendKeys(username);
    }

    public void enterPassword(String password) {
        waitForVisibility(passwordField);
        driver.findElement(passwordField).sendKeys(password);
    }

    public void clickLogin() {
        waitForClickable(loginButton);
        driver.findElement(loginButton).click();
    }

    // ===== Business Flow =====
    public void loginToApp(String username, String password) {
        enterUsername(username);
        enterPassword(password);
        clickLogin();
    }
}
