package S7_Handling_Frames_and_Windows;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class HandleInnerFrames {

	public static void main(String[] args) {
		
		WebDriver driver=new ChromeDriver();
		
		driver.get("https://demo.automationtesting.in/Frames.html");
		
		driver.manage().window().maximize();
		
		driver.findElement(By.xpath("//a[normalize-space()='Iframe with in an Iframe']")).click();
		
		WebElement outerframe=driver.findElement(By.xpath("//*[@id='Multiple']/iframe"));
		
		driver.switchTo().frame(outerframe);
		
		
		WebElement innerframe=driver.findElement(By.xpath("//*[@class='iframe-container']/iframe"));
		
		driver.switchTo().frame(innerframe);
		
		
		driver.findElement(By.cssSelector("input[type='text']")).sendKeys("Hello");
		
	}
}
