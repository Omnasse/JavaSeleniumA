package PopUp;
import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import java.time.Duration;

public class DemoWebShopAutomation {
	
	
	
	public static void main(String[] args) throws InterruptedException {

        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait( Duration.ofSeconds(10));

        driver.get("https://demowebshop.tricentis.com/");

        JavascriptExecutor js = (JavascriptExecutor) driver;

        js.executeScript("window.scrollBy(0, 1000)");

        driver.findElement(By.linkText("Facebook")).click();
        Thread.sleep(2000);
        driver.switchTo().window(driver.getWindowHandles().stream().skip(1).findFirst().get());

      
        driver.findElement(By.id("email")).sendKeys("testemail@gmail.com");
        driver.findElement(By.id("pass")).sendKeys("password123");
        driver.close(); 
        driver.switchTo().window(driver.getWindowHandles().iterator().next());

    
        driver.findElement(By.linkText("Twitter")).click();
        Thread.sleep(2000);
        driver.switchTo().window(driver.getWindowHandles().stream().skip(1).findFirst().get());

        driver.findElement(By.xpath("//span[text()='Create account']")).click();
        Thread.sleep(1500);
        driver.findElement(By.name("name")).sendKeys("Test User");
        driver.findElement(By.name("phone_number")).sendKeys("9999999999");
        driver.close();
        driver.switchTo().window(driver.getWindowHandles().iterator().next());

        driver.findElement(By.linkText("YouTube")).click();
        Thread.sleep(2000);
        driver.switchTo().window(driver.getWindowHandles().stream().skip(1).findFirst().get());

        driver.findElement(By.name("search_query")).sendKeys("Flying Beast" + Keys.ENTER);
        Thread.sleep(2000);
        driver.close();
        driver.switchTo().window(driver.getWindowHandles().iterator().next());

        driver.findElement(By.linkText("Google")).click();
        Thread.sleep(2000);
        driver.switchTo().window(driver.getWindowHandles().stream().skip(1).findFirst().get());

        Actions act = new Actions(driver);
        WebElement adminMenu = driver.findElement(By.xpath("//a[contains(text(),'Admin &')]"));
        act.moveToElement(adminMenu).perform();
        Thread.sleep(1000);

        driver.findElement(By.linkText("Google Vault")).click();
        Thread.sleep(2000);
        driver.close();

        driver.switchTo().window(driver.getWindowHandles().iterator().next());

        driver.findElement(By.id("small-searchterms")).sendKeys("jewellary");
        driver.findElement(By.cssSelector("input[type='submit']")).click();

        driver.quit();
    }

}
