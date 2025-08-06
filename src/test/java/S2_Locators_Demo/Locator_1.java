package S2_Locators_Demo;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Locator_1 {

	public static void main(String[] args) {
		
		WebDriver driver=new ChromeDriver();
		
		driver.get("http://www.automationpractice.pl/index.php");
		
		//name
//		WebElement searchBox=driver.findElement(By.name("search_query"));
//		searchBox.sendKeys("MacBook");
		
		//driver.findElement(By.name("search")).sendKeys("MacBook");   // single step
		
		//id
//		WebElement searchBox=driver.findElement(By.id("search_query_top"));
//		searchBox.sendKeys("MacBook");
		
		
		//linkText & partialLinkText   --  only for link
		
//		driver.findElement(By.linkText("Women")).click();   //linkText  //preferable
		//driver.findElement(By.partialLinkText("Wo")).click();  //partialLinkText
		
		//classname
		
		List<WebElement> slider=driver.findElements(By.className("homeslider-container"));
		System.out.println("Total elements in slider are " + slider.size()); //7
		
		//tagname
		
		List<WebElement> links=driver.findElements(By.tagName("a"));
		System.out.println("Total links are " +links.size());
		
		List<WebElement> images=driver.findElements(By.tagName("img"));
		System.out.println("Total images are " + images.size()); //18
		
		
		//finElement() Vs findElements()
		
		//WebElement ele=driver.findElement(By.id("xyz")); //NoSuchElementException
		
		//List<WebElement> ele=driver.findElements(By.id("xyz")); 
		//System.out.println(ele.size());
		
	}

}
