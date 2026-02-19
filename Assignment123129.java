//Assignment 123
// Xpath Syntax with text() method 
package module4;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class Assignment123129 
{
	public static void main(String[] args) throws InterruptedException 
	{
		ChromeDriver driver= new ChromeDriver();
		driver.get("https://www.flipkart.com/");
		driver.manage().window().maximize();
		
		Thread.sleep(1000);
		WebElement e1= driver.findElement(By.xpath("//span[text()='Fashion']"));  // Assignment123
		
		Actions action= new Actions(driver);
		action.moveToElement(e1).perform();				// Assignment129
		
		WebElement e2 =driver.findElement(By.linkText("Men's T-Shirts"));
		action.moveToElement(e2).perform();			
		Thread.sleep(1000);
		e2.click();
	}
}
