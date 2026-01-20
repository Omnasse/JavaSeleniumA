package DropDownMenu;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class getOption {

	public static void main(String[] args) throws Exception {
		ChromeDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		Thread.sleep(2000);
		driver.get("file:///C:/Users/HP/Downloads/demo-1.html");
		Thread.sleep(3000);
		WebElement singleSelect = driver.findElement(By.id("standard_cars"));
		Select sel = new Select(singleSelect);
		
		List<WebElement>  option = sel.getOptions();
		int i = 0 ;
		
		for(WebElement web:option) {
			sel.selectByIndex(i++);
			Thread.sleep(1500);
		}
		Thread.sleep(3000);
		driver.close();

	}

}
