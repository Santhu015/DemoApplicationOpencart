package pageobjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class MyAccountPage extends BasePage {

	public MyAccountPage(WebDriver driver) {
		super(driver);
		// TODO Auto-generated constructor stub
	}

	@FindBy(xpath = "//h2[normalize-space()='My Account']")
	WebElement myAccount;
	@FindBy(xpath = "//a[@class='list-group-item'][normalize-space()='Logout']")
	WebElement logout;
	@FindBy(xpath = "//a[@class='list-group-item'][normalize-space()='Login']")
	WebElement login;

	public boolean ismyAccountexist() {
		return myAccount.isDisplayed();
	}

	public void clicklogout() {
		logout.click();
	}

	public void clicklogin() {
		login.click();
	}
}
