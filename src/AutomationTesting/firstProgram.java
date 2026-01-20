package AutomationTesting;

import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;

public class firstProgram {
	public static void main(String[] args) {
		ChromeDriver driver = new ChromeDriver();
		EdgeDriver drivers = new EdgeDriver();
				driver.close();
				drivers.close();
	}

}
