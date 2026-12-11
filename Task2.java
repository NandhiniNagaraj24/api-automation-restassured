package Task;

import java.awt.AWTException;
import java.awt.Robot;
import java.awt.Toolkit;
import java.awt.datatransfer.StringSelection;
import java.awt.event.KeyEvent;
import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.Test;

public class Task2 {
	@Test
	
	public static void main(String args[]) throws InterruptedException, AWTException {
		
		
		WebDriver driver = new ChromeDriver();
		driver.get("https://demoqa.com/automation-practice-form");
		
		
		driver.findElement(By.id("firstName")).sendKeys("Nandhini");
		driver.findElement(By.id("lastName")).sendKeys("nagaraj");
		driver.findElement(By.id("userEmail")).sendKeys("hexa32@gmail.com");
		driver.findElement(By.id("gender-radio-2")).click();
		driver.findElement(By.id("userNumber")).sendKeys("7099783465");
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		WebElement dob = wait.until(ExpectedConditions.presenceOfElementLocated(By.id("dateOfBirthInput")));
		((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView({block:'center'});", dob);
		((JavascriptExecutor) driver).executeScript("arguments[0].click();", dob);
		driver.findElement(By.xpath("//div[@class='react-datepicker__day react-datepicker__day--010']")).click();
		WebElement src = driver.findElement(By.id("subjectsInput"));
		//src.click();
		src.sendKeys("Maths");
		src.sendKeys(Keys.ENTER);
		driver.findElement(By.xpath("//input[@id='hobbies-checkbox-1']")).click();
		
		
		WebElement upload = driver.findElement(By.xpath("(//div[@class='col-md-9 col-sm-12'])[7]"));		
	    upload.click();
		
	    ((JavascriptExecutor) driver).executeScript("arguments[0].click();", upload);
	    Thread.sleep(2000); 

	    StringSelection path = new StringSelection("C:\\Users\\Dell\\Downloads\\empty_sheet.xlsx");
	    Toolkit.getDefaultToolkit().getSystemClipboard().setContents(path, null);

	    Robot robot = new Robot();
	    robot.keyPress(KeyEvent.VK_CONTROL);
	    robot.keyPress(KeyEvent.VK_V);
	    robot.keyRelease(KeyEvent.VK_V);
	    robot.keyRelease(KeyEvent.VK_CONTROL);
	    Thread.sleep(1000);
	    robot.keyPress(KeyEvent.VK_ENTER);
	    robot.keyRelease(KeyEvent.VK_ENTER);
	    driver.findElement(By.id("currentAddress")).sendKeys("3 cross road,123 bommnahalli");
	    
	    driver.findElement(By.id("react-select-3-input")).sendKeys("NCR", Keys.ENTER);
	    driver.findElement(By.id("react-select-4-input")).sendKeys("Delhi", Keys.ENTER);

	    WebDriverWait wait1 = new WebDriverWait(driver, Duration.ofSeconds(10));

	    WebElement element = wait1.until(
	        ExpectedConditions.elementToBeClickable(
	            By.xpath("//div[@class='text-right col-md-2 col-sm-12']")
	        )
	    );

	    ((JavascriptExecutor) driver).executeScript(
	        "arguments[0].scrollIntoView({block:'center'});", element
	    );

	    element.click();
	    
	   
	    driver.findElement(By.id("closeLargeModal")).click();
	  
}
	
	

		
		
		
}
