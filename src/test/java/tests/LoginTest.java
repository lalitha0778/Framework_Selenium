package tests;
import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import base.BaseTest;
import pages.LoginPage;

public class LoginTest extends BaseTest {

	@Test(dataProvider = "loginData")
	public void verifyLogin(String username, String password, String expectedResult) {

	    LoginPage loginPage = new LoginPage(driver);
	    loginPage.login(username, password);

	    if (expectedResult.equals("SUCCESS")) {

	        Assert.assertTrue(
	                loginPage.getCurrentUrl().contains("inventory.html"),
	                "Login failed for valid credentials"
	        );

	    } else {

	        String errorMessage = loginPage.getErrorMessage();

	        Assert.assertTrue(
	                errorMessage.contains("Epic sadface"),
	                "Proper error message not displayed"
	        );
	    }
	}

	@DataProvider(name = "loginData")
	public Object[][] getData() {
	    return new Object[][] {
	        {"standard_user", "secret_sauce", "SUCCESS"},
	        {"standard_user", "Lalitha@9", "ERROR"},
	        {"Lalitha_user", "secret_sauce", "ERROR"},
	        {"", "", "ERROR"}
	    };
	}
}