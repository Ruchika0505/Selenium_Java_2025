package S1_Basic_Script;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import java.time.Duration;

public class Mercury_Login {
    public static void main(String[] args) throws InterruptedException {
        // Setup ChromeDriver (make sure chromedriver is in your system PATH or set its location)
    	
        WebDriver driver = new ChromeDriver();

        // Maximize browser window
        driver.manage().window().maximize();

       
        // Navigate to the login page
        driver.get("https://demo.guru99.com/test/newtours/");

        // Locate username and password fields and enter values
        WebElement usernameField = driver.findElement(By.name("userName"));
        WebElement passwordField = driver.findElement(By.name("password"));
        Thread.sleep(3000);
        usernameField.sendKeys("mercury");
        Thread.sleep(3000);
        passwordField.sendKeys("mercury");

//        driver.findElement(By.name("userName")).sendKeys("mercury");
        
        // Click the login button
        Thread.sleep(3000);
        WebElement loginButton = driver.findElement(By.name("submit"));
        loginButton.click();

        // Add a wait or validation to confirm login success (optional)
        String expectedTitle = "Login: Mercury Tours";
        String actualTitle = driver.getTitle();

        if (actualTitle.equals(expectedTitle)) {
            System.out.println("Login successful - test passed.");
        } else {
            System.out.println("Login failed - test failed.");
        }

        // Close the browser
        driver.close();
        
    }
}


