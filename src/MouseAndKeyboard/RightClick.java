package MouseAndKeyboard;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class RightClick {
	   
	    public static void main(String[] args) throws Exception {
	    	ChromeDriver driver = new ChromeDriver();
	    	driver.manage().window().maximize();
	    	Thread.sleep(1000);
	    	driver.get("https://demo.guru99.com/test/simple_context_menu.html");
	    	Thread.sleep(2000);
	    	Actions act = new Actions(driver);
	        WebElement rightClick = driver.findElement(By.xpath("//span[text()='right click']"));
	        WebElement copy = driver.findElement(By.xpath("//span[text()='Copy]"));
	        act.contextClick(rightClick);
	        
	    	
	    	
	    }
}
