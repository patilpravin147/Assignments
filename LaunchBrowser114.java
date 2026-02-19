//Assignment 114
//WAP using   1)getTitle()    2)getCurrentUrl()   3)driver.close()   4)driver.quit()

package module4;
import org.openqa.selenium.chrome.ChromeDriver;

public class LaunchBrowser114 
{
	public static void main(String[] args) 
	{
		ChromeDriver driver = new ChromeDriver();
				driver.get("https://www.flipkart.com/");
				String title=driver.getTitle();
				System.out.println("Title is : "+title);
				
				String url=driver.getCurrentUrl();
				System.out.println("URL : "+url);
				
				driver.quit();
				//driver.close();
	}
}
