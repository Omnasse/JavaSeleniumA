package DropDownMenu;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class clickAndHold {
	
	   public static void main(String[] args) throws Exception {
		ChromeDriver  driver = new ChromeDriver();
		driver.manage().window().maximize();
		Thread.sleep(1500);
		driver.get("https://demo.automationtesting.in/Static.html");
		Thread.sleep(3000);
		Actions act = new Actions(driver);
		WebElement source = driver.findElement(By.id("angular"));
		WebElement targert = driver.findElement(By.id("droparea"));
		act.clickAndHold(source).release(targert).perform();
		Thread.sleep(2000);
		driver.close();											
	}
	  
}
