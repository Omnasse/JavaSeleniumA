package DropDownMenu;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class muplitySelects {

	public static void main(String[] args) throws InterruptedException {
     ChromeDriver driver = new ChromeDriver();
     driver.manage().window().maximize();
     Thread.sleep(1000);
     driver.get("file:///C:/Users/HP/Downloads/demo-1.html");
     Thread.sleep(2000);
     WebElement multiSelect = driver.findElement(By.id("multiple_cars"));
     Select sel = new Select(multiSelect);
     sel.selectByVisibleText("Audi");
     Thread.sleep(2000);
     sel.selectByValue("bmw");
     Thread.sleep(2000);
     sel.selectByIndex(3);
     Thread.sleep(2000);
     sel.deselectAll();
     Thread.sleep(3000);
     driver.close();
	}

}
