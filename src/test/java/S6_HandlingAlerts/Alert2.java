package S6_HandlingAlerts;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Alert2 {

	public static void main(String[] args) {
		
		WebDriver driver=new ChromeDriver();
		driver.get("https://the-internet.herokuapp.com/javascript_alerts");
		
		driver.findElement(By.xpath("//button[normalize-space()='Click for JS Confirm']")).click();
		Alert alert=driver.switchTo().alert();
		
		System.out.println(alert.getText());
		alert.accept();
		
		String expected_text="You clicked: Ok";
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
		
	}
	
}
	
	
	
