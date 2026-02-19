//  How to handle dropdown        
// https://grotechminds.com/registration/
package module4;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class Assignment124 {

	public static void main(String[] args) throws InterruptedException 
	{
		ChromeDriver driver= new ChromeDriver();
		driver.get("https://grotechminds.com/registration/");
		driver.manage().window().maximize();
		
		Thread.sleep(2000);
		WebElement skill= driver.findElement(By.id("Skills"));
		Select s= new Select(skill);
		s.selectByIndex(2);
			
		WebElement technicalSkill=driver.findElement(By.id("nontechnicalskills"));
		Select s1= new Select(technicalSkill);
		s1.selectByValue("History");
		
	}

}
