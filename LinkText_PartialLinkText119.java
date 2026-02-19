//Assignment 119
//WAP to click on few links using linktext and partial link text on some other ecommerce application
package module4;

import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;

public class LinkText_PartialLinkText119 
{
	public static void main(String[] args) throws InterruptedException 
	{
		ChromeDriver driver= new ChromeDriver();
			driver.get("https://www.amazon.in/");
			driver.manage().window().maximize();
			Thread.sleep(1000);
			
			driver.findElement(By.partialLinkText("Amazon Web ")).click();
			Thread.sleep(1000);
			driver.quit();
			//driver.findElement(By.linkText("Recalls and Product Safety Alerts")).click();
			
	}
}
