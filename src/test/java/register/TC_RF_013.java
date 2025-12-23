package register;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.Test;

public class TC_RF_013 {

	@Test
	public void verifyingAccountRisteringPageHavingPlaceholder() {

		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(3));
		driver.get("https://tutorialsninja.com/demo/index.php?route=common/home");
		driver.findElement(By.xpath("//a[@title='My Account']")).click();
		driver.findElement(By.linkText("Register")).click();

		WebElement firstNameFelid = driver.findElement(By.id("input-firstname"));
		String placeholderTextOne = firstNameFelid.getAttribute("placeholder");
		Assert.assertEquals(placeholderTextOne, "First Name");

		WebElement latNameField = driver.findElement(By.id("input-lastname"));
		String placeholderTextTwo = latNameField.getAttribute("placeholder");
		Assert.assertEquals(placeholderTextTwo, "Last Name");

		WebElement emailField = driver.findElement(By.id("input-email"));
		String placeholderTextThree = emailField.getAttribute("placeholder");
		Assert.assertEquals(placeholderTextThree, "E-Mail");

		WebElement telephoneField = driver.findElement(By.id("input-telephone"));
		String placeholderTextFour = telephoneField.getAttribute("placeholder");
		Assert.assertEquals(placeholderTextFour, "Telephone");

		WebElement passwordField = driver.findElement(By.id("input-password"));
		String placeholderTextFive = passwordField.getAttribute("placeholder");
		Assert.assertEquals(placeholderTextFive, "Password");

		WebElement passwordConfirmFeild = driver.findElement(By.id("input-confirm"));
		String placeholderTextSix = passwordConfirmFeild.getAttribute("placeholder");
		Assert.assertEquals(placeholderTextSix, "Password Confirm");

		driver.quit();

	}

}
