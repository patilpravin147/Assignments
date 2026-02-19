// Automate all componnets of JSAM Application using Absolute xpath

package module4;

import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;

public class Assignment120 
{
	public static void main(String[] args) throws InterruptedException
	{
		ChromeDriver driver = new ChromeDriver();
		driver.get("D:\\GroTechminds\\Assignments\\Selenium\\learningHTML1.html");
		driver.manage().window().maximize();
		
		Thread.sleep(2000);
		
		driver.findElement(By.xpath("html/body/input[1]")).sendKeys("mkt@grotechmind.com");
		Thread.sleep(1000);
		driver.findElement(By.xpath("html/body/input[2]")).sendKeys("GrotechMinds");
		Thread.sleep(1000);
		driver.findElement(By.xpath("html/body/input[3]")).sendKeys("password@123");
		Thread.sleep(1000);
		driver.findElement(By.xpath("html/body/form/input[1]")).sendKeys("Pravin");
		
		driver.findElement(By.xpath("html/body/form[2]/input[2]")).click();
		Thread.sleep(1000);
		driver.findElement(By.xpath("html/body/input[4]")).click();
		Thread.sleep(1000);
		driver.findElement(By.xpath("html/body/input[6]")).click();
		driver.findElement(By.xpath("html/body/a")).click();
		
	}
}
