package AutomationTesting;

import org.openqa.selenium.chrome.ChromeDriver;

public class tataCliq {
	public static void main(String[]args) throws InterruptedException {
		ChromeDriver drive = new ChromeDriver();
		drive.manage().window().maximize();
        drive.get("https://www.tatacliq.com/");
        
        Thread.sleep(6000);
        
        drive.close();   

	}

}
