package AutomationTesting;

import org.openqa.selenium.chrome.ChromeDriver;

public class Myntra {
   public static void main(String[]args) throws InterruptedException {
	   
	   ChromeDriver driver = new ChromeDriver();
	   
	   driver.manage().window().maximize();
	   
	   driver.get("https://www.myntra.com/");
	   
	   Thread.sleep(6000);
	   
	   driver.close();
	   
   }
}
