package CraniumRegression;

import java.awt.AWTException;
import java.awt.Robot;
import java.awt.event.KeyEvent;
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
import org.testng.asserts.Assertion;
import org.testng.asserts.SoftAssert;

public class CraniumTwo {

	@Test
	public static void main(String[] args) throws InterruptedException, IOException, AWTException {

		WebDriver driver = new ChromeDriver();

		driver.manage().window().maximize();

		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5000));

		driver.get("https://dev-empconnect.tavant.com/");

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
		
		driver.findElement(By.xpath("//*[@id=\"root\"]/main/button")).click();
		
		driver.findElement(By.xpath("//*[@id=\"root\"]/main/div[1]/div/nav/div[2]/div[2]/span")).click();
 
		
		
	//*****Work-group****//
	
	Thread.sleep(2000);
	
	driver.findElement(By.xpath("//*[@id=\"root\"]/main/div[1]/div/nav/div[3]/div/div/div/a[3]/div/div/span")).click();
	
	driver.findElement(By.xpath("//*[@id=\"root\"]/main/div[3]/div/div[2]/div[3]/div/button[5]/span[1]")).click();
	
	Thread.sleep(2000);
	
	driver.findElement(By.xpath("//*[@id=\"root\"]/main/div[3]/div/div[3]/div/div[5]/div/div/div/div[1]/div/div/div/div/div/div/button[2]")).click();
	
	driver.findElement(By.xpath("//*[@id=\"employee\"]")).sendKeys("W0158");
	
	driver.findElement(By.xpath("//*[@id=\"employee-option-0\"]/div")).click();
	
	driver.findElement(By.xpath("(//input[@type='checkbox'])[2]")).click();
	
	driver.findElement(By.xpath("//*[@id=\"reportingWorkgroup\"]")).click();
	
	driver.findElement(By.xpath("//*[@id=\"reportingWorkgroup-option-0\"]")).click();
	
	driver.findElement(By.xpath("//*[@id=\"root\"]/main/div[3]/div/div[3]/div/div[5]/div/div/div/div[3]/button[2]/span[1]")).click();
	
	Thread.sleep(4000);
	
	TakesScreenshot takeScreenshot15 = (TakesScreenshot) driver;

	File src15 = takeScreenshot15.getScreenshotAs(OutputType.FILE);

	File dest15 = new File("C:\\drivers\\Manager-WorkGroup.png");

	FileHandler.copy(src15, dest15);
	
	//******Change-GDM****//
	
	Thread.sleep(2000);
	
    driver.findElement(By.xpath("//*[@id=\"root\"]/main/div[3]/div/div[2]/div[3]/div/button[1]/span[1]")).click();
	
	driver.findElement(By.xpath("//*[@id=\"vertical\"]")).click();
	
	driver.findElement(By.xpath("//*[@id=\"vertical-option-0\"]")).click();
	
	Thread.sleep(2000);
	
	driver.findElement(By.xpath("//*[@id=\"subvertical\"]")).click();
	
	driver.findElement(By.xpath("//li[text()='Banktech']")).click();
	
	Thread.sleep(2000);
	
	driver.findElement(By.xpath("//*[@id=\"account name\"]")).click();
	
	driver.findElement(By.xpath("//*[@id=\"account name-option-0\"]")).click();
	
	Thread.sleep(2000);
	
	driver.findElement(By.xpath("//*[@id=\"project name\"]")).click();
	
	driver.findElement(By.xpath("//*[@id=\"project name-option-0\"]")).click();
	
	Thread.sleep(2000);
	
	driver.findElement(By.xpath("//*[@id=\"root\"]/main/div[3]/div/div[3]/div/div[1]/div/div/div/div[1]/div[5]/button[2]/span[1]")).click();
	
	driver.findElement(By.xpath("(//label[contains(.,'Project Name *')]/following::input)[2]")).click();
	
	driver.findElement(By.xpath("(//input[@aria-invalid='false'])[5]")).sendKeys("B0044");
	
	driver.findElement(By.xpath("(//div[text()='Krishnan PP'])[2]")).click();
	
	driver.findElement(By.xpath("//*[@id=\"root\"]/main/div[3]/div/div[3]/div/div[1]/div/div/div/div[3]/button[2]/span[1]")).click();

	Thread.sleep(4000);
	
	TakesScreenshot takeScreenshot16 = (TakesScreenshot) driver;

	File src16 = takeScreenshot16.getScreenshotAs(OutputType.FILE);

	File dest16 = new File("C:\\drivers\\Manager-ChangeGDM.png");

	FileHandler.copy(src16, dest16);
	
	//*******Change-Manager*****//
	
	Thread.sleep(2000);
	
	driver.findElement(By.xpath("//*[@id=\"root\"]/main/div[3]/div/div[2]/div[3]/div/button[2]/span[1]")).click();
	
	driver.findElement(By.xpath("//*[@id=\"vertical\"]")).click();
	
	driver.findElement(By.xpath("//*[@id=\"vertical-option-0\"]")).click();
	
	Thread.sleep(2000);
	
	driver.findElement(By.xpath("//*[@id=\"subvertical\"]")).click();
	
	driver.findElement(By.xpath("//li[text()='Banktech']")).click();
	
	Thread.sleep(2000);
	
	driver.findElement(By.xpath("//*[@id=\"account name\"]")).click();
	
	driver.findElement(By.xpath("//*[@id=\"account name-option-0\"]")).click();
	
	Thread.sleep(2000);
	
	driver.findElement(By.xpath("//*[@id=\"project name\"]")).click();
	
	driver.findElement(By.xpath("//*[@id=\"project name-option-0\"]")).click();
	
	driver.findElement(By.xpath("//span[text()='Search']")).click();
	
