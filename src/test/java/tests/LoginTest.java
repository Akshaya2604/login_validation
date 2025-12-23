package tests;

import org.testng.Assert;
import org.testng.annotations.Test;

import base.BaseTest;
import pages.LoginPage;

public class LoginTest extends BaseTest {

    @Test(description = "SCRUM-1 Verify login with valid username and valid password")
    public void verifyValidLogin() {

        LoginPage lp = new LoginPage(pg);
        lp.openLOginPage();
        lp.login("practice", "SuperSecretPassword!");

        Assert.assertTrue(
                lp.isLoginSuccess(),
                "SCRUM-1 Failed: Valid login should succeed"
        );
    }

    @Test(description = "SCRUM-1 Verify login with valid username and invalid password")
    public void verifyInvalidPassword() {

        LoginPage lp = new LoginPage(pg);
        lp.openLOginPage();
        lp.login("practice", "WrongPassword");

        Assert.assertTrue(
                lp.isLoginError(),
                "SCRUM-1 Failed: Error message not shown for invalid password"
        );
    }

    @Test(description = "SCRUM-1 Verify login with invalid username and valid password")
    public void verifyInvalidUsername() {

        LoginPage lp = new LoginPage(pg);
        lp.openLOginPage();
        lp.login("wrongUser", "SuperSecretPassword!");

        Assert.assertTrue(
                lp.isLoginError(),
                "SCRUM-1 Failed: Error message not shown for invalid username"
        );
    }

    @Test(description = "SCRUM-1 Verify login with empty username and password")
    public void verifyEmptyCredentials() {

        LoginPage lp = new LoginPage(pg);
        lp.openLOginPage();
        lp.login("", "");

        Assert.assertTrue(
                lp.isLoginError(),
                "SCRUM-1 Failed: Error message not shown for empty credentials"
        );
    }

    @Test(description = "SCRUM-1 Verify error message for invalid credentials")
    public void verifyErrorMessage() {

        LoginPage lp = new LoginPage(pg);
        lp.openLOginPage();
        lp.login("practice", "WrongPassword");

        Assert.assertTrue(lp.isLoginError());

        Assert.assertTrue(
                lp.getErrorMessage().contains("Your password is invalid"),
                "SCRUM-1 Failed: Incorrect error message displayed"
        );
    }
}
