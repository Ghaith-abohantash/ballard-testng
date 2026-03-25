package pages;

import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class SignInPage {
    private final WebDriver driver;

    private final By pageTitle = By.cssSelector("h1#mainContentTitle");
    private final By loginForm = By.cssSelector("form#signin-form");

    private final By welcomeBackText = By.xpath(
            "//p[normalize-space()='Welcome back! To access your account, please enter your email address and password and click Sign In.']"
    );

    private final By emailField = By.cssSelector("input#email[type='email']");
    private final By passwordField = By.cssSelector("input#password[type='password']");
    private final By signInButton = By.cssSelector("button.login-button");

    private final By myAccountLink = By.cssSelector("a.c-link[title='Account'] span");

    public SignInPage(WebDriver driver) {
        this.driver = driver;
    }

    private void waitForLoginPage() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(25));
        wait.until(ExpectedConditions.or(
                ExpectedConditions.visibilityOfElementLocated(pageTitle),
                ExpectedConditions.visibilityOfElementLocated(loginForm)
        ));
    }

    public String getPageTitleText() {
        waitForLoginPage();
        return driver.findElement(pageTitle).getText().trim();
    }

    public String getWelcomeBackText() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));
        return wait.until(ExpectedConditions.visibilityOfElementLocated(welcomeBackText)).getText().trim();
    }

    public void login(String email, String password) {
        waitForLoginPage();

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));

        WebElement emailEl = wait.until(ExpectedConditions.elementToBeClickable(emailField));
        emailEl.click();
        emailEl.sendKeys(Keys.CONTROL + "a");
        emailEl.sendKeys(email);

        WebElement passEl = wait.until(ExpectedConditions.elementToBeClickable(passwordField));
        passEl.click();
        passEl.sendKeys(Keys.CONTROL + "a");
        passEl.sendKeys(password);

        driver.findElement(signInButton).click();
    }

    public String getMyAccountText() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));
        return wait.until(ExpectedConditions.visibilityOfElementLocated(myAccountLink)).getText().trim();
    }
}