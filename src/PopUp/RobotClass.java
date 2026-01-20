package PopUp;

import java.awt.AWTException;
import java.awt.Robot;
import java.awt.event.KeyEvent;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class RobotClass {
	public static void main(String[] args) throws InterruptedException, AWTException {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://opensource-demo.orangehralive.com/web/index.php/auth/login");
		Thread.sleep(2000);
		Robot bot = new Robot();
		bot.keyPress(KeyEvent.VK_O);
		Thread.sleep(500);
		bot.keyPress(KeyEvent.VK_M);
		Thread.sleep(500);
		
		bot.keyRelease(KeyEvent.VK_O);
		bot.keyRelease(KeyEvent.VK_M);
		
	}

}
