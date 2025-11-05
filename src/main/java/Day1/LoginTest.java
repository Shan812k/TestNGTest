package Day1;

import org.openqa.selenium.By;
import org.testng.Assert;
import org.testng.annotations.Test;

public class LoginTest extends BaseTest {

	@Test
	public void testValidLogin() {
		LoginPage loginPage = new LoginPage(driver);
		loginPage.login("shashank@gmail.com", "123456789");
		
		boolean isWelcomeVisible = driver.findElement(By.xpath("//*[@id=\"header_block\"]/span/div/font/font")).isDisplayed();
		Assert.assertTrue(isWelcomeVisible,"Access Facebook");

	}

}
