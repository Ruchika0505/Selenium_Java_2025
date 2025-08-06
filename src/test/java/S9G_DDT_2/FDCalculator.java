package S9G_DDT_2;

import java.io.File;
import java.io.IOException;
import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptException;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class FDCalculator {

	public static void main(String[] args) throws IOException, InterruptedException {
		
		WebDriver driver=new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get("https://www.moneycontrol.com/fixed-income/calculator/state-bank-of-india-sbi/fixed-deposit-calculator-SBI-BSB001.html");
		driver.manage().window().maximize();
		
		String filePath=System.getProperty("user.dir")+"\\src\\test\\java\\S9G_DDT_2\\testdata\\caldata.xlsx";
		int rows=ExcelUtils.getRowCount(filePath, "Sheet1"); //6 
		
		for(int i=1;i<=rows;i++)
		{
			//1) read data from excel
			String pric=ExcelUtils.getCellData(filePath, "Sheet1",i,0);
			String rateofinterest=ExcelUtils.getCellData(filePath, "Sheet1",i,1);
			String per1=ExcelUtils.getCellData(filePath, "Sheet1",i,2);
			String per2=ExcelUtils.getCellData(filePath, "Sheet1",i,3);
			String fre=ExcelUtils.getCellData(filePath, "Sheet1",i,4);
			String exp_mvalue=ExcelUtils.getCellData(filePath, "Sheet1",i,5);
			
			//2) pass above data into application
			driver.findElement(By.xpath("//input[@id='principal']")).sendKeys(pric);
			driver.findElement(By.xpath("//input[@id='interest']")).sendKeys(rateofinterest);
			driver.findElement(By.xpath("//input[@id='tenure']")).sendKeys(per1);
			
			Select perdrp=new Select(driver.findElement(By.xpath("//select[@id='tenurePeriod']")));
			perdrp.selectByVisibleText(per2);
			
			
			Select fredrp=new Select(driver.findElement(By.xpath("//select[@id='frequency']")));
			fredrp.selectByVisibleText(fre);
			
//			driver.findElement(By.xpath("//div[@class='cal_div']//a[1]")).click(); //clicked on calculate
			
		WebElement calculate_button =	driver.findElement(By.xpath("//div[@class='cal_div']//a[1]"));
		   JavascriptExecutor js=(JavascriptExecutor)driver;
			js.executeScript("arguments[0].click()",calculate_button);
			
			//validation
			String act_mvalue=driver.findElement(By.xpath("//span[@id='resp_matval']//strong")).getText();
			
			if(Double.parseDouble(exp_mvalue)==Double.parseDouble(act_mvalue))
			{
				System.out.println("Test passed");
				ExcelUtils.setCellData(filePath, "Sheet1",i,7,"Passed");
				ExcelUtils.fillGreenColor(filePath, "Sheet1",i,7);
			}
			else
			{
				System.out.println("Test failed");
				ExcelUtils.setCellData(filePath, "Sheet1",i,7,"Failed");
				ExcelUtils.fillRedColor(filePath, "Sheet1",i,7);
				TakesScreenshot ts=(TakesScreenshot)driver;
				File sourcefile=ts.getScreenshotAs(OutputType.FILE);
      			File targetfile=new File(System.getProperty("user.dir") + "\\\\src\\\\test\\\\java\\\\S9G_DDT_2\\\\testdata\\\\SS_full.png");
				sourcefile.renameTo(targetfile); // copy sourcefile to target file
				System.out.println("done!!");
			}
			
			Thread.sleep(3000);
//			driver.findElement(By.xpath("//img[@class='PL5']")).click(); // clicked on clear button
		
		WebElement	clear_button=driver.findElement(By.xpath("//img[@class='PL5']"));
		js.executeScript("arguments[0].click()",clear_button);
		} //ending of for loop
		
		driver.quit();
	}

}
