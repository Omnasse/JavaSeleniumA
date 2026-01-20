package AutomationTesting;

import org.openqa.selenium.chrome.ChromeDriver;

public class flipKartWebSite {

	public static void main(String[] args) throws InterruptedException {
		// open the browser
		
		ChromeDriver driver = new ChromeDriver();
		
		// Maximize the browser
		
		driver.manage().window().maximize();
		
		// Enter into the flipkart 
		
		driver.get("https://flipkart.com");
		
		//close the browser
		Thread.sleep(5000);
		
		driver.close();
	}

}
