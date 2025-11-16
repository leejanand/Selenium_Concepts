package b_WebDriver_Methods;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class B04_ConditionalMethods {

	public static void main(String[] args) {
		
		WebDriver driver = new ChromeDriver();
		driver.get("https://demo.nopcommerce.com/register");
		driver.manage().window().maximize();
		
		//isDisplayed()
		
		//WebElement logo = driver.findElement(By.xpath("//div[@class='header-logo']/a/img"));
		//System.out.println("Display Status of logo:" +logo.isDisplayed());
		
		//isEnabled()
		
		boolean status = driver.findElement(By.xpath("//input[@id=\"FirstName\"]")).isEnabled();
		System.out.println("Enabled Status:" +status);
		
		//isSelected()
		WebElement male_rd = driver.findElement(By.xpath("//input[@id='gender-male']"));
		WebElement female_rd = driver.findElement(By.xpath("//input[@id='gender-female']"));
		
		System.out.println("Before Selection");
		System.out.println(male_rd.isSelected());
		System.out.println(female_rd.isSelected());
		
		System.out.println("After selecting Male ");
		male_rd.click();
		System.out.println(male_rd.isSelected());
		System.out.println(female_rd.isSelected());

		System.out.println("After selecting Female ");
		female_rd.click();
		System.out.println(male_rd.isSelected());
		System.out.println(female_rd.isSelected());
		
		boolean newsletterstatus = driver.findElement(By.xpath("//input[@id='Newsletter']")).isSelected();
		System.out.println(newsletterstatus);
		
		
	}

}
