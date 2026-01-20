package AutomationTesting;

import org.openqa.selenium.chrome.ChromeDriver;

public class nykaa {

	public static void main(String[] args)throws InterruptedException  {
		ChromeDriver driver = new ChromeDriver();
		
		driver.manage().window().maximize();
        driver.get("https://www.nykaa.com/");
        
        Thread.sleep(6000);
        
        driver.close();   

	}

}
