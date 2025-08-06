package S1_Basic_Script;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import java.time.Duration;
import java.util.List;

public class RegistrationWithEmailValidation {

    public static void main(String[] args) throws InterruptedException {
       
        WebDriver driver = new ChromeDriver();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        driver.manage().window().maximize();


        // Step 1: Register to application
        driver.get(""); //enter url

        driver.findElement(By.id("name")).sendKeys("Test User");
        driver.findElement(By.id("email")).sendKeys("email");
        driver.findElement(By.id("password")).sendKeys("Test@123");
        driver.findElement(By.id("registerButton")).click();

        // Step 2: Open Mail
        driver.get("https://www.mailinator.com/");

        // Step 3: Enter email ID
        driver.findElement(By.id("search")).sendKeys("emailId");
        driver.findElement(By.xpath("//button[contains(text(),'GO')]")).click();

        // Step 4: Wait and find confirmation email
        Thread.sleep(5000); // Optional
        List<WebElement> emailList = driver.findElements(By.xpath("//td[contains(text(),'Confirmation')]"));

        if (emailList.size() > 0) {
            System.out.println("✅ Confirmation email received.");
            emailList.get(0).click();

            // Step 5: Switch to iframe and click confirmation link (if present)
            driver.switchTo().frame("msg_body");
            WebElement confirmLink = driver.findElement(By.linkText("Confirm Registration")); // Adjust link text
            System.out.println("Confirmation link found: " + confirmLink.getAttribute("href"));
            // confirmLink.click(); // Optional: Click if needed

        } else {
            System.out.println("Confirmation email not received.");
        }

        driver.quit();
    }
}
