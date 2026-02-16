package PAGES;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class REGISTER {

public WebDriver driver;
	
    //Register Your Account
	@FindBy(xpath = "//div[text()='My Account']")WebElement myaccount;
	@FindBy(xpath = "//a[contains(@href,'register')]")WebElement register;
	@FindBy(xpath = "//input[@placeholder='Full Name'][1]")WebElement name;
	@FindBy(xpath = "//input[@placeholder='Email Address'][1]")WebElement email;
	@FindBy(xpath = "//input[@placeholder='Enter 10 Digit Mobile No']")WebElement phone;
	@FindBy(xpath = "//button[text()='Submit']")WebElement Registersubmit;

	
	public REGISTER(WebDriver driver) {
		
		this.driver=driver;
		PageFactory.initElements(driver,this); //constructor
	}
	
	//Register details
	
	public void myaacount() {
		
		myaccount.click();
	}
	
    public void register() {
		
		register.click();
	}

	public void enter_name(String fname) {
		name.sendKeys(fname);
	}
	

	public void enter_email(String uname) {
		email.sendKeys(uname);
	}
	 
	public void enter_phone(String phoneno) {
	    phone.sendKeys(phoneno);
	}
	
	public void Registersubmit() {
		Registersubmit.click();
	}


	
}
