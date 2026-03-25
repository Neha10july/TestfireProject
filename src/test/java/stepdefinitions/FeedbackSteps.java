package stepdefinitions;

import base.BaseTest;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import pages.FeedbackPage;
import pages.HomePage;
import pages.LoginPage;

public class FeedbackSteps extends BaseTest {
    HomePage homePage;
    FeedbackPage feedback;
    @Given("User is home page")
    public void user_is_on_home_page() {

        homePage = new HomePage(BaseTest.getDriver());
        homePage.openHomePage();
    }
    @When("User clicks feedback link")
    public void user_clicks_feedback_link() {

        homePage.clickFeedback();
        feedback = new FeedbackPage(BaseTest.getDriver());
    }
    @And("User enters valid name, email address, subject, and question or comment and clicks on Submit button")
    public void user_enters_valid_name_email_address_subject_and_question_or_comment_and_clicks_on_submit_button() {
        homePage.clickFeedback();
        feedback.fillFeedbackForm(
                "Neha Shah",
                "neha@gmail.com",
                "Account issue",
                "Please check my account details"
        );
        feedback.submitFeedback();
    }
    @Then("Feedback should be submitted successfully")
    public void feedback_should_be_submitted_successfully() {
        System.out.println("Feedback submitted successfully");
    }

}
