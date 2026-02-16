package PAGES;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class LOGIN {

	public WebDriver driver;
	// Locating
	@FindBy(xpath = "//div[text()='My Account']")WebElement account;
	// User Log-in
	@FindBy(xpath = "//input[@placeholder='Enter Email']")WebElement email;
	@FindBy(xpath = "//input[@placeholder='Enter Password']")WebElement password;
	@FindBy(xpath = "//button[text()='Submit']")WebElement Login;
	
	public LOGIN(WebDriver driver) {
		
		this.driver=driver;
		PageFactory.initElements(driver,this); //constructor	
	}
	
	
	public void account() {
		account.click();
	}
	
	public void enter_email(String e_mail) {
	      email.sendKeys(e_mail);
	}

	public void enter_password(String pass) {
		password.sendKeys(pass);
	}
	
	public void click() {
		Login.click();
	}




}
