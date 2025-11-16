package a_Locators;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class B02_XPathDemo {

	public static void main(String[] args) {
		
		WebDriver driver = new ChromeDriver();
		driver.get("https://demo.nopcommerce.com/");
		driver.manage().window().maximize();
		
		//XPath with single attribute
		
		//driver.findElement(By.xpath("//input[@type=\"text\"]")).sendKeys("T-shirt");
		
		//XPath with single attributes
		
		//driver.findElement(By.xpath("//input[@type=\"text\"][@placeholder=\"Search store\"]")).sendKeys("T-shirts");
		
		//XPath with 'and' 'or' Operators
		
		//driver.findElement(By.xpath("//input[@type=\"text\"and @placeholder=\"Search store\"]")).sendKeys("T-shirts");
		
		//XPath with inner text - text()
		
		//driver.findElement(By.xpath("a[text()='Desktops'")).click();
		
		
		//boolean displayedstatus = driver.findElement(By.xpath("//strong[normalize-space()='Featured products']")).isDisplayed();
		//System.out.println(displayedstatus);
		
		
		//String value =  driver.findElement(By.xpath("//strong[normalize-space()='Featured products']")).getText();
	    //System.out.println(value);
	    
	    // XPath with contains()
	    
	    //input[contains(@attribute,'value']
	    
	    //driver.findElement(By.xpath("//input[contains(@placeholder,'Sea')]")).sendKeys("T-shirts");
	    
	    // XPath with Starts-with()
	    
	    driver.findElement(By.xpath("//input[starts-with(@placeholder,'Sea')]")).sendKeys("T-shirts");
	    
	    //Chained XPath
	    
		boolean displayedstatus = driver.findElement(By.xpath("//div[@class='header-logo']/a/img")).isDisplayed();
		System.out.println(displayedstatus);
		
		//XPath axes
		
		//parent
		//child
		//ancestor
		//Descendant
		//following
		//folowing-sibiling
		//preceding-sibiling
	}

}
