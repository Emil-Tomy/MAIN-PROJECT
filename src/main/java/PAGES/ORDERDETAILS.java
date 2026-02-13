package PAGES;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class ORDERDETAILS {

	public WebDriver driver;
	
	//Test Case - Click Home -> Click My Orders  -> Click View button 
	
	@FindBy(xpath = "//a[text()='Home']")WebElement home;
	@FindBy(xpath = "//a[text()='My Orders']")WebElement myorders;
	@FindBy(xpath = "//a[text()='View'][1]")WebElement view;
	
	
public ORDERDETAILS(WebDriver driver) {
		
		this.driver=driver;
		PageFactory.initElements(driver,this); //constructor
	}

    public void home() {
    	home.click();
	}	

    public void myorders() {
    	myorders.click();
	}	
   
    public void view() {
    	view.click();
	}	
}
