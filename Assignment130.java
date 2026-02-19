// Assignment130 
//WAP to launch amazon and hoverover Change Language and click on मराठी
package module4;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class Assignment130 
{
	public static void main(String[] args) throws InterruptedException
	{
		ChromeDriver driver= new ChromeDriver();
		driver.get("https://www.amazon.in/");
		driver.manage().window().maximize();
		Thread.sleep(2000);
		
		WebElement e1=driver.findElement(By.xpath("//div[text()='EN']"));
		
		Actions act= new Actions(driver);
		act.moveToElement(e1).perform();
		
		Thread.sleep(2000);
		
		WebElement e2=driver.findElement(By.xpath("//span[text()='मराठी']"));
		Thread.sleep(2000);
		act.moveToElement(e2).perform();
		e2.click();
	}

}
