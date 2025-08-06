package S2_Locators_Demo;
	
	import org.openqa.selenium.By;
	import org.openqa.selenium.WebDriver;
	import org.openqa.selenium.WebElement;
	import org.openqa.selenium.chrome.ChromeDriver;
	import org.openqa.selenium.chrome.ChromeOptions;
	import static org.openqa.selenium.support.locators.RelativeLocator.*;

	import java.time.Duration;

	public class Locator_7 
	{
	    public static void main(String[] args) {

	        WebDriver driver = new ChromeDriver();

	        driver.get("https://automationbookstore.dev/");

	     // Locate a base element (Book 3)
	        WebElement book3 = driver.findElement(By.id("pid3"));

	        // Book to the right of Book 3
	        WebElement rightOfBook3 =driver.findElement(with(By.tagName("li")).toRightOf(book3));
	        
//	        RelativeLocator.with(By.tagName("button")).toLeftOf(By.id("submit"));
	        
	        System.out.println("Book to right of Book 3: " + rightOfBook3.getText());

	        // Book to the left of Book 3
	        WebElement leftOfBook3 = driver.findElement(with(By.tagName("li")).toLeftOf(book3));
	        System.out.println("Book to left of Book 3: " + leftOfBook3.getText());

	        // Book below Book 3
	        WebElement belowBook3 = driver.findElement(with(By.tagName("li")).below(book3));
	        System.out.println("Book below Book 3: " + belowBook3.getText());

	        // Book above Book 3
	        WebElement aboveBook3 = driver.findElement(with(By.tagName("li")).above(book3));
	        System.out.println("Book above Book 3: " + aboveBook3.getText());

	        // Click on the book below Book 3
	        belowBook3.click();

	        driver.quit();

}
}