package k_JavascriptExecutor_ScrollPages_UploadFiles;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class ScrollingPage {

	public static void main(String[] args) throws Exception {
		
		WebDriver driver = new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
		driver.get("https://testautomationpractice.blogspot.com/");
		driver.manage().window().maximize();
		
		//1) Scroll down page by pixel number
		JavascriptExecutor js = (JavascriptExecutor)driver;
		//js.executeScript("window.scrollBy(0,3000)");
		//System.out.println(js.executeScript("return window.pageYOffset;"));
		
		//2) Scroll the element till the page is visible
		
		//WebElement ele = driver.findElement(By.xpath("//a[normalize-space()='Blogger']"));
		//js.executeScript("arguments[0].scrollIntoView();",ele);
		//System.out.println(js.executeScript("return window.pageYOffset;"));
		
		// 3) Scroll the page till end of the page
		
		js.executeScript("window.scrollBy(0,document.body.scrollHeight)");
		System.out.println(js.executeScript("return window.pageYOffset;"));
		
		Thread.sleep(5000);
		// 4 Scroll upto initial position
		
		js.executeScript("window.scrollBy(0,-document.body.scrollHeight)");
		System.out.println(js.executeScript("return window.pageYOffset;"));
		
		
	}

}
