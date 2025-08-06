package S9E_BrokenLink_SVNElement_ShadowDOM;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.SearchContext;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class ShadowDemo {
public static void main(String[] args) throws InterruptedException {
	

	WebDriver driver=new ChromeDriver();
	driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
	
	driver.get("https://dev.automationtesting.in/shadow-dom");
	driver.manage().window().maximize();
	
//	driver.findElement(By.xpath("//input[@placeholder='username']")).sendKeys("Admin");
	
	//1) This Element is inside single shadow DOM.

	SearchContext shadow = driver.findElement(By.cssSelector("#shadow-root")).getShadowRoot();
	Thread.sleep(1000);
	System.out.println(shadow.findElement(By.cssSelector("#shadow-element")).getText());

	//2) This Element is inside 2 nested shadow DOM.

//	SearchContext shadow0 = driver.findElement(By.cssSelector("#shadow-root")).getShadowRoot();
//	Thread.sleep(1000);
//	SearchContext shadow1 = shadow0.findElement(By.cssSelector("#inner-shadow-dom")).getShadowRoot();
//	Thread.sleep(1000);
//	System.out.println(shadow1.findElement(By.cssSelector("#nested-shadow-element")).getText());
//	
//	3) This Element is inside 3 nested shadow DOM.
	
	SearchContext shadow0 = driver.findElement(By.cssSelector("#shadow-root")).getShadowRoot();
	Thread.sleep(1000);

	SearchContext shadow1 = shadow0.findElement(By.cssSelector("#inner-shadow-dom")).getShadowRoot();
	Thread.sleep(1000);

	SearchContext shadow2 = shadow1.findElement(By.cssSelector("#nested-shadow-dom")).getShadowRoot();
	Thread.sleep(1000);

	System.out.println(shadow2.findElement(By.cssSelector("#multi-nested-shadow-element")).getText());
}}
