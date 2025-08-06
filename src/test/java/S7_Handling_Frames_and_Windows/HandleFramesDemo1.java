package S7_Handling_Frames_and_Windows;


import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class HandleFramesDemo1 {

	public static void main(String[] args) throws InterruptedException {
	
		
		WebDriver driver=new ChromeDriver();
		
		driver.get("https://www.hyrtutorials.com/p/frames-practice.html");
		
		driver.manage().window().maximize();
		
		driver.findElement(By.xpath("//*[@id=\"name\"]")).sendKeys("Hello");
		
		
		
	WebElement frm2=	driver.findElement(By.xpath("//*[@id=\"frm2\"]"));
		
//			driver.switchTo().frame("frm2"); //id or name 
//			
	driver.switchTo().frame(frm2);
	
		driver.findElement(By.xpath("//*[@id=\"firstName\"]")).sendKeys("Ruchika");
		driver.findElement(By.xpath("//*[@id=\"lastName\"]")).sendKeys("Sharma");
		
		
		Thread.sleep(5000);
				
		driver.switchTo().defaultContent();
		
		driver.switchTo().frame("frm3"); //switch to frame 3 .
		
		//locate the elements from frame 3.

	}

}
