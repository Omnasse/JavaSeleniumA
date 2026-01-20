package PopUp;

import java.time.Duration;

import org.openqa.selenium.chrome.ChromeDriver;

public class omayo {
	public static void main(String[] args) {
		String facebook = "https://www.facebook.com/";
		ChromeDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		driver.get("https://omayo.blogspot.com/");
		
	}

}
