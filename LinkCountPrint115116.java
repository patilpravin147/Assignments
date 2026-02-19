//Assignment 115,116
package module4;

import java.util.ArrayList;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class LinkCountPrint115116 
{

	public static void main(String[] args) throws InterruptedException 
	{
		ChromeDriver driver = new ChromeDriver();
		driver.get("https://grotechminds.com/automate-me/");
		driver.manage().window().maximize();
		Thread.sleep(1000);
		
		List<WebElement> anchortags=driver.findElements(By.tagName("a"));
		
		System.out.println(anchortags.size());			//Assignment no 116 
		
		/*
		 * for(int i=0; i < anchortags.size() ; i++) {
		 * System.out.print(anchortags.get(i).getText()); //Assignment no 117 }
		 */
		
		for(WebElement links : anchortags)
		{
			System.out.println(links.getText());
			//System.out.println(links.getAttribute("text"));
		}
		Thread.sleep(2000);
		driver.quit();
	}
}
