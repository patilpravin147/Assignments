//Assignment 113
//WAP to login to Facebook using id locator.
package module4;

import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;

public class FacebookLogin113 {

	public static void main(String[] args) throws Exception 
	{
		ChromeDriver driver = new ChromeDriver();
		driver.get("https://www.facebook.com/");
		
		driver.findElement(By.id("email")).sendKeys("9049597666");
		driver.findElement(By.id("pass")).sendKeys("abc@123");
		driver.findElement(By.name("login")).click();
		
		Thread.sleep(2000);
		//driver.quit();
	}
}
