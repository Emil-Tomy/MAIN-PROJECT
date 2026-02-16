package PAGES;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class LOGOUT {

	public WebDriver driver;
	
    //Test case - Click account -> Click logout
	@FindBy(xpath = "//i[@class='navbar-tool-icon far fa-user lh22']")WebElement account;
	@FindBy(xpath = "//a[text()='Logout']")WebElement Logout;
	
	public LOGOUT(WebDriver driver) {
		
		this.driver=driver;
		PageFactory.initElements(driver,this); //constructor	
	}

	public void account() {
		account.click();
	}

	public void click() {
		Logout.click();
	}

}
