package S3_WebDriverMethods;

import java.time.Duration;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class SessionCode {

	public static void main(String[] args) throws InterruptedException {
		
		WebDriver driver=new ChromeDriver();
	
		driver.get("http://www.automationpractice.pl/index.php");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		
		driver.manage().window().maximize();
		
		Thread.sleep(3000);
		driver.findElement(By.xpath("//*[@id=\"block_top_menu\"]/ul/li[4]/a")).click();
		
		Thread.sleep(3000);
		driver.findElement(By.xpath("//*[@id=\"social_block\"]/ul/li[1]")).click();
		
		
		Thread.sleep(7000);
		
//		driver.findElement(By.xpath("//span[normalize-space()='Visit Help Centre']")).click();
		
		
	Set <String> winids= driver.getWindowHandles();
		
	System.out.println(winids);
	
	for( String wd:winids)
	{
	
		driver.switchTo().window(wd);
		String title=driver.getCurrentUrl();
		System.out.println(title);
		
		if(title.equals("https://www.facebook.com/prestashop"))
		{
			Thread.sleep(2000);
			driver.close();
			Thread.sleep(2000);
		}
	}	
	}
	
}
