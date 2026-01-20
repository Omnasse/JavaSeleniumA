package DropDownMenu;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class singleSelect {
	
	public static void main(String[] args) throws Exception {
		ChromeDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		Thread.sleep(2000);
		driver.get("file:///C:/Users/HP/Downloads/demo-1.html");
		Thread.sleep(2000);
		WebElement singleSelect = driver.findElement(By.id("standard_cars"));
		Select sel = new Select(singleSelect);
//		sel.selectByVisibleText("BMW");
//		Thread.sleep(1000);
//		sel.selectByValue("jgr");
//		Thread.sleep(1000);
		sel.selectByIndex(0);
		Thread.sleep(2000);
		sel.selectByIndex(1);
		Thread.sleep(2000);
		sel.selectByIndex(2);
		Thread.sleep(2000);
		sel.selectByIndex(3);
		Thread.sleep(2000);
		sel.selectByIndex(4);
		Thread.sleep(1000);
		sel.selectByIndex(5);
		Thread.sleep(1000);
		sel.selectByIndex(6);
		Thread.sleep(1000);
		sel.selectByIndex(7);
		Thread.sleep(1000);
		sel.selectByIndex(8);
		Thread.sleep(1000);
		sel.selectByIndex(9);
		Thread.sleep(1000);
		sel.selectByIndex(10);
		Thread.sleep(1000);
		sel.selectByIndex(11);
		Thread.sleep(1000);
		
		
		if(sel.isMultiple()) {
			System.out.println("given DropDown mwnu is Multi Selects");
			sel.deselectAll();
		}else {
			System.out.println("given DropDown menu is single selects");
		}
		driver.close();
	}

}
