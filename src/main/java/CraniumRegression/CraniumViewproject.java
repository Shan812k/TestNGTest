package CraniumRegression;


	import java.time.Duration;
import java.util.List;
import java.util.Set;

	import org.openqa.selenium.By;
	import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;
import org.testng.asserts.SoftAssert;

	public class CraniumViewproject {
		
		static WebDriver driver = new ChromeDriver();
		
		static String url = "https://qa-empconnect.tavant.com";
		
		static SoftAssert softAssert = new SoftAssert();

		public static void main(String[] args) throws InterruptedException {

			driver.manage().window().maximize();

			driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5000));

			driver.get(url);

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
			
			boolean craniumheader = driver.findElement(By.xpath("(//div[contains(@class,'MuiToolbar-root MuiToolbar-regular')]//img)[1]")).isDisplayed();
			
	        softAssert.assertTrue(craniumheader, "Cranium header is not displayed.");
	        
	        if (craniumheader) {
	            System.out.println("Cranium header is displayed successfully.");
	        } else {
	            System.out.println("Cranium header is not displayed.");
	        }
	        
	        boolean craniumheader2 = driver.findElement(By.xpath("//p[normalize-space(text())='Project Management Simplified']")).isDisplayed();
			
	        softAssert.assertTrue(craniumheader2, "Cranium header2 is not displayed.");
	        
	        if (craniumheader2) {
	            System.out.println("Cranium header2 is displayed successfully.");
	        } else {
	            System.out.println("Cranium header2 is not displayed.");
	        }
	        
	        boolean project = driver.findElement(By.xpath("//h4[normalize-space(text())='Projects']")).isDisplayed();
	        
	       
	        softAssert.assertTrue(project, "Project box is not displayed.");
	        
	        if (project) {
	            System.out.println("Project box is displayed successfully.");
	        } else {
	            System.out.println("Project box is not displayed.");
	        }
	        
	        boolean associate = driver.findElement(By.xpath("//h4[normalize-space(text())='Associates']")).isDisplayed();
	        
		       
	        softAssert.assertTrue(associate, "Associate box is not displayed.");
	        
	        if (associate) {
	            System.out.println("Associate box is displayed successfully.");
	        } else {
	            System.out.println("Associate box is not displayed.");
	        }
	        
	        boolean report = driver.findElement(By.xpath("//h4[normalize-space(text())='Reports']")).isDisplayed();
	        
	        softAssert.assertTrue(report, "Report box is not displayed.");
	        
	        if (report) {
	            System.out.println("Report box is displayed successfully.");
	        } else {
	            System.out.println("Report box is not displayed.");
	        }
	        
	        driver.findElement(By.xpath("//h4[normalize-space(text())='Projects']")).click();
	        
	        driver.findElement(By.xpath("//span[text()='View Projects']")).click();
	        
	        boolean title = driver.findElement(By.xpath("//p[normalize-space(text())='View Projects']")).isDisplayed();
	        
	        softAssert.assertTrue(title, "Title is not displayed.");
	        
	        if (title) {
	            System.out.println("Title is displayed successfully.");
	        } else {
	            System.out.println("Title is not displayed.");
	        }
	        
	        boolean title1 = driver.findElement(By.xpath("//span[normalize-space(text())='My Projects']")).isDisplayed();
	        
	        softAssert.assertTrue(title1, "Title1 is not displayed.");
	        
	        if (title1) {
	            System.out.println("Title1 is displayed successfully.");
	        } else {
	            System.out.println("Title1 is not displayed.");
	        }
	        
	        Thread.sleep(2000);
	        
	        driver.findElement(By.xpath("(//div[contains(@class,'MuiInputBase-root MuiInput-root')]//div)[1]")).click();
	        
	        List<WebElement> vertical = driver.findElements(By.xpath("//ul[@role='listbox']"));
	       
	        for(WebElement p: vertical) {
	    	   System.out.println("List of Verticals are: ");
	    	   System.out.println(p.getText());
	       }
	        
	        driver.findElement(By.xpath("//div[@id='menu-']//div[1]")).click();
	        
	        Thread.sleep(2000);
	        
	        driver.findElement(By.xpath("(//div[contains(@class,'MuiInputBase-root MuiInput-root')]//div)[2]")).click();
	        
	        List<WebElement> subvertical = driver.findElements(By.xpath("//ul[@role='listbox']"));
	       
	        for(WebElement p1: subvertical) {
	    	   System.out.println("List of Sub-Verticals are: ");
	    	   System.out.println(p1.getText());
	       }
	        
	        Thread.sleep(4000);
	        
	        driver.findElement(By.xpath("//div[@id='root']//main[1]")).click();

	        Thread.sleep(2000);
	        
	        driver.findElement(By.xpath("(//div[contains(@class,'MuiInputBase-root MuiInput-root')]//input)[3]")).click();
	        
	        List<WebElement> horizontal = driver.findElements(By.xpath("//ul[@role='listbox']"));
	       
	        for(WebElement p2: horizontal) {
	    	   System.out.println("List of Horizontal are: ");
	    	   System.out.println(p2.getText());
	       }
	        
	        Thread.sleep(4000);

	        driver.findElement(By.xpath("//div[@id='root']//main[1]")).click();

	        Thread.sleep(2000);
	        
	        driver.findElement(By.xpath("(//label[normalize-space(text())='Sub Category']/following::input)[1]")).click();
	        
	        List<WebElement> subcategory = driver.findElements(By.xpath("//ul[@role='listbox']"));
	       
	        for(WebElement p3: subcategory) {
	    	   System.out.println("List of Subcategory are: ");
	    	   System.out.println(p3.getText());
	       }
	        
	        softAssert.assertAll();
			
			driver.close();	
			
		}

	}


