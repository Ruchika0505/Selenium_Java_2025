package S5_HandleCheckboxesAndRadioButtons;

import java.net.MalformedURLException;
import java.net.URL;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class HandleDynamicDropDown {
	
	public static void main(String[] args) throws MalformedURLException, InterruptedException {
		
		ChromeDriver driver=new ChromeDriver();
		URL url=new URL("https://www.google.com/");
		
		driver.navigate().to(url);
		
		driver.findElement(By.xpath("//textarea[@id='APjFqb']")).sendKeys("Selenium");
		
		Thread.sleep(3000);
		List <WebElement> li =driver.findElements(By.xpath("//*[@id=\"Alh6id\"]/div[1]/div/ul/li"));
		System.out.println(li.size());
		
		for(int i=0;i<li.size();i++)
		{
			String text= li.get(i).getText();
			
			if (text.equals("selenium rich foods"))
			{
		Thread.sleep(3000);
		driver.findElement(By.xpath("/html/body/div[1]/div[3]/form/div[1]/div[1]/div[2]/div[4]/div[6]/center/input[1]")).click();
						
			}
		}
		
		
	}}
	


