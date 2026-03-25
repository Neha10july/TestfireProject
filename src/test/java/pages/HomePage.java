package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class HomePage {

    WebDriver driver;

    // Constructor
    public HomePage(WebDriver driver) {
        this.driver = driver;
    }

    // Locator for Login button/link
    By loginLink = By.xpath("//a[@id='LoginLink']/child::font");
    By feedbackLink = By.id("HyperLink4");
    // (change locator as per your site)

    // Open home page
    public void openHomePage() {

        driver.get("http://altoro.testfire.net/");
    }

    // Click login and navigate to LoginPage
    public void clickLogin() {
        driver.findElement(loginLink).click();
    }
    public void clickFeedback() {
        driver.findElement(feedbackLink).click();
    }
}
