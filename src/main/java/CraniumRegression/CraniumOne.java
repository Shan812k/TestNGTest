package CraniumRegression;

import java.io.File;
import java.io.IOException;
import java.time.Duration;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.io.FileHandler;
import org.testng.annotations.Test;


public class CraniumOne {

	@Test
	public static void main(String[] args) throws InterruptedException, IOException {

		WebDriver driver = new ChromeDriver();

		driver.manage().window().maximize();

		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5000));

		driver.get("https://qa-empconnect.tavant.com");

		Thread.sleep(2000);
		
		String parentwindow = driver.getWindowHandle();
		
		System.out.println(parentwindow);
		
		driver.findElement(By.xpath("(//button[@type='button']//span)[1]")).click();
		
		Thread.sleep(8000);
		
		Set<String> handles = driver.getWindowHandles();
	    
	    for(String handle : handles ) {
	    	
	    	System.out.println(handles);
	    	if(!handle.equals(parentwindow)) {
	    		driver.switchTo().window(handle);
	    		driver.findElement(By.xpath("(//div[contains(@class,'table-cell text-left')])[1]")).click();
	    	}
	    }
		
		Thread.sleep(5000);

		
		driver.switchTo().window(parentwindow);
		
		// ********View Projects*********//
		
		driver.findElement(By.xpath("//*[@id=\"root\"]/main/div[3]/div/div/div[1]/div[1]/div[2]/div[1]")).click();

		driver.findElement(By.xpath("//*[@id=\"root\"]/main/div[3]/div/div/div[1]/div[2]/a[2]/button/span[1]")).click();
		
		driver.findElement(By.xpath("//*[@id=\"panel1a-content\"]/div/div/div[6]/button[2]/span[1]")).click();
		
		Thread.sleep(2000);
		
		TakesScreenshot takeScreenshot1 = (TakesScreenshot) driver;

		File src1 = takeScreenshot1.getScreenshotAs(OutputType.FILE);

		File dest1 = new File("C:\\drivers\\Manager-ViewProjects-1.png");

		FileHandler.copy(src1, dest1);

		Thread.sleep(2000);

		driver.findElement(By.xpath("//*[@id=\"MUIDataTableBodyRow-0\"]/td[1]/div/button/span[1]")).click();

		Thread.sleep(4000);

		TakesScreenshot takeScreenshot2 = (TakesScreenshot) driver;

		File src2 = takeScreenshot2.getScreenshotAs(OutputType.FILE);

		File dest2 = new File("C:\\drivers\\Manager-ViewProjects-2.png");

		FileHandler.copy(src2, dest2);

		Thread.sleep(2000);

		driver.findElement(By.xpath("//*[@id=\"root\"]/main/div[3]/div[2]/div[3]/div[3]/button/span[1]")).click();

		Thread.sleep(2000);

		// *******View Associates*******//

		driver.findElement(By.xpath("//*[@id=\"root\"]/main/button")).click();

		driver.findElement(By.xpath("//*[@id=\"root\"]/main/div[1]/div/nav/div[2]/div[2]/span")).click();

		driver.findElement(By.xpath("//*[@id=\"root\"]/main/div[1]/div/nav/div[3]/div/div/div/a[2]/div/div/span"))
				.click();

		driver.findElement(By.xpath("//*[@id=\"panel1a-content\"]/div/div/div[14]/button[2]/span[1]")).click();

		Thread.sleep(4000);

		TakesScreenshot takeScreenshot3 = (TakesScreenshot) driver;

		File src3 = takeScreenshot3.getScreenshotAs(OutputType.FILE);

		File dest3 = new File("C:\\drivers\\Manager-ViewAssociates.png");

		FileHandler.copy(src3, dest3);

		driver.findElement(By.xpath("//*[@id=\"root\"]/main/div[1]/div/nav/div[3]/div/div/div/a[1]/div/div/span"))
				.click();

		// ********Earmark******//

		Thread.sleep(4000);

		driver.findElement(By.xpath("//span[text()='Search']")).click();

		driver.findElement(By.xpath("//*[@id=\"root\"]/main/div[3]/div[2]/div/div[2]/div/div[1]/div/div/div[2]/div/div[1]/div[1]/div/div/input")).sendKeys("P0175");

		driver.findElement(By.xpath("(//input[@type='checkbox'])[2]")).click();

		driver.findElement(By.xpath("//*[@id=\"root\"]/main/div[4]/div/div[2]/button/span[1]")).click();

		driver.findElement(By.xpath("//*[@id=\"root\"]/main/div[3]/div[3]/div/div[2]/div[1]/div/div/div/div/button[2]"))
				.click();

		driver.findElement(By.xpath("//*[@id=\"account name-option-2\"]")).click();

		driver.findElement(By.xpath("//*[@id=\"root\"]/main/div[3]/div[3]/div/div[2]/div[2]/div/div/div/div/button[2]"))
				.click();

		driver.findElement(By.xpath("//*[@id=\"project name-option-0\"]")).click();

		driver.findElement(By.xpath("//*[@id=\"root\"]/main/div[3]/div[3]/div/div[2]/div[6]/div/div/div/div/button[2]"))
				.click();

		driver.findElement(By.xpath("//*[@id=\"manager-popup\"]")).click();

		driver.findElement(By.xpath("(//label[contains(.,'Prop.Alloc.Start Date *')]/following::input)[1]")).click();
		
		driver.findElement(By.xpath("//p[text()='20']")).click();
		
		driver.findElement(By.xpath("(//label[contains(.,'Prop.Alloc.End Date *')]/following::input)[1]")).click();
		
		driver.findElement(By.xpath("//p[text()='30']")).click();

		driver.findElement(By.xpath("//*[@id=\"MUIDataTableSelectCell-0\"]")).click();

		driver.findElement(By.xpath("//*[@id=\"root\"]/main/div[3]/div[3]/div/div[4]/button[2]/span[1]")).click();

		Thread.sleep(4000);

		TakesScreenshot takeScreenshot4 = (TakesScreenshot) driver;

		File src4 = takeScreenshot4.getScreenshotAs(OutputType.FILE);

		File dest4 = new File("C:\\drivers\\Manager-Earmark-Associates.png");

		FileHandler.copy(src4, dest4);
		
		//*****Unearmarked*****//
		
		driver.findElement(By.xpath("//span[text()='Earmarked Associates']")).click();
		
		driver.findElement(By.xpath("//span[text()='Search']")).click();
		
		driver.findElement(By.xpath("//input[@placeholder='Search']")).sendKeys("P0175");
		
		driver.findElement(By.xpath("(//input[@type='checkbox'])[2]")).click();
		
		driver.findElement(By.xpath("//span[text()='View Selected Associates']")).click();
		
		driver.findElement(By.id("primary-skill")).click();
		
		driver.findElement(By.xpath("//li[text()='Rejected']")).click();
		
		driver.findElement(By.xpath("//span[text()='Un-Earmark']")).click();
		
		driver.findElement(By.xpath("//span[text()='Yes']")).click();

       //******Deallocate*******//
		
		Thread.sleep(2000);

		driver.findElement(By.xpath("//*[@id=\"root\"]/main/div[1]/div/nav/div[3]/div/div/div/a[2]/div/div/span")).click();
		
		Thread.sleep(2000);

		driver.findElement(By.xpath("//*[@id=\"root\"]/main/div[3]/div/div[2]/div[1]/div[3]/div/button[2]/span[1]")).click();

		driver.findElement(By.xpath("//*[@id=\"panel1a-content\"]/div/div/div[12]/button[2]/span[1]")).click();

		Thread.sleep(4000);

		TakesScreenshot takeScreenshot5 = (TakesScreenshot) driver;

		File src5 = takeScreenshot5.getScreenshotAs(OutputType.FILE);

		File dest5 = new File("C:\\drivers\\Manager-Deallocate-screen.png");

		FileHandler.copy(src5, dest5);
		
		driver.findElement(By.xpath("//*[@id=\"root\"]/main/div[3]/div/div[2]/div[2]/div/div[2]/div/div/div/div[2]/div/div[1]/div/div/div/div[3]/div/div[1]/div[1]/div/div/input")).click();
		
		driver.findElement(By.xpath("//*[@id=\"root\"]/main/div[3]/div/div[2]/div[2]/div/div[2]/div/div/div/div[2]/div/div[1]/div/div/div/div[3]/div/div[1]/div[1]/div/div/input")).sendKeys("R0327");
		
		driver.findElement(By.xpath("(//input[@type='checkbox'])[2]")).click();
		
		driver.findElement(By.xpath("//*[@id=\"root\"]/main/div[3]/div/div[2]/div[2]/div/div[2]/div/div/div/div[2]/div/div[1]/div/div/div/div[3]/div/div[3]/table/tbody/tr[2]/td/div/div[2]/div/div[1]/span/label[3]")).click();
		
		driver.findElement(By.xpath("//*[@id=\"root\"]/main/div[3]/div/div[2]/div[2]/div/div[2]/div/div/div/div[2]/div/div[1]/div/div/div/div[3]/div/div[3]/table/tbody/tr[2]/td/div/div[2]/div/div[2]/div/div/div/input")).click();
		
		driver.findElement(By.xpath("//*[@id=\"root\"]/main/div[3]/div/div[2]/div[2]/div/div[2]/div/div/div/div[2]/div/div[1]/div/div/div/div[3]/div/div[3]/table/tbody/tr[2]/td/div/div[2]/div/div[2]/div/div/div/input")).sendKeys("abcdef");
		
		driver.findElement(By.xpath("//*[@id=\"root\"]/main/div[3]/div/div[2]/div[2]/div/div[2]/div/div/div/div[2]/div/div[1]/div/div/div/div[3]/div/div[3]/table/tbody/tr[2]/td/div/div[3]/div/div[1]/span/label[3]")).click();
		
		driver.findElement(By.xpath("//*[@id=\"root\"]/main/div[3]/div/div[2]/div[2]/div/div[2]/div/div/div/div[2]/div/div[1]/div/div/div/div[3]/div/div[3]/table/tbody/tr[2]/td/div/div[3]/div/div[2]/div/div/div/input")).click();
		
		driver.findElement(By.xpath("//*[@id=\"root\"]/main/div[3]/div/div[2]/div[2]/div/div[2]/div/div/div/div[2]/div/div[1]/div/div/div/div[3]/div/div[3]/table/tbody/tr[2]/td/div/div[3]/div/div[2]/div/div/div/input")).sendKeys("abcdef");
		
		driver.findElement(By.xpath("//*[@id=\"root\"]/main/div[3]/div/div[2]/div[2]/div/div[2]/div/div/div/div[2]/div/div[1]/div/div/div/div[4]/button[2]/span[1]")).click();
		
		Thread.sleep(4000);

		TakesScreenshot takeScreenshot6 = (TakesScreenshot) driver;

		File src6 = takeScreenshot6.getScreenshotAs(OutputType.FILE);

		File dest6 = new File("C:\\drivers\\Manager-Deallocate.png");

		FileHandler.copy(src6, dest6);
		
		//******Edit-Release Date*****//
		
		Thread.sleep(2000);
		
		driver.findElement(By.xpath("//*[@id=\"root\"]/main/div[3]/div/div[2]/div[2]/div/div[2]/div/div/div/div[1]/div[3]/div/button[2]/span[1]")).click();
		
		Thread.sleep(4000);

		TakesScreenshot takeScreenshot7 = (TakesScreenshot) driver;

		File src7 = takeScreenshot7.getScreenshotAs(OutputType.FILE);

		File dest7 = new File("C:\\drivers\\Manager-EditReleaseDate.png");

		FileHandler.copy(src7, dest7);
		
		driver.findElement(By.xpath("//*[@id=\"project name\"]")).click();
		
		driver.findElement(By.xpath("//*[@id=\"project name-option-0\"]")).click();
		
		driver.findElement(By.xpath("//*[@id=\"panel1a-content\"]/div/div/div[9]/button[2]/span[1]")).click();
		
		driver.findElement(By.xpath("//*[@id=\"root\"]/main/div[3]/div/div[2]/div[2]/div/div[2]/div/div/div/div[2]/div/div[2]/div/div/div/div[2]/div/div[1]/div[1]/div/div/input")).sendKeys("C0286");
		
		driver.findElement(By.xpath("//*[@id=\"MUIDataTableSelectCell-4\"]")).click();
		
		driver.findElement(By.xpath("(//div[@format='dd MMM yyyy']//div)[2]")).click();
		
		driver.findElement(By.xpath("//p[text()='27']")).click();
		
		Thread.sleep(4000);

		TakesScreenshot takeScreenshot8 = (TakesScreenshot) driver;

		File src8 = takeScreenshot8.getScreenshotAs(OutputType.FILE);

		File dest8 = new File("C:\\drivers\\Manager-EditReleaseDate-1.png");

		FileHandler.copy(src8, dest8);
		
		//******Leading-skill******//
		
		Thread.sleep(2000);
		
		driver.findElement(By.xpath("//*[@id=\"root\"]/main/div[3]/div/div[2]/div[1]/div[3]/div/button[3]/span[1]")).click();
		
		driver.findElement(By.xpath("//*[@id=\"root\"]/main/div[3]/div/div[2]/div[2]/div/div[3]/div/div/div/div/div[1]/div/div[1]/div[1]/div/div/input")).click();
		
		driver.findElement(By.xpath("//*[@id=\"root\"]/main/div[3]/div/div[2]/div[2]/div/div[3]/div/div/div/div/div[1]/div/div[1]/div[1]/div/div/input")).sendKeys("W0158");
		
		driver.findElement(By.xpath("(//input[@type='checkbox'])[2]")).click();
		
		driver.findElement(By.xpath("//*[@id=\"root\"]/main/div[4]/div/div[2]/button/span[1]")).click();
		
		driver.findElement(By.xpath("//*[@id=\"leadingSkill\"]")).click();
		
		driver.findElement(By.xpath("//*[@id=\"leadingSkill-option-1\"]")).click();
		
		driver.findElement(By.id("leadingSkillComments")).sendKeys("update skills");
		
		driver.findElement(By.xpath("//*[@id=\"root\"]/main/div[3]/div[3]/div[3]/button[2]/span[1]")).click();
		
		driver.findElement(By.xpath("/html/body/div[3]/div[3]/div/div[2]/button[2]/span[1]")).click();
		
		//***Repeat*****//
		
		driver.findElement(By.xpath("//*[@id=\"root\"]/main/div[3]/div/div[2]/div[2]/div/div[3]/div/div/div/div/div[1]/div/div[1]/div[1]/div/div/input")).sendKeys("W0158");
		
		driver.findElement(By.xpath("(//input[@type='checkbox'])[2]")).click();
		
		driver.findElement(By.xpath("//*[@id=\"root\"]/main/div[4]/div/div[2]/button/span[1]")).click();
		
		driver.findElement(By.xpath("//*[@id=\"leadingSkill\"]")).click();
		
		driver.findElement(By.xpath("//*[@id=\"leadingSkill-option-4\"]")).click();
		
		driver.findElement(By.id("leadingSkillComments")).sendKeys("update skills");
		
		driver.findElement(By.xpath("//*[@id=\"root\"]/main/div[3]/div[3]/div[3]/button[2]/span[1]")).click();
		
		driver.findElement(By.xpath("/html/body/div[3]/div[3]/div/div[2]/button[2]/span[1]")).click();

		Thread.sleep(4000);

		TakesScreenshot takeScreenshot9 = (TakesScreenshot) driver;

		File src9 = takeScreenshot9.getScreenshotAs(OutputType.FILE);

		File dest9 = new File("C:\\drivers\\Manager-Leadingskill-1.png");

		FileHandler.copy(src9, dest9);
		
		driver.findElement(By.xpath("//*[@id=\"root\"]/main/div[3]/div/div[2]/div[2]/div/div[3]/div/div/div/div/div[1]/div/div[1]/div[1]/div/div/input")).click();
		
		driver.findElement(By.xpath("//*[@id=\"root\"]/main/div[3]/div/div[2]/div[2]/div/div[3]/div/div/div/div/div[1]/div/div[1]/div[1]/div/div/input")).sendKeys("T0132");
		
		driver.findElement(By.xpath("(//input[@aria-invalid='false'])[2]")).click();
		
		driver.findElement(By.xpath("(//li[@aria-selected='false'])[1]")).click();
		
		driver.findElement(By.xpath("//input[@aria-invalid='true']")).sendKeys("updateskill");
		
		driver.findElement(By.xpath("//*[@id=\"root\"]/main/div[3]/div/div[2]/div[2]/div/div[3]/div/div/div/div/div[2]/button[2]/span[1]")).click();
		
		driver.findElement(By.xpath("/html/body/div[3]/div[3]/div/div[2]/button[2]/span[1]")).click();
		
		Thread.sleep(2000);
		
		//****Repeat****//
		
		driver.findElement(By.xpath("//*[@id=\"root\"]/main/div[3]/div/div[2]/div[2]/div/div[3]/div/div/div/div/div[1]/div/div[1]/div[1]/div/div/input")).click();
		
		driver.findElement(By.xpath("//*[@id=\"root\"]/main/div[3]/div/div[2]/div[2]/div/div[3]/div/div/div/div/div[1]/div/div[1]/div[1]/div/div/input")).sendKeys("T0132");
		
		driver.findElement(By.xpath("(//input[@aria-invalid='false'])[2]")).click();
		
		driver.findElement(By.xpath("(//li[@aria-selected='false'])[4]")).click();
		
		driver.findElement(By.xpath("//input[@aria-invalid='true']")).sendKeys("updateskill");
		
		driver.findElement(By.xpath("//*[@id=\"root\"]/main/div[3]/div/div[2]/div[2]/div/div[3]/div/div/div/div/div[2]/button[2]/span[1]")).click();
		
		driver.findElement(By.xpath("/html/body/div[3]/div[3]/div/div[2]/button[2]/span[1]")).click();
		Thread.sleep(4000);

		TakesScreenshot takeScreenshot10 = (TakesScreenshot) driver;

		File src10 = takeScreenshot10.getScreenshotAs(OutputType.FILE);

		File dest10 = new File("C:\\drivers\\Manager-LeadingSkill-2.png");

		FileHandler.copy(src10, dest10);
		
		//******Allocate-Switchover*****//
		
		Thread.sleep(2000);
		
		driver.findElement(By.xpath("//*[@id=\"root\"]/main/div[1]/div/nav/div[3]/div/div/div/a[4]/div/div/span")).click();
		
		driver.findElement(By.xpath("//*[@id=\"panel1a-content\"]/div/div/div[11]/button[2]/span[1]")).click();
		
		driver.findElement(By.xpath("//*[@id=\"root\"]/main/div[3]/div/div[2]/div[2]/div/div[1]/div/div/div[2]/div/div[1]/div[1]/div/div/input")).click();
		
		driver.findElement(By.xpath("//*[@id=\"root\"]/main/div[3]/div/div[2]/div[2]/div/div[1]/div/div/div[2]/div/div[1]/div[1]/div/div/input")).sendKeys("R0327");
		
		driver.findElement(By.xpath("(//input[@type='checkbox'])[2]")).click();
		
		driver.findElement(By.xpath("//*[@id=\"root\"]/main/div[4]/div/div[2]/button/span[1]")).click();
		
		driver.findElement(By.xpath("//*[@id=\"account name\"]")).click();
		
		driver.findElement(By.xpath("//*[@id=\"account name-option-0\"]")).click();
		
		driver.findElement(By.xpath("//*[@id=\"project name\"]")).click();
		
		driver.findElement(By.xpath("//*[@id=\"project name-option-0\"]")).click();
		
		driver.findElement(By.xpath("(//input[@type='checkbox'])[2]")).click();
		
		driver.findElement(By.xpath("//*[@id=\"location\"]")).click();
		
		driver.findElement(By.xpath("//*[@id=\"location-option-0\"]")).click();
		
		driver.findElement(By.xpath("//*[@id=\"workGroup\"]")).click();
		
		driver.findElement(By.xpath("//*[@id=\"workGroup-option-0\"]")).click();
		
		Thread.sleep(2000);
		
		driver.findElement(By.xpath("(//span[text()='Allocate'])[2]")).click();
		
		Thread.sleep(4000);

		TakesScreenshot takeScreenshot11 = (TakesScreenshot) driver;

		File src11 = takeScreenshot11.getScreenshotAs(OutputType.FILE);

		File dest11 = new File("C:\\drivers\\Manager-Allocate.png");

		FileHandler.copy(src11, dest11);
		
		//*****Earmarked-Resources****//
		
		Thread.sleep(2000);
		
		driver.findElement(By.xpath("//*[@id=\"root\"]/main/div[3]/div/div[2]/div[1]/div[3]/div/button[2]/span[1]")).click();
		
		driver.findElement(By.xpath("//*[@id=\"panel1a-content\"]/div/div/div[12]/button[2]/span[1]")).click();
		
		Thread.sleep(4000);
		
		TakesScreenshot takeScreenshot12 = (TakesScreenshot) driver;

		File src12 = takeScreenshot12.getScreenshotAs(OutputType.FILE);

		File dest12 = new File("C:\\drivers\\Manager-Earmarked-Associates.png");

		FileHandler.copy(src12, dest12);
		
		driver.findElement(By.xpath("//*[@id=\"root\"]/main/div[3]/div/div[2]/div[2]/div/div[2]/div/div/div[1]/div[1]/div[2]")).click();
		
		driver.findElement(By.xpath("//*[@id=\"panel1a-content\"]/div/fieldset/div/label[1]/span[1]/span[1]/input")).click();
		
		driver.findElement(By.xpath("//*[@id=\"panel1a-content\"]/div/div/div[12]/button[2]/span[1]")).click();
		
		Thread.sleep(4000);
		
		TakesScreenshot takeScreenshot13 = (TakesScreenshot) driver;

		File src13 = takeScreenshot13.getScreenshotAs(OutputType.FILE);

		File dest13 = new File("C:\\drivers\\Manager-Earmarked-Associates-2.png");

		FileHandler.copy(src13, dest13);
		
		//*****Requested-ND*******//
		
		Thread.sleep(5000);
		
		driver.findElement(By.xpath("//*[@id=\"root\"]/main/div[3]/div/div[2]/div[1]/div[3]/div/button[3]/span[1]")).click();
		
		driver.findElement(By.xpath("//*[@id=\"panel1a-content\"]/div/div[2]/button[2]/span[1]")).click();
		
		Thread.sleep(4000);
		
		TakesScreenshot takeScreenshot14 = (TakesScreenshot) driver;

		File src14 = takeScreenshot14.getScreenshotAs(OutputType.FILE);

		File dest14 = new File("C:\\drivers\\Manager-Requested-ND.png");

		FileHandler.copy(src14, dest14);
		
		driver.close();
		
	}

}
