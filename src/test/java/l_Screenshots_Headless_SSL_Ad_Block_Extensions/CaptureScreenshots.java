package l_Screenshots_Headless_SSL_Ad_Block_Extensions;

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
		
		WebDriver driver = new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
		driver.get("https://demo.nopcommerce.com/");
		driver.manage().window().maximize();
		
		//1) Full Page Screenshot
		
		/*
		 * TakesScreenshot ts = (TakesScreenshot)driver;
		 * 
		 * File sourcefile = ts.getScreenshotAs(OutputType.FILE);
		 * 
		 * File targetfile = new
		 * File(System.getProperty("user.dir")+"\\screenshots\\fullpage.png");
		 * 
		 * sourcefile.renameTo(targetfile);
		 */ // copy source file to target file
		
		
		// 2) Capture the screenshot of specific section
		
		/*
		 * WebElement featureProducts = driver.findElement(By.
		 * xpath("//div[@class='product-grid home-page-product-grid']")); File
		 * sourcefile = featureProducts.getScreenshotAs(OutputType.FILE); File
		 * targetfile = new
		 * File(System.getProperty("user.dir")+"\\screenshots\\featureproducts.png");
		 * sourcefile.renameTo(targetfile); // copy source file to target file
		 */
		// 3) Capture the screenshot of specific webelement
		
		WebElement logo = driver.findElement(By.xpath("//img[@alt='nopCommerce demo store']"));
		File sourcefile = logo.getScreenshotAs(OutputType.FILE);
		File targetfile = new File(System.getProperty("user.dir")+"\\screenshots\\logo.png");
		sourcefile.renameTo(targetfile); // copy source file to target file
		driver.quit();

	}

}
