package tests;

import base.BaseTest;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.HomePage;
import pages.SignInPage;
import utils.Config;

public class LoginTest extends BaseTest {

    @Test
    public void testLoginFlow() {
        driver.manage().deleteAllCookies();
        driver.get(Config.get("baseUrl"));

        HomePage home = new HomePage(driver);

        home.closeCookieIfExists();
        Assert.assertTrue(home.isLogoDisplayed(), "Logo should be displayed");

        home.clickSignInRegister();

        SignInPage signIn = new SignInPage(driver);

        String expectedWelcome =
                "Welcome back! To access your account, please enter your email address and password and click Sign In.";
        Assert.assertEquals(signIn.getWelcomeBackText(), expectedWelcome);

        signIn.login(Config.get("email"), Config.get("password"));

        Assert.assertEquals(signIn.getMyAccountText(), "Account");
    }
}