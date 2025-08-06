package S9C_FileUpload_JavaScriptExecutor_scrollingpage;

	import org.openqa.selenium.By;
	import org.openqa.selenium.WebDriver;
	import org.openqa.selenium.WebElement;
	import org.openqa.selenium.chrome.ChromeDriver;
	import org.openqa.selenium.support.ui.Select;
	import org.openqa.selenium.support.ui.WebDriverWait;
	import org.openqa.selenium.support.ui.ExpectedConditions;
	import java.time.Duration;
import java.util.List;

	public class Dummy_Ticket {

		public static void main(String[] args) throws InterruptedException {

			WebDriver driver = new ChromeDriver();

			driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

			WebDriverWait mywait = new WebDriverWait(driver,Duration.ofSeconds(10));

//			String Month= "May";
//
//			String Year = "2002";
//
//			String Date = "30";
//
//		
			driver.get("https://www.dummyticket.com/dummy-ticket-for-visa-application/");
//
//			
//
//			driver.findElement(By.xpath("//*[@class='woocommerce-input-wrapper']/input")).sendKeys("Aman");
//
//			
//
//			driver.findElement(By.xpath("//*[@id='travlastname']")).sendKeys("Thakur");
//
//			
//
//			driver.findElement(By.xpath("//*[@id='dob']")).click();
//
//			
//
//		WebElement	month =driver.findElement(By.xpath("//*[@class='ui-datepicker-month']"));
//
//		Select select_month=new Select(month);
//
//		select_month.selectByVisibleText(Month);
//
//			
//
//			WebElement year=driver.findElement(By.xpath("//*[@id='ui-datepicker-div\']/div[1]/div/select[2]"));
//
//			Select select_year=new Select(year);
//
//			select_year.selectByVisibleText(Year);
//
//
//			List<WebElement>date = driver.findElements(By.xpath("//*[@class='ui-datepicker-calendar']/tbody/tr/td"));
//
//				for(int i=0;i<date.size();i++)
//
//				{
//
//					String op = date.get(i).getText();
//
//					if(op.equals(Date))
//
//					{
//
//						date.get(i).click();
//
//					}
//
//				}
//
//				driver.findElement(By.xpath("//input[@id='sex_1']")).click();
//
//				
//
//				driver.findElement(By.xpath("//input[@id='traveltype_2']")).click();
//
//				
//
//				driver.findElement(By.xpath("//input[@id='fromcity']")).sendKeys("Bilaspur");
//
//				
//
//				driver.findElement(By.xpath("//input[@id='tocity']")).sendKeys("Spiti");
//
//				
//
//				driver.findElement(By.xpath("//input[@id='departon']")).click();
//
//				
//
//				WebElement	month1 =driver.findElement(By.xpath("//*[@class='ui-datepicker-month']"));
//
//				month1.click();
//
//				
//
//				Select select_month1=new Select(month1);
//
//				List<WebElement>option=select_month1.getOptions();
//
//				select_month1.selectByVisibleText("Oct");
//
//					
//
//					WebElement year1=driver.findElement(By.xpath("//*[@id='ui-datepicker-div\']/div[1]/div/select[2]"));
//
//					year1.click();
//
//					
//
//					Select select_year1=new Select(year1);
//
//					List<WebElement>options=select_year1.getOptions();
//
//					select_year1.selectByVisibleText("2025");
//
//					
//
//					String Date1 = "18";
//
//					List<WebElement>date1 = driver.findElements(By.xpath("//*[@class='ui-datepicker-calendar']/tbody/tr/td"));
//
//						for(int i=0;i<date1.size();i++)
//
//						{
//
//							String ops = date1.get(i).getText();
//
//							if(ops.equals(Date1))
//
//							{
//
//								date1.get(i).click();
//
//							}
//
//						}
//
//						driver.findElement(By.xpath("//input[@id='returndate']")).click();
//
//						
//
//						WebElement	month2 =driver.findElement(By.xpath("//*[@class='ui-datepicker-month']"));
//
//						month2.click();
//
//						
//
//						Select select_month2=new Select(month2);
//
//						List<WebElement>optionn=select_month2.getOptions();
//
//						select_month2.selectByVisibleText("Oct");
//
//							
//
//							WebElement year2=driver.findElement(By.xpath("//*[@id='ui-datepicker-div\']/div[1]/div/select[2]"));
//
//							year2.click();
//
//							
//
//							Select select_year2=new Select(year2);
//
//							List<WebElement>optionss=select_year2.getOptions();
//
//							select_year2.selectByVisibleText("2025");
//
//							
//
//							String Date2 = "24";
//
//							List<WebElement>date2 = driver.findElements(By.xpath("//*[@class='ui-datepicker-calendar']/tbody/tr/td"));
//
//								for(int i=0;i<date2.size();i++)
//
//								{
//
//									String ops = date2.get(i).getText();
//
//									if(ops.equals(Date2))
//
//									{
//
//										date2.get(i).click();
//
//									}
//
//								}

//							driver.navigate().refresh();

								

			driver.findElement(By.xpath("//span[@id='select2-reasondummy-container']")).click();

			// Wait for the dropdown options to be visible
			List<WebElement> drpdwnOptions = mywait.until(
			    ExpectedConditions.presenceOfAllElementsLocatedBy(
			        By.xpath("//*[@id='select2-reasondummy-results']/li")
			    )
			);

			
			for (WebElement option : drpdwnOptions) {
			    if (option.getText().trim().equals("Proof of return at airport")) {
			        option.click();
			        break;
			    }
			}

			
//			driver.navigate().refresh();(optional)

//			// Wait again after refresh(optional)
//			mywait.until(ExpectedConditions.presenceOfElementLocated(By.id("billname")));

			// Re-locate the element after refresh
			WebElement bill = driver.findElement(By.id("billname"));
			bill.sendKeys("Aman Thakur");

				

	        }
	    }
	

	

