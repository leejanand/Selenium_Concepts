package l_Screenshots_Headless_SSL_Ad_Block_Extensions;

import java.io.File;
import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

public class EnableExtensionsAtRuntime {

	public static void main(String[] args) {
		
		ChromeOptions options = new ChromeOptions();
		
		File file = new File("D:\\dev\\WorkSE\\Selenium_Eclipse\\iProctor-Extension-Assess-App-Chrome-Web-Store.crx");
		options.addExtensions(file);
		
		WebDriver driver = new ChromeDriver(options);
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
		driver.get("https://demoaicandidate.assessapp.com.au/");
		driver.manage().window().maximize();
		

	}

}
