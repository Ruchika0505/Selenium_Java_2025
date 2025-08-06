package S8_WebTables;

    import org.openqa.selenium.By;
	import org.openqa.selenium.WebDriver;
	import org.openqa.selenium.WebElement;
	import org.openqa.selenium.chrome.ChromeDriver;
	import org.openqa.selenium.support.ui.WebDriverWait;
	import org.openqa.selenium.support.ui.ExpectedConditions;

	import java.time.Duration;
	import java.util.List;

	public class PaginationTable {
	    public static void main(String[] args) throws InterruptedException {
	     

	        WebDriver driver = new ChromeDriver();
	        driver.get("https://datatables.net/examples/data_sources/ajax.html");
	        driver.manage().window().maximize();

	        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

	        // Wait until table rows are loaded
	        wait.until(ExpectedConditions.numberOfElementsToBeMoreThan(
	                By.cssSelector("#example tbody tr"), 1));

	        boolean hasNext = true;

	        while (hasNext) {
	           
	            wait.until(ExpectedConditions.presenceOfElementLocated(
	                    By.cssSelector("#example tbody tr")));

	            List<WebElement> rows = driver.findElements(By.cssSelector("#example tbody tr"));

	            for (WebElement row : rows) {
	                List<WebElement> cols = row.findElements(By.tagName("td"));
	                if (cols.size() >= 2) {
	                    String name = cols.get(0).getText();
	                    String position = cols.get(1).getText();
	                    System.out.println(name + " | " + position);
	                }
	            }

	            // Find and click the "Next" button if it's enabled
	            WebElement nextButton = driver.findElement(By.xpath("//*[@id=\"example_wrapper\"]/div[3]/div[2]/div/nav/button[9]"));
	            String nextClass = nextButton.getAttribute("class");
	            System.out.println(nextClass);

	            if (nextClass.contains("disabled")) {
	                hasNext = false;  // No more pages
	            } else {
	                nextButton.click();
	                // Optional wait for new page content
	                Thread.sleep(1000);
	            }
	        }

	        driver.quit();
	    }
	}

