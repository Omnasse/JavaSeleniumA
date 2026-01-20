package ActionsClass;

import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.Keys;

public class TestCase {
	          public static ChromeDriver driver= null;
	          public static  String email = "omnase6564@gmail.com";
	          public static String prefix = email.replaceAll("[0-9]+@gmail.com", "");
              public static int newNumber = (int)(Math.random() * 9000) + 1000;
              public static String newEmail = prefix + newNumber + "@gmail.com"; 
  	          public static String password = "OmNase@123";
  	          
public static void  register() throws InterruptedException {
	    	 driver = new ChromeDriver();
	    	 driver.manage().window().maximize();
	    	 Thread.sleep(1000);
	    	 driver.get("https://demowebshop.tricentis.com/");
	    	 Actions act = new Actions(driver);
	    	 act.keyDown(Keys.TAB).perform();					
	    	 Thread.sleep(1000);
	    	 act.keyDown(Keys.TAB).perform();
	    	 act.keyUp(Keys.TAB).perform();
	    	 act.keyDown(Keys.ENTER).perform();
	    	 for(int i = 0; i<25; i++) {
	    		  act.keyDown(Keys.TAB).perform(); 
	    	 }
	    	 act.keyUp(Keys.TAB).perform();
	    	 act.keyDown(Keys.ARROW_LEFT).perform();
	    	 act.keyDown(Keys.ARROW_RIGHT).perform();
	    	 act.keyDown(Keys.TAB).perform();
	    	 act.sendKeys("Om").perform();
	    	 act.keyDown(Keys.TAB).perform();
	    	 act.sendKeys("Nase").perform();
	    	 act.keyDown(Keys.TAB).perform();
	    	 act.sendKeys(newEmail).perform();
	    	 act.keyDown(Keys.TAB).perform();
	    	 act.sendKeys(password).perform();
	    	 act.keyDown(Keys.TAB).perform();
	    	 act.sendKeys(password).perform();
	    	 act.keyDown(Keys.TAB).perform();  
	    	 act.keyUp(Keys.TAB).perform();
	    	 act.keyDown(Keys.ENTER).perform();
	    	 for(int i = 0; i<25; i++) {
	    		  act.keyDown(Keys.TAB).perform();
	    	 }
	    	 act.keyUp(Keys.TAB).perform();
	    	 act.keyDown(Keys.ENTER).perform();
}
public static void login() throws InterruptedException {
	    	Actions actt = new Actions(driver);
	    	for(int i = 0 ; i<3; i++) {
	    		actt.keyDown(Keys.TAB).perform();	
	    	}
	    	actt.keyUp(Keys.TAB).perform();
	    	actt.keyDown(Keys.ENTER).perform();
    		actt.keyDown(Keys.TAB).perform();	
    		actt.keyDown(Keys.TAB).perform();	
    		actt.keyDown(Keys.TAB).perform();
	    	actt.keyUp(Keys.TAB).perform();
	    	actt.keyDown(Keys.ENTER).perform();
            actt.sendKeys(newEmail);
    		actt.keyDown(Keys.TAB).perform();
            actt.sendKeys(password);
    		actt.keyDown(Keys.TAB).perform();
	    	actt.keyUp(Keys.TAB).perform();
	    	actt.keyDown(Keys.ENTER).perform();
    		actt.keyDown(Keys.TAB).perform();
    		actt.keyDown(Keys.TAB).perform();
	    	actt.keyUp(Keys.TAB).perform();
	    	Thread.sleep(3000);
	    	driver.close();
	    }
}
