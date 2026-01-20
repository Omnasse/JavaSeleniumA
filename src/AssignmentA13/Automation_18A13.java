package AssignmentA13;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import java.util.List;
import java.time.Duration;

public class Automation_18A13 {
	public static void main(String[] args) throws InterruptedException {

        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

        driver.get("https://demowebshop.tricentis.com/");

        driver.findElement(By.cssSelector("a.ico-cart")).click();
        driver.navigate().back();

        List<WebElement> addButtons = driver.findElements(By.xpath("//input[@value='Add to cart']"));

        for (WebElement button : addButtons) {
            try {
                button.click();
                Thread.sleep(1000);
            } catch (Exception e) {
                System.out.println("Skipped a product.");
            }
        }

        driver.findElement(By.cssSelector("a.ico-cart")).click();

        Thread.sleep(5000);
        driver.quit();
    }
}