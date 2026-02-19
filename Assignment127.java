// Assignment 127
//How to copy the text and paste it in another component
package module4;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Assignment127 
{
	public static void main(String[] args) throws InterruptedException 
	{
			ChromeDriver driver= new ChromeDriver();
				driver.get("https://grotechminds.com/registration/");
				driver.manage().window().maximize();
				
				WebElement fname=driver.findElement(By.xpath("//input[@name='fname']"));
					fname.sendKeys("Pravin");
					Thread.sleep(1000);
					fname.sendKeys(Keys.CONTROL+"a");
					fname.sendKeys(Keys.CONTROL+"c");
				WebElement lname=driver.findElement(By.xpath("//input[@name='lname']"));
						lname.sendKeys(Keys.CONTROL+"v");
	}
}
