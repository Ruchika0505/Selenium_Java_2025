package S9H_TestNg_Concepts.Day5;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.*;

public class HomePageTitleTest {


	    WebDriver driver;

	    @BeforeClass
	    public void setup() {
	        
	       
	        driver = new ChromeDriver();
	        driver.manage().window().maximize();
	    }

	    @Test
	    public void verifyHomePageTitle() {
	        driver.get("http://automationpractice.pl/index.php");

	        // Get the actual title
	        String actualTitle = driver.getTitle();

	        // Expected title
	        String expectedTitle = "My Shop";

	        // Assertion
	        Assert.assertEquals(actualTitle, expectedTitle, "Homepage title does not match!");
	    }

	    @AfterClass
	    public void teardown() {
	        if (driver != null) {
	            driver.quit();
	        }
	    }
	}


