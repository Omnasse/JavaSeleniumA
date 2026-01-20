package AutomationTesting;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class OpenWebsite {
    public static void main(String[] args) throws InterruptedException {
        for (int i = 1; i <= 4; i++) {
            WebDriver driver = new ChromeDriver();
            
            driver.get("https://www.google.com");
            System.out.println("Opened Google - " + i);

            Thread.sleep(2000); // wait 2 seconds

            System.out.println("2 seconds completed!");
            driver.quit();
        }
    }
}
