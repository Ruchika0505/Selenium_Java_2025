package S6_HandlingAlerts;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Alert_3 {

	public static void main(String[] args) {
		
	WebDriver driver=new ChromeDriver();
	driver.get("https://the-internet.herokuapp.com/javascript_alerts");
	
	driver.findElement(By.xpath("//button[normalize-space()='Click for JS Prompt']")).click();
	Alert alert=driver.switchTo().alert();
	
	alert.sendKeys("Welcome");
	alert.accept();
	
	String expected_text="You entered: Welcome";
	String actual_text=driver.findElement(By.xpath("//p[@id='result']")).getText();
	
	System.out.println(actual_text);
	
	if(expected_text.equals(actual_text))
	{
		System.out.println("Test Passed");
	}
	else
	{
		System.out.println("Test Failed");
	}
		
	
}}
