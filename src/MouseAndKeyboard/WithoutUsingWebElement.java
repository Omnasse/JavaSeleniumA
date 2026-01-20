package MouseAndKeyboard;

import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;

public class WithoutUsingWebElement {
	
	
	 public static void main(String[] args) throws InterruptedException {
		 WebDriver driver = new ChromeDriver();
		 driver.manage().window().maximize();
		 driver.get("https://demowebshop.tricentis.com/");
		 Thread.sleep(2000);
		 Actions act = new Actions(driver);
		 act.keyDown(Keys.TAB).perform();
		 Thread.sleep(1000);
		 act.keyDown(Keys.TAB).perform();
		 Thread.sleep(1000);
		 act.keyDown(Keys.TAB).perform();
		 Thread.sleep(1000);
		 act.keyDown(Keys.TAB).perform();
		 Thread.sleep(1000);
		 act.keyDown(Keys.TAB).perform();
		 Thread.sleep(1000);
		 act.keyDown(Keys.TAB).perform();
		 Thread.sleep(1000);
		 act.sendKeys("Good morning Wekeup").perform();
		 
		 
	}

	

}
