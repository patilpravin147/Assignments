//Assignment 121 Write xpath Absolute xpath for search.
//Assignment 122  Write a xpath on amazon search text box and search shoes.
//Assignment 125 Wap to type something on amazon search and press enter button
package module4;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Assignment121_122_125
{
	public static void main(String[] args) throws InterruptedException 
	{
			ChromeDriver driver= new ChromeDriver();
				driver.get("https://www.amazon.in/");
				driver.manage().window().maximize();
				
				WebElement searchText=driver.findElement(By.xpath("/html/body/div/header/div/div//form/div[2]/div/input"));     	// Assignment 121
				Thread.sleep(1000);
				
				searchText.sendKeys("shoes");																																		// Assignment 122
				
				Thread.sleep(2000);
				driver.findElement(By.xpath("/html/body/div/header/div/div//form/div[3]/div/span/input")).click();					// Assignment 125
	}
}
