package tests;

import base.Hooks;
import org.openqa.selenium.By;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.LoginPage;
import utils.ConfigReader;

import java.time.Duration;

public class LoginTest extends Hooks {

    @Test
    public void validLoginTest() {

        // 1️⃣ Create LoginPage object and pass driver from Hooks
        // WHY: Page should not create driver; it must reuse Base driver
        LoginPage loginPage = new LoginPage(driver);

        // 2️⃣ Read username and password from config.properties
        // WHY: No hard-coded values allowed in tests
        String username = prop.getProperty("username");
        String password = prop.getProperty("password");

        // 3️⃣ Perform login using page-level business method
        // WHY: Test should call page actions, not Selenium steps
        loginPage.loginToApp(username, password);

        // 4️⃣ Single assertion to verify Dashboard text is displayed
        // WHY:
        // - Confirms successful login
        // - Only ONE assertion as per sanity test rule
        // - Assertion must stay in test, not in Page class
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    boolean isDashboardVisible = wait
            .until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//h6[text()='Dashboard']")))
            .isDisplayed();

    Assert.assertTrue(isDashboardVisible, "Dashboard is not visible after login");
}
}
