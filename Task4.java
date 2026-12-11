package Task;

import java.time.Duration;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class Task4 {
	
	
	WebDriver driver;

    @BeforeMethod
    public void setup() {
        driver = new ChromeDriver();
    }
    
	@Test(priority = 1)
	public void dynamicLoadingTest() {
		
		
		//WebDriver driver = new ChromeDriver();
		driver.get("https://the-internet.herokuapp.com/dynamic_loading/1");
		driver.findElement(By.cssSelector("#start button")).click();
		 WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
	        WebElement finish = wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("finish")));
	        Assert.assertEquals(finish.getText(), "Hello World!");
	       
	}
	
	
	
	@Test(priority = 2)
	public void alerts() {
		
		driver.get("https://the-internet.herokuapp.com/javascript_alerts");

        // 1. JS Alert
        driver.findElement(By.xpath("//button[text()='Click for JS Alert']")).click();
        Alert alert = driver.switchTo().alert();
        alert.accept();
        Assert.assertEquals(driver.findElement(By.id("result")).getText(),
                "You successfully clicked an alert");	
	
	 // 2. JS  Dismiss

    driver.findElement(By.xpath("//button[text()='Click for JS Confirm']")).click();

    Alert confirm = driver.switchTo().alert();

    confirm.dismiss();

    Assert.assertEquals(
            driver.findElement(By.id("result")).getText(),
            "You clicked: Cancel"
    );
     	//3.JS prompt
	
	 driver.findElement(By.xpath("//button[text()='Click for JS Prompt']")).click();

     Alert prompt = driver.switchTo().alert();

     prompt.sendKeys("Nandhini");

     prompt.accept();

     Assert.assertEquals(
             driver.findElement(By.id("result")).getText(),
             "You entered: Nandhini");	 }
	
	
	
	
     @Test(priority = 3)
     public void multipleWindowsTest() {

         driver.get("https://the-internet.herokuapp.com/windows");

         String parentWindow = driver.getWindowHandle();

         driver.findElement(By.linkText("Click Here")).click();

         WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

         wait.until(ExpectedConditions.numberOfWindowsToBe(2));

         for (String window : driver.getWindowHandles()) {

             if (!window.equals(parentWindow)) {
                 driver.switchTo().window(window);
             }
         }

         String heading = driver.findElement(By.tagName("h3")).getText();

         Assert.assertEquals(heading, "New Window");

         driver.close();

         driver.switchTo().window(parentWindow);
     
	
	
	
	
	
	
	
}
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
}
	


