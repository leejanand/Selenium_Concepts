package i_Mouse_Actions;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class B26_Double_Click {
	
	// <input id="xyz"> welcome</input>
	
	// getText() --- returns the inner text --welcome
	// getAttribute() --- returns the value of the attribute --xyz

	public static void main(String[] args) {
		

		WebDriver driver = new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
		driver.get("https://www.w3schools.com/tags/tryit.asp?filename=tryhtml5_ev_ondblclick3");
		driver.manage().window().maximize();
		
		driver.switchTo().frame("iframeResult");
		
		WebElement Box1 = driver.findElement(By.xpath("//input[@id='field1']"));
		WebElement Box2 = driver.findElement(By.xpath("//input[@id='field2']"));
		WebElement Button = driver.findElement(By.xpath("//button[normalize-space()='Copy Text']"));
		
		Box1.clear();
		Box1.sendKeys("Hello");
		
		Actions act = new Actions(driver);
		act.doubleClick(Button).perform();
		
		@SuppressWarnings("deprecation")
		String text = Box2.getAttribute("value");
		
		if(text.equals("Hello"))
		{
			System.out.println("Text Copied");
		}
		else
		{
			System.out.println("Text not Copied");
		}
		
		//input[@id='field1']
		//input[@id='field2']
		//button[normalize-space()='Copy Text']
	}

}
