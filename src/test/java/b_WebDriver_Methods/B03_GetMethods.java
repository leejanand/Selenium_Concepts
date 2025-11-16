package b_WebDriver_Methods;

import java.util.Set;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class B03_GetMethods {

	public static void main(String[] args) {
		
		WebDriver driver = new ChromeDriver();
		
		//get(url) -- Opens the url on the browser
		driver.get("https://demo.nopcommerce.com/");
		
		driver.manage().window().maximize();
		
		//getTitle() -- returns the title of the web page
		System.out.println(driver.getTitle());
		
		//getCurrentUrl() -- returns the current url of the page
		System.out.println(driver.getCurrentUrl());
		
		//getPageSource() -- returns the pagesource of the page
		System.out.println(driver.getPageSource());
		
		//getWindowHandle() -- returns the id of the single browser window
		String windowid = driver.getWindowHandle();
		System.out.println("WINDOWID:"+ windowid);
		
		//getWindowHandles() -- returns the id of the multiple browser window
		
		Set<String> windowIds=driver.getWindowHandles();
		System.out.println("WINDOWIDs:"+ windowIds);
		
		//Browser Methods
		//close() - close one browser window at a time
		//quiet() - close all browser window at a time
		
		
	}

}
