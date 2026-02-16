package PAGES;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.Select;


public class CHECKOUT {

	
public WebDriver driver;
	
   //Test Case - Click on cart button -> click checkout -> click placeorder button 

    @FindBy(xpath = "//a[text()='Home']")WebElement home;
    @FindBy(xpath = "//i[contains(@class,'nav__cart-icon')]")WebElement mycart;
	@FindBy(xpath = "//a[@href='https://glitzindia.in/checkout']")WebElement checkout;
	
	@FindBy(xpath = "//input[@placeholder='Full Name']")WebElement name;
	@FindBy(xpath = "//input[@placeholder='House Name/ House Number']")WebElement housename;
	@FindBy(xpath = "//input[@placeholder='Street / Line / Road']")WebElement street;
	@FindBy(xpath = "//input[@placeholder='Area / Place']")WebElement place;
	@FindBy(xpath = "//input[@placeholder='Post Office']")WebElement postoffice;
	@FindBy(xpath = "//input[@placeholder='Pincode / Postal Code']")WebElement postcode;
	@FindBy(xpath = "//input[@placeholder='City']")WebElement city;
	@FindBy(xpath = "//input[@placeholder='District']")WebElement district;
	@FindBy(xpath = "//select[@id='ID_shipping_state']")WebElement state;
	@FindBy(xpath = "//input[@placeholder='Enter 10 Digit Mobile No']")WebElement phone;
	
	@FindBy(xpath = "//input[@value='Place Order' and @type='submit']")WebElement placeorder;
	
	public CHECKOUT(WebDriver driver) {
		
		this.driver=driver;
		PageFactory.initElements(driver,this); //constructor
	}
	
	public void home() {
		home.click();
	}
	
	public void mycart() {
		mycart.click();
	}
	
    public void checkout() {
		checkout.click();
	}
    
	public void name(String fname) {
		name.sendKeys(fname);
	}
	
	public void house(String hname) {
		housename.sendKeys(hname);
	}
	
	public void street(String sname) {
		street.sendKeys(sname);
	}
	
	public void place(String pname) {
		place.sendKeys(pname);
	}
	
	public void postoffice(String code) {
		postoffice.sendKeys(code);
	}
	
	public void postcode(String pcode) {
		postcode.sendKeys(pcode);
	}
	
	public void city(String cname) {
		city.sendKeys(cname);
	}
	
	public void district(String dname) {
		district.sendKeys(dname);
	}
	
	public void state() {
		state.click();
		Select s= new Select(state);
		s.selectByVisibleText("Kerala");
	       
	}
	
	public void enter_phone(String phoneno) {
	    phone.sendKeys(phoneno);
	}
	
    public void placeorder() {
		placeorder.click();
	}
	

}
