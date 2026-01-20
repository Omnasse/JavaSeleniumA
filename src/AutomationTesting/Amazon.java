package AutomationTesting;

import org.openqa.selenium.chrome.ChromeDriver;

public class Amazon {

	public static void main(String[] args)throws InterruptedException  {
	    // open the browser 
		
		ChromeDriver driver = new ChromeDriver();
		
		// Maximize the browser
		
       	
		driver.manage().window().maximize();
		
		//Enter the Amazon 
		
		driver.get("https://Amazon.in");
		Thread.sleep(5000);
		
		driver.close();
		

	}

}
