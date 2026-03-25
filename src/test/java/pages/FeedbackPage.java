package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class FeedbackPage {
    WebDriver driver;
    public FeedbackPage(WebDriver driver){
        this.driver = driver;
    }

    By name = By.name("name");
    By email_name = By.name("email_addr");
    By subject_name = By.name("subject");
    By comments = By.name("comments");
    By submit_Button = By.name("submit");
    By reset_Button = By.name("reset");

    public void fillFeedbackForm(String e_name, String email, String subject, String comment) {
        driver.findElement(name).sendKeys(e_name);
        driver.findElement(email_name).sendKeys(email);
        driver.findElement(subject_name).sendKeys(subject);
        driver.findElement(comments).sendKeys(comment);
       /* driver.findElement(submit_Button).click();
        driver.findElement(reset_Button).click();*/
    }
    public void submitFeedback() {
        driver.findElement(submit_Button).click();
    }
}
