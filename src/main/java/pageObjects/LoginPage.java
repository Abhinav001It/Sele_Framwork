package pageObjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class LoginPage {
WebDriver driver;
public LoginPage(WebDriver driver) {
	this.driver=driver;
	PageFactory.initElements(driver, this);
}
@FindBy(id="input-email")
WebElement emailField;
@FindBy(id="input-password")
WebElement passwordField;
@FindBy(xpath="//input[@value='Login']")
WebElement LoginButton;
public void EnterGmail(String gmail) {
	emailField.sendKeys(gmail);
}
public void EnterPassword(String pasword) {
	passwordField.sendKeys(pasword);
}
public void ClickloginButton() {
	LoginButton.click();
}
}
