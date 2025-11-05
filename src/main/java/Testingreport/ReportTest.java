package Testingreport;


		import com.microsoft.playwright.*;

		public class ReportTest {
		    static Playwright playwright;
		    static Browser browser;
		    Page page;

		    @BeforeAll
		    static void setup() {
		        playwright = Playwright.create();
		        browser = playwright.chromium().launch(new BrowserType.LaunchOptions().setHeadless(false));
		    }

		    @BeforeEach
		    void createContext() {
		        page = browser.newPage();
		    }

		    @AfterEach
		    void closeContext() {
		        page.close();
		    }

		    @AfterAll
		    static void tearDown() {
		        browser.close();
		        playwright.close();
		    }

		    @Test
		    void testAccessControlNegative() {
		        // Login as a user NOT in PMG or Cleaning Crew
		        page.navigate("https://dev-empconnect.tavant.com/allocation");
		        page.fill("#username", "unauthorized_user");
		        page.fill("#password", "password");
		        page.click("#loginButton");

		        // Try to access the report
		        page.click("text=Reports");
		        page.click("text=Allocation");
		        page.click("text=Bench + Allocation + Support");

		        // Assert access denied message is visible
		        Assertions.assertTrue(page.isVisible("text=Access Denied"));
		    }

		    @Test
		    void testFieldMappingNegative() {
		        // Login as authorized user
		        page.navigate("https://dev-empconnect.tavant.com/allocation");
		        page.fill("#username", "pmg_user");
		        page.fill("#password", "password");
		        page.click("#loginButton");

		        // Navigate to report
		        page.click("text=Reports");
		        page.click("text=Allocation");
		        page.click("text=Bench + Allocation + Support");

		        // Check for missing mandatory fields
		        Assertions.assertTrue(page.isVisible("text=Emp ID"));
		        Assertions.assertTrue(page.isVisible("text=Employee Name"));

		        // Simulate a record with missing Emp ID
		        Assertions.assertTrue(page.isVisible("text=Incomplete Record"));
		    }

		    @Test
		    void testAllocationPercentageNegative() {
		        // Login as authorized user
		        page.navigate("https://dev-empconnect.tavant.com/allocation");
		        page.fill("#username", "pmg_user");
		        page.fill("#password", "password");
		        page.click("#loginButton");

		        // Navigate to report
		        page.click("text=Reports");
		        page.click("text=Allocation");
		        page.click("text=Bench + Allocation + Support");

		        // Check for invalid allocation percentage
		        String allocationValue = page.textContent("css=.allocation-percent");
		        double allocPercent = Double.parseDouble(allocationValue.replace("%", ""));
		        Assertions.assertTrue(allocPercent >= 0 && allocPercent <= 100, "Allocation % out of range");
		    }

		    @Test
		    void testBillableDefaultNegative() {
		        // Login as authorized user
		        page.navigate("https://dev-empconnect.tavant.com/allocation");
		        page.fill("#username", "pmg_user");
		        page.fill("#password", "password");
		        page.click("#loginButton");

		        // Navigate to report
		        page.click("text=Reports");
		        page.click("text=Allocation");
		        page.click("text=Bench + Allocation + Support");

		        // Check Billable field default value
		        String billableValue = page.textContent("css=.billable-status");
		        Assertions.assertEquals("non-billable", billableValue, "Billable field is not defaulted to non-billable");
		    }

		    @Test
		    void testNavigationNegative() {
		        // Login as authorized user
		        page.navigate("https://dev-empconnect.tavant.com/allocation");
		        page.fill("#username", "pmg_user");
		        page.fill("#password", "password");
		        page.click("#loginButton");

		        // Try incorrect navigation path
		        page.click("text=Reports");
		        page.click("text=Finance");
		        Assertions.assertFalse(page.isVisible("text=Bench + Allocation + Support"));
		    }
		}
	}

}
