import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.time.Duration;

import org.apache.poi.EncryptedDocumentException;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.Test;

public class employeeTest {

	@Test
	public void createEmployee() throws EncryptedDocumentException, IOException, InterruptedException {
		
		WebDriver driver=new ChromeDriver();
		
		driver.manage().window().maximize();
		
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		
		driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
		
		driver.findElement(By.xpath("//input[@name='username']")).sendKeys("Admin");
		
		driver.findElement(By.xpath("//input[@name='password']")).sendKeys("admin123");
		
		driver.findElement(By.xpath("//button[@type='submit']")).click();
		
		WebElement ele = driver.findElement(By.xpath("//h6[text()='Dashboard']"));
		
		String actualResult = ele.getText();
		
		WebDriverWait wait=new WebDriverWait(driver, Duration.ofSeconds(10));
		
		wait.until(ExpectedConditions.visibilityOf(ele));
		
		String expectedResult="Dashboard";
		
		Assert.assertEquals(actualResult, expectedResult);
		
		driver.findElement(By.xpath("//span[text()='PIM']")).click();
		
		String actual=driver.findElement(By.xpath("//h6[.='PIM']")).getText();
		
		String expected="PIM";
		
		Assert.assertEquals(actual, expected);
		
		driver.findElement(By.xpath("//a[.='Add Employee']")).click();
		
		FileInputStream fis=new FileInputStream("./src/main/resources/Employee Testdata.xlsx");
		
		Workbook wb = WorkbookFactory.create(fis);
		
		Sheet sh = wb.getSheet("Employees");
		
		int row = sh.getPhysicalNumberOfRows();
		
		//int cell=sh.getRow(0).getPhysicalNumberOfCells();
		
		//WebDriverWait w=new WebDriverWait(driver, Duration.ofSeconds(10));
		
		for (int i = 1; i < row; i++) {
			
//			for (int j = 0; j < cell; j++) {
//				
//				String rc = sh.getRow(i).getCell(j).toString();
//				
//				System.out.print(rc+"       ");
//			}
			 Row r= sh.getRow(i);

			    String firstName = r.getCell(0).toString();
			    String middleName = r.getCell(1).toString();
			    String lastName = r.getCell(2).toString();

			    wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//input[@name='firstName']")));
			    
			    WebElement fname = driver.findElement(By.xpath("//input[@name='firstName']"));
			    Thread.sleep(10);
			    WebElement mname = driver.findElement(By.xpath("//input[@name='middleName']"));
			    Thread.sleep(10);
			    WebElement lname = driver.findElement(By.xpath("//input[@name='lastName']"));
			    
			    Thread.sleep(20);
			    
			    fname.sendKeys(firstName);
			    Thread.sleep(10);
			    
			    mname.sendKeys(middleName);
			    Thread.sleep(10);
			    
			    lname.sendKeys(lastName);
			    Thread.sleep(10);
			    
			    driver.findElement(By.xpath("//button[text()=' Save ']")).click();
			    
		}
		
		
		
		
		
	}
}
