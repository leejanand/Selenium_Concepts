package k_JavascriptExecutor_ScrollPages_UploadFiles;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Fileupload {

	public static void main(String[] args) {
		
		WebDriver driver = new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
		driver.get("https://testautomationpractice.blogspot.com/");
		driver.manage().window().maximize();
		JavascriptExecutor js = (JavascriptExecutor)driver;
		
		// 1) Single File Upload
		//WebElement ele = driver.findElement(By.xpath("//input[@id='singleFileInput']"));
		//js.executeScript("arguments[0].scrollIntoView();",ele);
		//ele.sendKeys("D:\\_MG_2470.jpg");
		
		// 2) Multiple File Upload
		WebElement ele = driver.findElement(By.xpath("//input[@id='multipleFilesInput']"));
		js.executeScript("arguments[0].scrollIntoView();",ele);
		String file1 = "D:\\_MG_2470.jpg";
		String file2 = "D:\\857.zip";
		
		ele.sendKeys(file1+"\n"+file2);
		
		

	}

}
