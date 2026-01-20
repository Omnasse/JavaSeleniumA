package AutomationTesting;

import org.openqa.selenium.chrome.ChromeDriver;

public class tribesindia {
	public static void main(String[]args) throws InterruptedException {
		ChromeDriver drive = new ChromeDriver();
		drive.manage().window().maximize();
        drive.get("https://tribesindia.com/");
        
        Thread.sleep(6000);
        
        drive.close();   

	}
}
