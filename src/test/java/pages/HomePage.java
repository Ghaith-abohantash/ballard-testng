package pages;

import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.ExpectedCondition;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.List;

public class HomePage {
    private final WebDriver driver;

    private final By logoLink = By.cssSelector("a[title='Ballard Designs LOGO']");
    private final By logoAltText = By.cssSelector("#logo-alt");

    private final By signInRegisterCandidates = By.xpath(
            "//a[contains(.,'Sign In') or contains(.,'Register') or contains(.,'Sign in')]"
                    + " | //a[contains(@href,'LogonForm') or contains(@href,'Logon') or contains(@href,'Account')]"
                    + " | //button[contains(.,'Sign In') or contains(.,'Register')]"
    );

    public HomePage(WebDriver driver) {
        this.driver = driver;
    }

    private void waitForPageReady() {
        new WebDriverWait(driver, Duration.ofSeconds(20))
                .until((ExpectedCondition<Boolean>) wd ->
                        ((JavascriptExecutor) wd).executeScript("return document.readyState").equals("complete"));
    }

    public void closeCookieIfExists() {
        List<WebElement> buttons = driver.findElements(
                By.xpath("//button[contains(.,'Accept') or contains(.,'I Agree') or contains(.,'OK')]"));
        if (!buttons.isEmpty()) {
            try {
                buttons.get(0).click();
            } catch (ElementClickInterceptedException ignored) { }
        }
    }

    public boolean isLogoDisplayed() {
        waitForPageReady();

        List<WebElement> logos = driver.findElements(logoLink);
        for (WebElement logo : logos) {
            if (logo.isDisplayed()) return true;
        }
        return !driver.findElements(logoAltText).isEmpty();
    }

    public void clickSignInRegister() {
        waitForPageReady();
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));
        WebElement link = wait.until(d -> d.findElement(signInRegisterCandidates));
        link.click();
    }
}