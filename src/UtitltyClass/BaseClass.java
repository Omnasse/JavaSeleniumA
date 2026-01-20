package UtitltyClass;

import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;

public class BaseClass {
	// Globale ChromeDriver 
	public static ChromeDriver driver= null;
	public static void preCondition() throws InterruptedException{
		driver = new ChromeDriver();
		driver.manage().window().maximize();
		Thread.sleep(2000);
		driver.get("https://demowebshop.tricentis.com/");	
	}
	public static void login  () {
		driver.findElement(By.className("ico-login")).click();
		driver.findElement(By.id("Email")).sendKeys("omnase95@gmail.com");
		driver.findElement(By.id("password")).sendKeys("Admin02");
		driver.findElement(By.cssSelector(".button-1.login-button")).click();
	}
	public static void logout() {
	driver.findElement(By.xpath("//a[text()='Log out']")).click();
	}
	public static void postConditions() {
		driver.quit();  	
	}
}
