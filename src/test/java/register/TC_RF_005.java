package register;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.Test;

import Utils.CommonUtilities;

public class TC_RF_005 {
 
	@Test
   public void registeringAccountSelectingYesNewsletter() {
   WebDriver driver = new ChromeDriver();
   driver.manage().window().maximize();
   driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(3));
   driver.get("https://tutorialsninja.com/demo/");	
   driver.findElement(By.xpath("//span[text()=\"My Account\"]")).click();
   driver.findElement(By.linkText("Register")).click();
   driver.findElement(By.id("input-firstname")).sendKeys("Amit");
   driver.findElement(By.id("input-lastname")).sendKeys("yadav");
   driver.findElement(By.id("input-email")).sendKeys(CommonUtilities.generateBrandNewEmail());
   driver.findElement(By.id("input-telephone")).sendKeys("9807654321");
   driver.findElement(By.id("input-password")).sendKeys("12345");
   driver.findElement(By.id("input-confirm")).sendKeys("12345");
   driver.findElement(By.xpath("//input[@name='newsletter' and @value='1']")).click();
   driver.findElement(By.xpath( "//input[@name='agree']")).click();	
   driver.findElement(By.xpath("//input[@value='Continue']")).click();
   Assert.assertTrue(driver.findElement(By.xpath("//a[@class='list-group-item'][text()='Logout']")).isDisplayed());
   Assert.assertTrue(driver.findElement(By.xpath("//ul[@class='breadcrumb']//a[text()='Success']")).isDisplayed());
   String properDetailsOne = "Congratulations! Your new account has been successfully created!";
   String properDetailsTwo = "You can now take advantage of member privileges to enhance your online shopping experience with us.";
   String properDetailsThree = "If you have ANY questions about the operation of this online shop, please e-mail the store owner.";
   String properDetailsFour = "A confirmation has been sent to the provided e-mail address. If you have not received it within the hour, please ";
   Assert.assertTrue(driver.findElement(By.id("content")).getText().contains(properDetailsOne));
   Assert.assertTrue(driver.findElement(By.id("content")).getText().contains(properDetailsTwo));
   Assert.assertTrue(driver.findElement(By.id("content")).getText().contains(properDetailsThree));
   Assert.assertTrue(driver.findElement(By.id("content")).getText().contains(properDetailsFour));
   driver.findElement(By.xpath("//a[@class='btn btn-primary'][text()='Continue']")).click();
   Assert.assertTrue(driver.findElement(By.xpath("//div[@id='content']//child::h2")).getText().contains("My Account"));
   driver.findElement(By.xpath("//a[@class='list-group-item'][12]")).click();
   driver.findElement(By.xpath("//input[@type='radio' and @value='1']")).isSelected();
   driver.quit();
	}	
	
}


