//	Robot r1 = new Robot();
//	
//	for (int i = 0; i < 9; i++) {
//
//		r1.keyPress(KeyEvent.VK_TAB);
//		r1.keyRelease(KeyEvent.VK_TAB);
//
//	}
//
//	r1.keyPress(KeyEvent.VK_ENTER);
//	r1.keyRelease(KeyEvent.VK_ENTER);
	
	driver.findElement(By.xpath("(//button[@class='MuiButtonBase-root MuiIconButton-root'])[2]")).click();
	
	driver.findElement(By.xpath("//*[@id=\"reportingDevManagerName\"]")).click();
	
	driver.findElement(By.xpath("(//input[@aria-invalid='false'])[5]")).sendKeys("R0486");
	
	driver.findElement(By.xpath("(//div[text()='Ashwini Joshi'])[2]")).click();
	
	Thread.sleep(2000);
	
	driver.findElement(By.xpath("//span[text()='Save']")).click();

	Thread.sleep(4000);
	
	TakesScreenshot takeScreenshot17 = (TakesScreenshot) driver;

	File src17 = takeScreenshot17.getScreenshotAs(OutputType.FILE);

	File dest17 = new File("C:\\drivers\\Manager-ChangeManager.png");

	FileHandler.copy(src17, dest17);
	
	//*******Reporting-Manager*****//
	
	Thread.sleep(2000);
	
	driver.findElement(By.xpath("//*[@id=\"root\"]/main/div[3]/div/div[2]/div[3]/div/button[3]/span[1]")).click();
	
	driver.findElement(By.xpath("//*[@id=\"employee\"]")).sendKeys("W0111");
	
	driver.findElement(By.xpath("//div[text()='Chandrakanti Bal']")).click();
	
	driver.findElement(By.xpath("//*[@id=\"reportingManagerName\"]")).sendKeys("C0017");
	
	driver.findElement(By.xpath("(//div[text()='Barkha Pande'])[2]")).click();
	
	driver.findElement(By.xpath("//*[@id=\"root\"]/main/div[3]/div/div[3]/div/div[3]/div/div/div/div[2]/div/div[1]/div/div/div/div[3]/button[2]/span[1]")).click();

	Thread.sleep(4000);
	
	TakesScreenshot takeScreenshot18 = (TakesScreenshot) driver;

	File src18 = takeScreenshot18.getScreenshotAs(OutputType.FILE);

	File dest18 = new File("C:\\drivers\\Manager-ByEmployee.png");

	FileHandler.copy(src18, dest18);
	
	driver.findElement(By.xpath("//*[@id=\"root\"]/main/div[3]/div/div[3]/div/div[3]/div/div/div/div[1]/div[3]/div/button[2]/span[1]")).click();
	
	driver.findElement(By.xpath("//*[@id=\"manager\"]")).sendKeys("C0017");
	
	driver.findElement(By.xpath("//div[text()='Barkha Pande']")).click();
	
	driver.findElement(By.xpath("//*[@id=\"root\"]/main/div[3]/div/div[3]/div/div[3]/div/div/div/div[2]/div/div[2]/div/div/div/div[2]/div[1]/div[1]/div/div/input")).sendKeys("W0111");
	
	driver.findElement(By.xpath("(//input[@type='checkbox'])[2]")).click();
	
	driver.findElement(By.xpath("//*[@id=\"reportingManagerName\"]")).sendKeys("C0017");
	
	driver.findElement(By.xpath("//div[text()='Barkha Pande']")).click();
	
	driver.findElement(By.xpath("//*[@id=\"root\"]/main/div[3]/div/div[3]/div/div[3]/div/div/div/div[2]/div/div[2]/div/div/div/div[3]/button[2]/span[1]")).click();

	Thread.sleep(4000);
	
	TakesScreenshot takeScreenshot19 = (TakesScreenshot) driver;

	File src19 = takeScreenshot19.getScreenshotAs(OutputType.FILE);

	File dest19 = new File("C:\\drivers\\Manager-ByManager.png");

	FileHandler.copy(src19, dest19);
	
	//*****Allocation-Manager*****//
	
	Thread.sleep(2000);
	
	driver.findElement(By.xpath("//*[@id=\"root\"]/main/div[3]/div/div[2]/div[3]/div/button[4]/span[1]")).click();
	
	driver.findElement(By.xpath("//*[@id=\"employee\"]")).sendKeys("W0111");
	
	driver.findElement(By.xpath("//div[text()='Chandrakanti Bal']")).click();
	
	driver.findElement(By.xpath("//*[@id=\"allocationManagerName\"]")).click();
	
	driver.findElement(By.id("allocationManagerName-option-0")).click();
	
	driver.findElement(By.xpath("//*[@id=\"root\"]/main/div[3]/div/div[3]/div/div[4]/div/div/div/div[2]/div/div[1]/div/div/div/div[3]/button[2]/span[1]")).click();
	
	Thread.sleep(4000);
	
	TakesScreenshot takeScreenshot20 = (TakesScreenshot) driver;

	File src20 = takeScreenshot20.getScreenshotAs(OutputType.FILE);

	File dest20 = new File("C:\\drivers\\Manager-ByEmployee.png");

	FileHandler.copy(src20, dest20);
	
	driver.findElement(By.xpath("//*[@id=\"root\"]/main/div[3]/div/div[3]/div/div[4]/div/div/div/div[1]/div[3]/div/button[2]/span[1]")).click();
	
	driver.findElement(By.xpath("//*[@id=\"vertical\"]")).click();
	
	driver.findElement(By.xpath("//*[@id=\"vertical-option-1\"]")).click();
	
	Thread.sleep(2000);
	
	driver.findElement(By.xpath("//*[@id=\"subvertical\"]")).click();
	
	driver.findElement(By.xpath("//li[text()='eBusiness']")).click();
	
	Thread.sleep(2000);
	
	driver.findElement(By.xpath("//*[@id=\"account name\"]")).click();
	
	driver.findElement(By.xpath("//*[@id=\"account name-option-0\"]")).click();
	
	Thread.sleep(2000);
	
	driver.findElement(By.xpath("//*[@id=\"project name\"]")).click();
	
	driver.findElement(By.xpath("//*[@id=\"project name-option-0\"]")).click();
	
	driver.findElement(By.xpath("//span[text()='Search']")).click();
	
	driver.findElement(By.id("allocationManagerName")).click();
	
	driver.findElement(By.id("allocationManagerName-option-0")).click();
	
	driver.findElement(By.xpath("//*[@id=\"root\"]/main/div[3]/div/div[3]/div/div[4]/div/div/div/div[2]/div/div[2]/div/div/div/div[3]/button[2]/span[1]")).click();

    Thread.sleep(4000);
	
	TakesScreenshot takeScreenshot21 = (TakesScreenshot) driver;

	File src21 = takeScreenshot21.getScreenshotAs(OutputType.FILE);

	File dest21 = new File("C:\\drivers\\Manager-ByProject.png");

	FileHandler.copy(src21, dest21);
	
	//******Bench-Updates******//
	
	Thread.sleep(2000);
	
	driver.findElement(By.xpath("//*[@id=\"root\"]/main/div[1]/div/nav/div[3]/div/div/div/a[6]/div/div/span")).click();
	
    driver.findElement(By.xpath("//*[@id=\"panel1a-content\"]/div/div[2]/button[2]/span[1]")).click();
    
    driver.findElement(By.xpath("//*[@id=\"root\"]/main/div[3]/div/div[4]/div/div[1]/div[1]/div/div/input")).sendKeys("P0322");
    
    driver.findElement(By.xpath("(//input[@type='checkbox'])[2]")).click();
    
    driver.findElement(By.xpath("(//input[@aria-invalid='false'])[6]")).sendKeys("abc");
    
    driver.findElement(By.xpath("(//div[contains(@class,'MuiSelect-root MuiSelect-select')])[1]")).click();
     
    driver.findElement(By.xpath("(//li[@aria-disabled='false'])[2]")).click();
    
    driver.findElement(By.xpath("(//input[@aria-invalid='false'])[7]")).sendKeys("efg");
    
    driver.findElement(By.xpath("(//div[contains(@class,'MuiSelect-root MuiSelect-select')])[2]")).click();
    
    driver.findElement(By.xpath("(//li[@aria-disabled='false'])[3]")).click();
    
    driver.findElement(By.xpath("(//input[@aria-invalid='false'])[8]")).sendKeys("ijk");
    
    driver.findElement(By.xpath("(//div[contains(@class,'MuiSelect-root MuiSelect-select')])[3]")).click();
    
    driver.findElement(By.xpath("(//li[@aria-disabled='false'])[5]")).click();
	
    driver.findElement(By.xpath("//*[@id=\"root\"]/main/div[3]/div/div[5]/button[1]/span[1]")).click();	

    Thread.sleep(4000);
	
	TakesScreenshot takeScreenshot22 = (TakesScreenshot) driver;

	File src22 = takeScreenshot22.getScreenshotAs(OutputType.FILE);

	File dest22 = new File("C:\\drivers\\Manager-BenchUpdates.png");

	FileHandler.copy(src22, dest22);
	
	//*****Backdated-Allocation*****//
	
	Thread.sleep(5000);
	
	driver.findElement(By.xpath("//*[@id=\"root\"]/main/div[1]/div/nav/div[3]/div/div/div/a[5]/div/div/span")).click();
	
	Thread.sleep(3000);
	
	driver.findElement(By.xpath("//*[@id=\"root\"]/main/div[3]/div/div[2]/div[1]/div[3]/div/button[1]/span[1]")).click();
	
	driver.findElement(By.id("project name")).click();
	
	driver.findElement(By.id("project name-option-3")).click();
	
	driver.findElement(By.xpath("//*[@id=\"root\"]/main/div[3]/div/div[2]/div[2]/div/div[1]/div/div/div/div[1]/div[6]/button[1]/span[1]")).click();
	
	Thread.sleep(3000);
		
	driver.findElement(By.xpath("//*[@id=\"root\"]/main/div[3]/div/div[2]/div[1]/div[3]/div/button[3]/span[1]")).click();

	driver.findElement(By.xpath("//*[@id=\"root\"]/main/div[3]/div/div[2]/div[2]/div/div[3]/div/div/div/div[1]/div[3]/button[1]/span[1]")).click();
	
	Thread.sleep(4000);
	
	TakesScreenshot takeScreenshot23 = (TakesScreenshot) driver;

	File src23 = takeScreenshot23.getScreenshotAs(OutputType.FILE);

	File dest23 = new File("C:\\drivers\\Manager-Backdated-Allocation.png");

	FileHandler.copy(src23, dest23);
	
	//******Report******//
	
	Thread.sleep(2000);
	
	driver.findElement(By.xpath("//span[text()='Reports']")).click();
	
	driver.findElement(By.xpath("//span[text()='Allocation']")).click();
	
	driver.findElement(By.xpath("//*[@id=\"panel1a-content\"]/div/div[2]/button[2]/span[1]")).click();
	
	Thread.sleep(4000);
	
	TakesScreenshot takeScreenshot24 = (TakesScreenshot) driver;

	File src24 = takeScreenshot24.getScreenshotAs(OutputType.FILE);

	File dest24 = new File("C:\\drivers\\Manager-Allocation-Report-1.png");

	FileHandler.copy(src24, dest24);
	
	driver.findElement(By.xpath("//*[@id=\"root\"]/main/div[3]/div/div[2]/div[1]/div[2]")).click();
	
	driver.findElement(By.xpath("//*[@id=\"panel1a-content\"]/div/fieldset/div/label[2]/span[1]/span[1]/input")).click();
	
	driver.findElement(By.xpath("//*[@id=\"panel1a-content\"]/div/div[2]/button[2]/span[1]")).click();
	
	Thread.sleep(4000);
	
	TakesScreenshot takeScreenshot25 = (TakesScreenshot) driver;

	File src25 = takeScreenshot25.getScreenshotAs(OutputType.FILE);

	File dest25 = new File("C:\\drivers\\Manager-Allocation-Report-2.png");

	FileHandler.copy(src25, dest25);
	
	driver.findElement(By.xpath("//*[@id=\"root\"]/main/div[3]/div/div[2]/div[1]/div[2]")).click();
	
	driver.findElement(By.xpath("//*[@id=\"panel1a-content\"]/div/fieldset/div/label[3]/span[1]/span[1]/input")).click();
	
	driver.findElement(By.xpath("//*[@id=\"panel1a-content\"]/div/div[2]/button[2]/span[1]")).click();
	
	Thread.sleep(3000);
	
	driver.findElement(By.xpath("//span[text()='Bench']")).click();

	driver.findElement(By.xpath("//*[@id=\"panel1a-content\"]/div/div[2]/button[2]/span[1]")).click();
	
	Thread.sleep(4000);
	
	TakesScreenshot takeScreenshot26 = (TakesScreenshot) driver;

	File src26 = takeScreenshot26.getScreenshotAs(OutputType.FILE);

	File dest26 = new File("C:\\drivers\\Manager-Bench.png");

	FileHandler.copy(src26, dest26);
	
	driver.findElement(By.xpath("//span[text()='Bench Cumulative']")).click();

	driver.findElement(By.xpath("//*[@id=\"panel1a-content\"]/div/div[2]/button[2]/span[1]")).click();
	
	Thread.sleep(4000);
	
	TakesScreenshot takeScreenshot27 = (TakesScreenshot) driver;

	File src27 = takeScreenshot27.getScreenshotAs(OutputType.FILE);

	File dest27 = new File("C:\\drivers\\Manager-Bench-Cumulative.png");

	FileHandler.copy(src27, dest27);
	
	driver.findElement(By.xpath("//*[@id=\"root\"]/main/div[1]/div/nav/div[5]/div/div/div/a[4]/div/div/span")).click();
	
	Thread.sleep(4000);
	
	TakesScreenshot takeScreenshot28 = (TakesScreenshot) driver;

	File src28 = takeScreenshot28.getScreenshotAs(OutputType.FILE);

	File dest28 = new File("C:\\drivers\\Manager-Earmark.png");

	FileHandler.copy(src28, dest28);
	
	driver.findElement(By.xpath("//span[text()='Feedback']")).click();

	driver.findElement(By.xpath("//*[@id=\"panel1a-content\"]/div/div[2]/button[2]/span[1]")).click();

	Thread.sleep(4000);
	
	TakesScreenshot takeScreenshot29 = (TakesScreenshot) driver;

	File src29 = takeScreenshot29.getScreenshotAs(OutputType.FILE);

	File dest29 = new File("C:\\drivers\\Manager-Feedback.png");

	FileHandler.copy(src29, dest29);
	
	driver.findElement(By.xpath("//span[text()='Forecast']")).click();

	driver.findElement(By.xpath("//*[@id=\"panel1a-content\"]/div/div[2]/button[2]/span[1]")).click();
	
	Thread.sleep(4000);
	
	TakesScreenshot takeScreenshot30 = (TakesScreenshot) driver;

	File src30 = takeScreenshot30.getScreenshotAs(OutputType.FILE);

	File dest30 = new File("C:\\drivers\\Manager-Forecast.png");

	FileHandler.copy(src30, dest30);
	
	driver.findElement(By.xpath("//span[text()='Historical Allocation - Employee']")).click();

	driver.findElement(By.xpath("//*[@id=\"panel1a-content\"]/div/div[2]/button[2]/span[1]")).click();
	
    Thread.sleep(4000);
	
	TakesScreenshot takeScreenshot31 = (TakesScreenshot) driver;

	File src31 = takeScreenshot31.getScreenshotAs(OutputType.FILE);

	File dest31 = new File("C:\\drivers\\Manager-Historical-Allocation-Employee.png");

	FileHandler.copy(src31, dest31);

	driver.findElement(By.xpath("//span[text()='Historical Allocation - Project']")).click();
	
	driver.findElement(By.xpath("//*[@id=\"vertical\"]")).click();
	
	driver.findElement(By.xpath("//*[@id=\"vertical-option-1\"]")).click();
	
	Thread.sleep(2000);
	
	driver.findElement(By.xpath("//*[@id=\"subvertical\"]")).click();
	
	driver.findElement(By.xpath("//li[text()='eBusiness']")).click();
	
	Thread.sleep(2000);
	
	driver.findElement(By.xpath("//*[@id=\"account name\"]")).click();
	
	driver.findElement(By.xpath("//*[@id=\"account name-option-0\"]")).click();
	
	Thread.sleep(2000);
	
	driver.findElement(By.xpath("//*[@id=\"project name\"]")).click();
	
	driver.findElement(By.xpath("//*[@id=\"project name-option-0\"]")).click();

	driver.findElement(By.xpath("//*[@id=\"panel1a-content\"]/div/div[2]/button[2]/span[1]")).click();

    Thread.sleep(4000);
	
	TakesScreenshot takeScreenshot32 = (TakesScreenshot) driver;

	File src32 = takeScreenshot32.getScreenshotAs(OutputType.FILE);

	File dest32 = new File("C:\\drivers\\Manager-Historical-Allocation-Project.png");

	FileHandler.copy(src32, dest32);
	
	driver.findElement(By.xpath("//span[normalize-space(text())='Historical Earmark']")).click();
	
	driver.findElement(By.xpath("//span[normalize-space(text())='Search']")).click();
	
	driver.findElement(By.xpath("(//div[@aria-controls='panel1a-content']//div)[2]")).click();
	
	driver.findElement(By.xpath("//input[@value='opportunity']")).click();
	
	driver.findElement(By.xpath("//span[normalize-space(text())='Search']")).click();
	
	driver.findElement(By.xpath("(//div[@aria-controls='panel1a-content']//div)[2]")).click();
	
	driver.findElement(By.xpath("//input[@value='employee']")).click();
	
	driver.findElement(By.xpath("//span[normalize-space(text())='Search']")).click();
	
	Thread.sleep(2000);
	
	driver.findElement(By.xpath("//span[text()='Leading Skill']")).click();

	driver.findElement(By.xpath("//*[@id=\"panel1a-content\"]/div/div[2]/button[2]/span[1]")).click();
	
    Thread.sleep(4000);
	
	TakesScreenshot takeScreenshot33 = (TakesScreenshot) driver;

	File src33 = takeScreenshot33.getScreenshotAs(OutputType.FILE);

	File dest33 = new File("C:\\drivers\\Manager-Leading-skill.png");

	FileHandler.copy(src33, dest33);
	
	driver.findElement(By.xpath("//span[text()='Project List']")).click();
	
    Thread.sleep(4000);
	
	TakesScreenshot takeScreenshot34 = (TakesScreenshot) driver;

	File src34 = takeScreenshot34.getScreenshotAs(OutputType.FILE);

	File dest34 = new File("C:\\drivers\\Manager-Project-List.png");

	FileHandler.copy(src34, dest34);
	
	driver.findElement(By.xpath("//span[text()='ND Associates']")).click();

	driver.findElement(By.xpath("//*[@id=\"panel1a-content\"]/div/div[2]/button[2]/span[1]")).click();

    Thread.sleep(4000);
	
	TakesScreenshot takeScreenshot35 = (TakesScreenshot) driver;

	File src35 = takeScreenshot35.getScreenshotAs(OutputType.FILE);

	File dest35 = new File("C:\\drivers\\Manager-ND-Associates.png");

	FileHandler.copy(src35, dest35);
	
	driver.close();

	}
}
