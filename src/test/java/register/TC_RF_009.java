package register;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.Test;

public class TC_RF_009 {

	@Test
	public void registeringAccountExistingUser() {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(3));
		driver.get("https://tutorialsninja.com/demo/");
		driver.findElement(By.xpath("//span[text()=\"My Account\"]")).click();
		driver.findElement(By.linkText("Register")).click();
		driver.findElement(By.id("input-firstname")).sendKeys("Amit");
		driver.findElement(By.id("input-lastname")).sendKeys("yadav");
		driver.findElement(By.id("input-email")).sendKeys("amitkryadav@gmail.com");
		driver.findElement(By.id("input-telephone")).sendKeys("9807654321");
		driver.findElement(By.id("input-password")).sendKeys("12345");
		driver.findElement(By.id("input-confirm")).sendKeys("12345");
		driver.findElement(By.xpath("//input[@name='agree']")).click();
		driver.findElement(By.xpath("//input[@value='Continue']")).click();
		String properWarningMessage = "Warning: E-Mail Address is already registered!";
		Assert.assertTrue(driver.findElement(By.xpath("//div[text()='Warning: E-Mail Address is already registered!']"))
				.getText().contains(properWarningMessage));
		driver.quit();
	}

}
