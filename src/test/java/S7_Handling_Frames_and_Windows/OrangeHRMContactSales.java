package S7_Handling_Frames_and_Windows;



import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import java.time.Duration;
import java.util.Set;

public class OrangeHRMContactSales {
	
	    public static void main(String[] args) throws InterruptedException {
	       
	     
	        WebDriver driver = new ChromeDriver();
	        driver.manage().window().maximize();
	        
	        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

	       
	        driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
	     
	        Thread.sleep(3000);

	        driver.findElement(By.xpath("//a[normalize-space()='OrangeHRM, Inc']")).click();
	        

	       
	        Thread.sleep(3000);

	       
	        Set<String> allWindows = driver.getWindowHandles();

	       
	        for (String windowHandle : allWindows) 
	        {
	        	
	        driver.switchTo().window(windowHandle);
	        
	        String title = driver.getTitle();
	        	
	            if (title.equals("Human Resources Management Software | OrangeHRM HR Software")) {
	                
	            	driver.findElement(By.xpath("//div[@class='d-flex web-menu-btn']//li[1]//a[1]")).click();
	          
	            	String actual=	driver.getTitle();
	                String	expected="Get in Touch with OrangeHRM Sales | OrangeHRM HR Software";
	                
	                if (actual.equals(expected))
	                	System.out.println("Passed");
	                else
	                	System.out.println("Failed");
	                	
	            }
	        }

	      
	    }
	}

