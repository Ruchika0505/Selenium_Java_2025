package S9D_CapturingSS_HeadlessTesting;

import java.io.File;
import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class CaptureScreenshots {

	public static void main(String[] args) {
	
		WebDriver driver=new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		
		driver.get("https://demo.nopcommerce.com/");
		driver.manage().window().maximize();
		
		System.out.println(System.getProperty("user.dir"));
//		//1) full page screenshot
//		
//		TakesScreenshot ts=(TakesScreenshot)driver;
//		File sourcefile=ts.getScreenshotAs(OutputType.FILE);
//		File targetfile=new File(System.getProperty("user.dir") + "\\src\\test\\java\\S9D_CapturingSS_HeadlessTesting\\screenshot\\fullpage.png");
//
//		sourcefile.renameTo(targetfile); // copy sourcefile to target file
//		System.out.println("done!!");
		
		//2) capture the screenshot of specific section
		WebElement featuredProducts=driver.findElement(By.xpath("//div[@class='product-grid home-page-product-grid']"));
		
		File sourcefile=featuredProducts.getScreenshotAs(OutputType.FILE);
		File targetfile=new File(System.getProperty("user.dir") + "\\src\\test\\java\\S9D_CapturingSS_HeadlessTesting\\screenshot\\featredproducts.png");
		sourcefile.renameTo(targetfile); // copy sourcefile to target file
		
		
		//3) capture the screenshot of webelement
//		WebElement logo=driver.findElement(By.xpath("//img[@alt='nopCommerce demo store']"));
//		File sourcefile=logo.getScreenshotAs(OutputType.FILE);
//		File targetfile=new File(System.getProperty("user.dir") + "\\src\\test\\java\\S9D_CapturingSS_HeadlessTesting\\screenshot\\image.png");
//		sourcefile.renameTo(targetfile); // copy sourcefile to target file
//		
//		driver.quit();
//		
		
	
	}

}
