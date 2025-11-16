package e_Frames_iframes;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class B15_HandleFrames {

	public static void main(String[] args) {

		WebDriver driver = new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get("https://ui.vision/demo/webtest/frames/");
		driver.manage().window().maximize();

		// frame 1

		WebElement frame1 = driver.findElement(By.xpath("//frame[@src=\"frame_1.html\"]"));

		driver.switchTo().frame(frame1); // switch to frame1

		driver.findElement(By.xpath("//input[@name='mytext1']")).sendKeys("Welcome");

		driver.switchTo().defaultContent(); // go back to page

		// frame2

		WebElement frame2 = driver.findElement(By.xpath("//frame[@src=\"frame_2.html\"]"));

		driver.switchTo().frame(frame2);

		driver.findElement(By.xpath("//input[@name='mytext2']")).sendKeys("Leej");

		driver.switchTo().defaultContent(); // go back to page

		// frame3

		WebElement frame3 = driver.findElement(By.xpath("//frame[@src=\"frame_3.html\"]"));

		driver.switchTo().frame(frame3);

		driver.findElement(By.xpath("//input[@name='mytext3']")).sendKeys("Java");
		
		// Inner frame frame inside frame 3
		
		driver.switchTo().frame(0); // Switching o frame using index
		
		driver.findElement(By.xpath("//div[@id='i9']//div[@class='AB7Lab Id5V1']")).click();
		
		driver.switchTo().defaultContent(); // go back to page
		
		// frame 5
		
		WebElement frame5 = driver.findElement(By.xpath("//frame[@src=\"frame_5.html\"]"));
		driver.switchTo().frame(frame5);
		
		driver.findElement(By.xpath("//input[@name='mytext5']")).sendKeys("Selenium");
		
		driver.findElement(By.xpath("//a[normalize-space()='https://a9t9.com']")).click();
			
		WebElement Logo = driver.findElement(By.xpath("//img[@alt='Ui.Vision by a9t9 software - Image-Driven Automation']"));
		
		if(Logo.isDisplayed())
		{
			System.out.println("Logo is dispalyed");
		}
		
		/*
		 * JavascriptExecutor js = (JavascriptExecutor)driver;
		 * 
		 * js.executeScript("arguments[0].click();",Logo);
		 */
		
		}

}
