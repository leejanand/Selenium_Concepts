package l_Screenshots_Headless_SSL_Ad_Block_Extensions;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

public class HandleSSL {

	public static void main(String[] args) {
	
		ChromeOptions options = new ChromeOptions();
		options.setAcceptInsecureCerts(true);// accepts SSL certificates
		
		WebDriver driver = new ChromeDriver(options);
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
		driver.get("https://expired.badssl.com/");
		driver.manage().window().maximize();
		
		String act_title = driver.getTitle();
		System.out.println(act_title);
		driver.quit();

	}

}
