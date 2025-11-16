package j_Slider_KeyboardActions_Tab_Windows;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class SliderDemo {

	public static void main(String[] args) {
		
		WebDriver driver = new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
		driver.get("https://jqueryscript.net/demo/Price-Range-Slider-jQuery-UI/");
		driver.manage().window().maximize();
		
		Actions act = new Actions(driver);
		
		WebElement minslider = driver.findElement(By.xpath("//div[@id='slider-range']//span[1]"));
		System.out.println("Location of minslider" +minslider.getLocation());
		
		act.dragAndDropBy(minslider, 100,249).perform();
		
		System.out.println("Location of minslider" +minslider.getLocation());
		
		WebElement maxslider = driver.findElement(By.xpath("//div[@id='slider-range']//span[2]"));
		
		System.out.println("Location of maxslider" +maxslider.getLocation());
		
		act.dragAndDropBy(maxslider, -273, 256).perform();
		
		System.out.println("Location of maxslider" +maxslider.getLocation());
				
		}

}
