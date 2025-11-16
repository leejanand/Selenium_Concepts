package d_CheckBox_Alerts;

import java.time.Duration;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class B12_HandleAlert {

	public static void main(String[] args) 
	{
		WebDriver driver = new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get("https://the-internet.herokuapp.com/javascript_alerts");
		driver.manage().window().maximize();
		
		//1. Normal alert with OK button
		
		/*
		driver.findElement(By.xpath("//button[@onclick='jsAlert()']")).click();
		Alert myalert = driver.switchTo().alert();
		System.out.println(myalert.getText());
		myalert.accept();
		*/
		
		// 2. Confirmation alert OK & Cancel
		/*
		driver.findElement(By.xpath("//button[@onclick='jsConfirm()']")).click();
		driver.switchTo().alert().accept();       // Close the alert using OK Button
		driver.switchTo().alert().dismiss();	  // Close the alert using Cancel Button
		*/
		
		// 3. Prompt alert input box
		
		driver.findElement(By.xpath("//button[@onclick='jsPrompt()']")).click();
		Alert mynalert = driver.switchTo().alert();
		mynalert.sendKeys("Welcome");
		mynalert.accept();
	}

}
