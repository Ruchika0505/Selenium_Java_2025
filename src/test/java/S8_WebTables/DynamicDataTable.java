package S8_WebTables;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.List;

public class DynamicDataTable {
   
    	    public static void main(String[] args) {
    	       

    	        WebDriver driver = new ChromeDriver();
    	        driver.get("https://datatables.net/examples/data_sources/ajax.html");
    	        driver.manage().window().maximize();

    	        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    	        
    	        wait.until(ExpectedConditions.numberOfElementsToBeMoreThan(By.cssSelector("#example tbody tr"), 1));

    
    	        System.out.println("Name | Position");

    	       
    	        List<WebElement> rows = driver.findElements(By.cssSelector("#example tbody tr"));

    	        for (WebElement row : rows) {
    	            List<WebElement> cols = row.findElements(By.tagName("td"));
    	            if (cols.size() >= 2) {
    	           
    	                String name = cols.get(0).getText();
    	                String position = cols.get(1).getText();
    	                System.out.println(name + " | " + position);
    	            }
    	        }

    	        driver.quit();
    	    }
    	}

