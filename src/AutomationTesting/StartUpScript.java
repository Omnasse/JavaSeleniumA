package AutomationTesting;

import org.openqa.selenium.*;
import org.openqa.selenium.chrome.*;
public class StartUpScript {
	public static void main(String[] args) throws InterruptedException {
		// open the browser 
		ChromeDriver driver = new ChromeDriver();
		// Maximize the browser
		driver.manage().window().maximize();
		//Enter into DemoWebShop
		driver.get("https://demowebshop.tricentis.com");
		 Thread.sleep(3000); // wait 2 seconds
		//close the browser
//		 WebElement register = driver.findElement(By.className("ico-register"));
//		 register.click();
//		 Thread.sleep(3000);
//			//close the browser
		 driver .findElement(By.name("q")).sendKeys("Chocolate");
		 Thread.sleep(3000);
		 driver.findElement(By.id("pollanswers-1")).click();
		 Thread.sleep(3000);
		 driver.findElement(By.id("pollanswers-2")).click();
		 Thread.sleep(3000);
		 driver.findElement(By.id("pollanswers-3")).click();
		 Thread.sleep(3000);
		 

		 driver.close();
	}

}
