package PAGES;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class SHOPBYCATEGORY {

public WebDriver driver;

 //Test Case - shop by category -> click saree -> click  add to cart button 
	
	@FindBy(xpath = "//a[text()='Home']")WebElement home;
	@FindBy(xpath = "//a[text()='Shop by Category']")WebElement category;
	@FindBy(xpath = "//a[text()='Sarees']")WebElement search;
	@FindBy(xpath = "//img[@src='https://glitzindia.in/manage/uploads/products/thumb/b016577db7b0c7eed574f8e9f7d422f5.webp']")WebElement product;
	@FindBy(xpath = "//button[@id='btn-cart-add']")WebElement addtocart;
	
	public SHOPBYCATEGORY(WebDriver driver) {
		
		this.driver=driver;
		PageFactory.initElements(driver,this); //constructor
	}
	
	public void home() {
		home.click();
	}
	
	public void category() {
		Actions act = new Actions(driver);
		act.moveToElement(category);
		act.build().perform();
	}
	
	public void search() {
		search.click();
	}
	
	public void product() {
		product.click();
	}
	
	public void addtocart() {
		addtocart.click();
	}
	

}
