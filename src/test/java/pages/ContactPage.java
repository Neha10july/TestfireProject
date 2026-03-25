package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class ContactPage {
    WebDriver driver;
    public ContactPage(WebDriver driver){
        this.driver = driver;
    }
    By onlineform = By.xpath("//a[@href='feedback.jsp']");
    public void openContactPage(){
        driver.get("http://www.testfire.net/index.jsp?content=inside_contact.htm");
    }

    public void clickOnlineForm(){
        driver.findElement(onlineform).click();
    }
}
