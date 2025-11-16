package i_Mouse_Actions;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class B24_MouseOverAction {

	// Mouse hover ----- moveToElement(element)
	// right click------ contextClick(element)
	// double click -----doubleClick(element)
	// Drag and Drop ----dragandDrop(source element, targetelement)
	
	
	
	public static void main(String[] args) {
		
		WebDriver driver = new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
		driver.get("https://tutorialsninja.com/demo/");
		driver.manage().window().maximize();
		
		WebElement Desktops = driver.findElement(By.xpath("//a[normalize-space()='Desktops']"));
		WebElement Mac = driver.findElement(By.xpath("//a[normalize-space()='Mac (1)']"));
		
		Actions act = new Actions(driver);
		// Build - Create an action
		// Perform - Complete an action
		
		//Mouse hover 
		//act.moveToElement(Desktops).moveToElement(Mac).click().build().perform();
		
		act.moveToElement(Desktops).moveToElement(Mac).click().perform();
		
		
		

	}

}
