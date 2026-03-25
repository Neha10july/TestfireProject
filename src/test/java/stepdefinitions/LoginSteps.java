package stepdefinitions;

import base.BaseTest;
import io.cucumber.java.en.*;
import pages.HomePage;
import pages.LoginPage;
import utils.ConfigReader;

public class LoginSteps extends BaseTest {

    HomePage homePage;
    LoginPage loginPage;

    @Given("User is on home page")
    public void user_is_on_home_page() {

        homePage = new HomePage(BaseTest.getDriver());
        homePage.openHomePage();
    }

    @When("User clicks on login link")
    public void user_clicks_on_login_link() {

        homePage.clickLogin();
        loginPage = new LoginPage(BaseTest.getDriver());
    }

    @And("User enters username and password")
    public void user_enters_credentials() {

        loginPage.login(
                ConfigReader.getProperty("username"),
                ConfigReader.getProperty("password")
        );
    }

    @Then("User should see dashboard")
    public void user_should_see_dashboard() {
        System.out.println("Login successful");
    }
}
