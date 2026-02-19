//Assignment 131
// How to drag and drop and revert them back
package module4;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class Assignment131 
{
	public static void main(String[] args) throws InterruptedException
	{
		ChromeDriver driver= new ChromeDriver();
		driver.get("https://grotechminds.com/drag-and-drop/");
		driver.manage().window().maximize();
		
		Thread.sleep(2000);
		Actions act = new Actions(driver);
		WebElement drag=driver.findElement(By.id("container-1"));
		WebElement drop=driver.findElement(By.id("div2"));
		
		act.dragAndDrop(drag, drop).perform();
		
		Thread.sleep(2000);
		act.dragAndDrop(drop,drag).perform();
	}
}
