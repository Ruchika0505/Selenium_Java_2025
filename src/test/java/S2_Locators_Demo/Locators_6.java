package S2_Locators_Demo;

//Opens the homepage.
//
//Finds “Shop” link using relative locator (to the right of Home).
//
//On the Shop page:
//
//Finds book below "Selenium Ruby".
//
//Finds and clicks "Read More" link to the right of "Mastering JavaScript"



import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import static org.openqa.selenium.support.locators.RelativeLocator.*;

import java.time.Duration;

public class Locators_6 {
    public static void main(String[] args) {


      
        WebDriver driver = new ChromeDriver();

        // Set implicit wait
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

        // Open the website
        driver.get("https://practice.automationtesting.in/");

        // 1. Locate "Home" link
        WebElement home = driver.findElement(By.linkText("Home"));

        // 2. Locate "Shop" link which is to the right of "Home"
        WebElement shop = driver.findElement(with(By.tagName("a")).toRightOf(home));
        System.out.println("Shop Link Text: " + shop.getText());
        shop.click();

        // 3. Locate "Selenium Ruby" book heading
        WebElement seleniumRuby = driver.findElement(By.xpath("//h3[text()='Selenium Ruby']"));

        // 4. Locate book below "Selenium Ruby"
        WebElement bookBelow = driver.findElement(with(By.tagName("h3")).below(seleniumRuby));
        System.out.println("Book below Selenium Ruby: " + bookBelow.getText());

        // 5. Locate "Mastering JavaScript" heading
        WebElement jsHeading = driver.findElement(By.xpath("//h3[text()='Mastering JavaScript']"));

        // 6. Locate and click "Read More" link to the right of JS book
        WebElement readMore = driver.findElement(with(By.tagName("a")).toRightOf(jsHeading));
        readMore.click();

        // Optional wait
        try {
            Thread.sleep(3000);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }

        // Close the browser
        driver.quit();
    }
}
