package j_Slider_KeyboardActions_Tab_Windows;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WindowType;
import org.openqa.selenium.chrome.ChromeDriver;

public class TabAndWindows {

	public static void main(String[] args) {
		
		WebDriver driver = new ChromeDriver();
		
		driver.get("https://demo.nopcommerce.com/");
		
	//	driver.switchTo().newWindow(WindowType.TAB); // Open New Tab
		
		driver.switchTo().newWindow(WindowType.WINDOW); // Open New Window
		
		driver.get("https://tutorialsninja.com/demo/");
	

	}

}
