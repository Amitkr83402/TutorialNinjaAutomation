package register;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.Test;

public class TC_RF_004 {
 
	@Test
	public void registeringAccountWithNoMandatoryFeilds() {
	
		WebDriver driver = new ChromeDriver();
		driver.get("https://tutorialsninja.com/demo/");
		driver.get("https://tutorialsninja.com/demo/");	
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(3));
		driver.manage().window().maximize();
		   driver.findElement(By.xpath("//span[text()=\"My Account\"]")).click();
		   driver.findElement(By.linkText("Register")).click();
		   driver.findElement(By.xpath("//input[@value='Continue']")).click();
		   String properWarningMessageOne = "Warning: You must agree to the Privacy Policy!";
		   String properWarningMessageTwo = "First Name must be between 1 and 32 characters!";
		   String properWarningMessageThree = "Last Name must be between 1 and 32 characters!";
		   String properWarningMessageFour = "E-Mail Address does not appear to be valid!";
		   String properWarningMessageFive = "Telephone must be between 3 and 32 characters!";
		   String properWarningMessageSix = "Password must be between 4 and 20 characters!";
		   Assert.assertTrue(driver.findElement(By.xpath("//div[@class='alert alert-danger alert-dismissible']")).getText().contains(properWarningMessageOne));
           Assert.assertTrue(driver.findElement(By.xpath("//input[@id='input-firstname']/following-sibling::div")).getText().contains(properWarningMessageTwo));
           Assert.assertTrue(driver.findElement(By.xpath("//input[@id='input-lastname']/following-sibling::div")).getText().contains(properWarningMessageThree));
           Assert.assertTrue(driver.findElement(By.xpath("//input[@id='input-email']/following-sibling::div")).getText().contains(properWarningMessageFour));
           Assert.assertTrue(driver.findElement(By.xpath("//input[@id='input-telephone']/following-sibling::div")).getText().contains(properWarningMessageFive));
           Assert.assertTrue(driver.findElement(By.xpath("//input[@id='input-password']/following-sibling::div")).getText().contains(properWarningMessageSix));
           driver.quit();
		   
		   
		   
	}
}
