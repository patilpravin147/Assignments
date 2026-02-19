package module4;

import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;

public class searchProductAmazon 
{
	public static void main(String[] args) throws Exception 
	{
		ChromeDriver driver= new ChromeDriver();
		driver.get("https://www.amazon.in/");
		driver.manage().window().maximize();
		
		driver.findElement(By.name("field-keywords")).sendKeys("Shoes");
		Thread.sleep(1000);
		
		driver.findElement(By.id("nav-search-submit-button")).click();
		
		
	}
}
