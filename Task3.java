package Task;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class Task3 {
	
	
	
	
	WebDriver driver;
	@BeforeMethod
	
	public void setup() {
		
		 driver = new ChromeDriver();
		driver.get("https://www.saucedemo.com");
		driver.findElement(By.id("user-name")).sendKeys("standard_user");
        driver.findElement(By.id("password")).sendKeys("secret_sauce");
        driver.findElement(By.id("login-button")).click();
	}

	 @AfterMethod
	    public void tearDown() {
	        driver.quit();
	    }

	    @Test(priority = 1)
	    public void addItemsToCartTest() {
	        driver.findElement(By.id("add-to-cart-sauce-labs-backpack")).click();
	        driver.findElement(By.id("add-to-cart-sauce-labs-bike-light")).click();
	        String count = driver.findElement(By.className("shopping_cart_badge")).getText();
	        Assert.assertEquals(count, "2");
	    }
		
		
	    @Test(priority = 2)
	    public void cartPageTest() {
	        driver.findElement(By.id("add-to-cart-sauce-labs-backpack")).click();
	        driver.findElement(By.id("add-to-cart-sauce-labs-bike-light")).click();
	        driver.findElement(By.className("shopping_cart_link")).click();

	        List<WebElement> items = driver.findElements(By.className("cart_item"));
	        Assert.assertEquals(items.size(), 2);

	        String names = driver.findElement(By.className("cart_list")).getText();
	        Assert.assertTrue(names.contains("Sauce Labs Backpack"));
	        Assert.assertTrue(names.contains("Sauce Labs Bike Light"));
	    }
		
		
	    @Test(priority = 3)
	    public void priceCalculationTest() throws InterruptedException {
	        driver.findElement(By.id("add-to-cart-sauce-labs-backpack")).click();
	        driver.findElement(By.id("add-to-cart-sauce-labs-bike-light")).click();
	        driver.findElement(By.className("shopping_cart_link")).click();
	        driver.findElement(By.id("checkout")).click();

	        driver.findElement(By.id("first-name")).sendKeys("Nandhini");
	        driver.findElement(By.id("last-name")).sendKeys("Nagaraj");
	        driver.findElement(By.id("postal-code")).sendKeys("600001");
	        driver.findElement(By.id("continue")).click();
	       // WebDriverWait wait1 = new WebDriverWait(driver, Duration.ofSeconds(20));
		
	        double subtotal = Double.parseDouble(driver.findElement(By.className("summary_subtotal_label"))
	                .getText().replace("Item total: $", ""));
	        double tax = Double.parseDouble(driver.findElement(By.className("summary_tax_label"))
	                .getText().replace("Tax: $", ""));
	        double total = Double.parseDouble(driver.findElement(By.className("summary_total_label"))
	                .getText().replace("Total: $", ""));

	        Assert.assertEquals(subtotal, 39.98);                              
	        Assert.assertEquals(Math.round((subtotal + tax) * 100) / 100.0, total);
	        driver.findElement(By.id("finish")).click();
		
		
		
		
		
		
		
		
		
	    }	
		
		
		
	}


