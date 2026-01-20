package DropDownMenu;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class Scorlling {
	
	public static void main(String[]args) throws Exception {
		
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
        Thread.sleep(2000);
		driver.get("https://demo.automationtesting.in/Static.html");
	    Thread.sleep(2000);
		Actions act = new Actions(driver);
		WebElement selenium = driver.findElement(By.id("node"));
		WebElement home = driver.findElement(By.xpath("//a[text()='Home']"));
		act.scrollToElement(selenium).perform();
		Thread.sleep(3000);
		act.scrollToElement(home).perform();
		Thread.sleep(3000);
		driver.close();
		
		 
	}

}
