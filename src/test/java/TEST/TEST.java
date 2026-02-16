package TEST;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.AfterTest;
import org.testng.annotations.Test;

import BASE.BASE;
import PAGES.CHECKOUT;
import PAGES.LOGIN;
import PAGES.LOGOUT;
import PAGES.ORDERDETAILS;
import PAGES.REGISTER;
import PAGES.SHOPBYCATEGORY;


public class TEST extends BASE{
	
	//REGISTER PAGE
	@Test(priority=0)
	public void test() throws InterruptedException {
		
		  driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		  WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));
		  
		  test = extent.createTest("Registration page verification");
	      REGISTER r = new REGISTER(driver);
	      r.myaacount();
	      r.register();
	      r.enter_name("EMIL");
	      r.enter_email("emiltomy97@gmail.com");
	      r.enter_phone("9074384124");
	      
	      boolean RegisterButton = driver.findElement(By.xpath("//button[text()='Submit']")).isEnabled();
	      Assert.assertTrue(RegisterButton, "Register button is enabled");
	      
	      r.Registersubmit();
	}
	
	//LOGIN PAGE
	@Test(priority=1)
	public void test1() {
		
	      driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
          WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));
          
          test = extent.createTest("Login page verification");
          LOGIN l = new LOGIN(driver);
          
          String expectedtitle = "User Signup | GlitzIndia Fashions"; 
  		  String actualtitle = driver.getTitle();
  		  Assert.assertEquals(actualtitle , expectedtitle,"Page title match");
  		  
          l.account();
          l.enter_email("emiltomy97@gmail.com");
          l.enter_password("emilakku");
          l.click();
 
    }
	
    //SHOP BY CATEGORY
	@Test(priority = 2)
	public void test2() throws InterruptedException {
		
		  driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
	      WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));
	      
	      test = extent.createTest("Shop by category page verification");
	      SHOPBYCATEGORY s = new SHOPBYCATEGORY(driver);
	      s.home();
	      s.category();
	      s.search();
	      Thread.sleep(2000);
	      s.product();
	      
	      boolean button = driver.findElement(By.xpath("//button[@id='btn-cart-add']")).isDisplayed();
		  Assert.assertTrue(button,"button is displayed");
		  
	      s.addtocart();
	      
	}
	
    //CHECKOUT PAGE
	@Test(priority = 3)
	public void test3() throws InterruptedException {
		
		  driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
	      WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));
	      
	      test = extent.createTest("Checkout page verification");
	      CHECKOUT c = new CHECKOUT(driver);
	      c.home();
	      c.mycart();
	      
//	      c.name("EMIL");
//	      c.house("Kizhakkekkuttu");
//	      c.street("Karette");
//	      c.place("Kallara");
//	      c.postoffice("Vamanapuram");
//	      c.postcode("653456");
	      JavascriptExecutor js = (JavascriptExecutor) driver;
	      js.executeScript("window.scrollBy(0,300)");
//	      c.city("Venjaramode");
//	      c.district("TVM");
//	      c.state();
//	      c.enter_phone("9074384123")
	      
	      
	      WebElement button = driver.findElement(By.xpath("//a[@href='https://glitzindia.in/checkout']"));
	      String expected = "Checkout";
		  String actual = button.getText();
		  Assert.assertEquals(actual , expected ,"text matched");
		  
	      c.checkout();
	      Thread.sleep(1000);
	      c.placeorder();
	      driver.navigate().back();
	      
	}
	
	//ORDER DETAILS PAGE
	@Test(priority = 4)
	public void test4() throws InterruptedException {
		
	      driver.navigate().to("https://glitzindia.in/user-home");
	      driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
          WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));
          
          test = extent.createTest("Order Details page verification");
          
          ORDERDETAILS o = new ORDERDETAILS(driver);
          o.myorders();
          
          String expected = "https://glitzindia.in/user-orders";
		  String actual = driver.getCurrentUrl();
		  Assert.assertEquals(actual, expected,"url is matching");
		  
	      o.view();
	    
	      JavascriptExecutor js = (JavascriptExecutor) driver;
          js.executeScript("window.scrollBy(0,100)");
	      Thread.sleep(1000);
	}
	
	
	//LOGOUT PAGE
	@Test(priority = 5)
	public void test5() throws InterruptedException {
          
		  driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
	      WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));
	      
	      test = extent.createTest("Logout page verification");
	      LOGOUT l = new LOGOUT(driver);
	      l.account();
	      l.click();
	}
	
	@AfterTest
	public void end()
	{
		extent.flush();
		driver.quit();
	}
}
