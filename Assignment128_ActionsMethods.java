// Assignment 128
//https://www.selenium.dev/selenium/web/mouse_interaction.html
//-How to do right click  -How to do double click   - how to do hoverover   -how to do drag and drop    
package module4;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class Assignment128_ActionsMethods 
{
	public static void main(String[] args) throws InterruptedException 
	{
		ChromeDriver driver= new ChromeDriver();
		driver.get("https://www.selenium.dev/selenium/web/mouse_interaction.html");
		driver.manage().window().maximize();
		
		Thread.sleep(2000);
		Actions act = new Actions(driver);
		
		WebElement e1= driver.findElement(By.id("click"));
		act.contextClick(e1).perform();
		
		Thread.sleep(2000);
		WebElement e2= driver.findElement(By.id("clickable"));
		act.doubleClick(e2).perform();
		
		Thread.sleep(2000);
		WebElement drag=driver.findElement(By.xpath("//div[text()='Draggable']"));
		WebElement drop=driver.findElement(By.xpath("//div[text()='Droppable']"));
		
		act.dragAndDrop(drag, drop).perform();
		
		Thread.sleep(2000);
		WebElement hover=driver.findElement(By.id("hover"));
		act.moveToElement(hover).perform();
	}
}
