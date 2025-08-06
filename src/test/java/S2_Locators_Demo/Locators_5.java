package S2_Locators_Demo;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.locators.RelativeLocator;

public class Locators_5 {

 public static void main(String[] args) {

	      

	        WebDriver driver = new ChromeDriver();
	        {
	        	try
	        	{
	            driver.manage().window().maximize();
	            driver.get("https://www.selenium.dev/selenium/web/web-form.html");

	            // Locate the label for the text box
	            WebElement textBoxLabel = driver.findElement(By.tagName("label"));

	            // Use relative locator to find input BELOW the label
	            WebElement textBox = driver.findElement(
	                RelativeLocator.with(By.tagName("input")).below(textBoxLabel)
	            );

	            textBox.sendKeys("Hello Selenium!");
	            // Locate the 'Disabled input' label
	            WebElement disabledInputLabel = driver.findElement(By.xpath("/html/body/main/div/form/div/div[1]/label[4]"));

	            // Locate the input box ABOVE the 'Disabled input' label
	            WebElement activeInputBox = driver.findElement(
	                RelativeLocator.with(By.tagName("input")).above(disabledInputLabel)
	            );

	           System.out.println("Input found using relative locators: " + activeInputBox.getAttribute("value"));
               } 
	              
	        finally {
	            driver.quit();
	        }
	    }}}
 


