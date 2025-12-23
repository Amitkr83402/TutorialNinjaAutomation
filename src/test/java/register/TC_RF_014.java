package register;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.Test;

public class TC_RF_014 {

	WebDriver driver;
	@AfterMethod
	public void teardown() {
		driver.quit();	
	}
	@Test
	public void registeringAccountVerifyingMandatoryFeildMarkedWithRedStar() {

	    driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(3));
		driver.get("https://tutorialsninja.com/demo/");
		driver.findElement(By.xpath("//span[text()=\"My Account\"]")).click();
		driver.findElement(By.linkText("Register")).click();

		String expecteContent = "\"* \"";
		String expectedColor  = "rgb(255, 0, 0)";

		WebElement firstNameLabel = driver.findElement(By.cssSelector("label[for='input-firstname']"));
		WebElement lastNameLabel = driver.findElement(By.cssSelector("label[for='input-lastname']"));
		WebElement emailLabel = driver.findElement(By.cssSelector("label[for='input-email']"));
		WebElement telephoneLabel = driver.findElement(By.cssSelector("label[for='input-telephone']"));
		WebElement passwordLabel = driver.findElement(By.cssSelector("label[for='input-password']"));
		WebElement confirmPasswordLabel = driver.findElement(By.cssSelector("label[for='input-confirm']"));
		WebElement privacyLabel = driver.findElement(By.cssSelector("div[class='pull-right']"));
		
		JavascriptExecutor jse = (JavascriptExecutor) driver;

		String firstNameLabelContent = (String) jse.executeScript(
				"return window.getComputedStyle(arguments[0], '::before').getPropertyValue('content');",firstNameLabel);
		System.out.println(firstNameLabelContent);
		Assert.assertEquals(firstNameLabelContent, expecteContent);
		String firstNameLabelColor = (String) jse.executeScript("return window.getComputedStyle(arguments[0], '::before').getPropertyValue('color');",firstNameLabel);
		System.out.println(firstNameLabelColor);
		Assert.assertEquals(firstNameLabelColor, expectedColor);

		String lastNameLabelContent = (String) jse.executeScript(
				"return window.getComputedStyle(arguments[0], '::before').getPropertyValue('content');", lastNameLabel);
		Assert.assertEquals(lastNameLabelContent, expecteContent);
		String lastNameLabelColor = (String) jse.executeScript("return window.getComputedStyle(arguments[0], '::before').getPropertyValue('color');",firstNameLabel);
		Assert.assertEquals(lastNameLabelColor, expectedColor);

		String emailLabelContent = (String) jse.executeScript(
				"return window.getComputedStyle(arguments[0], '::before').getPropertyValue('content');", emailLabel);
		Assert.assertEquals(emailLabelContent, expecteContent);
		String emailLabelColor = (String) jse.executeScript("return window.getComputedStyle(arguments[0], '::before').getPropertyValue('color');",firstNameLabel);
		Assert.assertEquals(emailLabelColor, expectedColor);

		String telephoneLabelContent = (String) jse.executeScript(
				"return window.getComputedStyle(arguments[0], '::before').getPropertyValue('content');",telephoneLabel);
		Assert.assertEquals(telephoneLabelContent, expecteContent);
		String telephoneNameLabelColor = (String) jse.executeScript("return window.getComputedStyle(arguments[0], '::before').getPropertyValue('color');",firstNameLabel);
		Assert.assertEquals(telephoneNameLabelColor, expectedColor);

		String passwordLabelContent = (String) jse.executeScript(
				"return window.getComputedStyle(arguments[0], '::before').getPropertyValue('content');", passwordLabel);
		Assert.assertEquals(passwordLabelContent, expecteContent);
		String passwordLabelColor = (String) jse.executeScript("return window.getComputedStyle(arguments[0], '::before').getPropertyValue('color');",firstNameLabel);
		Assert.assertEquals(passwordLabelColor, expectedColor);

		String confirmPasswordLabelContent = (String) jse.executeScript(
				"return window.getComputedStyle(arguments[0], '::before').getPropertyValue('content');",confirmPasswordLabel);
		Assert.assertEquals(confirmPasswordLabelContent, expecteContent);
		String passwordConfirmLabelColor = (String) jse.executeScript("return window.getComputedStyle(arguments[0], '::before').getPropertyValue('color');",firstNameLabel);
		Assert.assertEquals(passwordConfirmLabelColor, expectedColor);
		
		String privacyLabelContent = (String) jse.executeScript(
				"return window.getComputedStyle(arguments[0], '::before').getPropertyValue('content');",privacyLabel);
		Assert.assertEquals(privacyLabelContent, expecteContent);
		String privacyLabelColor = (String) jse.executeScript("return window.getComputedStyle(arguments[0], '::before').getPropertyValue('color');",firstNameLabel);
		Assert.assertEquals(privacyLabelColor, expectedColor);

		
	}

}
