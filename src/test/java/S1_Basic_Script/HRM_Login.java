package S1_Basic_Script;


	import org.openqa.selenium.chrome.ChromeDriver;
	import org.openqa.selenium.edge.EdgeDriver;
	import org.openqa.selenium.firefox.FirefoxDriver;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
	import org.openqa.selenium.chromium.ChromiumDriver;

	/*
	 Test case
	-------
	1) Launch browser (chrome)
	2) Open URL "https://opensource-demo.orangehrmlive.com/web/index.php/auth/login"
	3) Enter username "Admin"
	4) Enter password "Admin123"
	5)Click on login 
	6) Validate using title name
	7) close browser

	 */
	public class HRM_Login {
	
		public static void main(String[] args) {
			
			//1) Launch browser (chrome)
			//ChromeDriver driver=new ChromeDriver();
			
			//Chrome Browser
			
			WebDriver driver=new ChromeDriver(); //For chrome browser
		    //WebDriver driver=new EdgeDriver();  //For Edge browser
			//WebDriver driver=new FirefoxDriver(); //For Forefox browser
			//ChromiumDriver driver=new ChromeDriver(); //For chrome browser
			
			 driver.manage().window().maximize();
			driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
			
			//2) Open URL  https://demo.opencart.com/
			
			driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
			
//			3) Enter username "Admin"
			
			driver.findElement(By.name("username")).sendKeys("Admin");
			
//			4) Enter password "Admin123"
			
			driver.findElement(By.name("password")).sendKeys("admin123");
			
//			5)Click on login 
			
			driver.findElement(By.xpath("//button[@type='submit']")).click();
			
//			6) Validate using title name
			
			String actual=driver.getTitle();
			
			String expected="OrangeHRM";
			
			if(actual.equals(expected))
			{
				System.out.println("Test Passed");
			}
			else
			{
				System.out.println("Test Failed");
//			7) close browser
			
			driver.close();
		}

	}






	
}
