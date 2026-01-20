package DropDownMenu;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class getFirstSelectedOption {
	
	   public static void main(String[]args) throws Exception {
		   ChromeDriver driver = new ChromeDriver();
		   driver.manage().window().maximize();
		   Thread.sleep(2000);
		   driver.get("file:///C:/Users/HP/Downloads/demo-1.html");
		   Thread.sleep(2000);
		   WebElement multiSelect = driver.findElement(By.id("multiple_cars"));
		   Select sel = new Select(multiSelect);
//		   WebElement firstOption = driver.findElement(By.id("multiple_cars"));
//		   Select sel = new Select(firstOption);
		   
		   sel.selectByIndex(4);
		   sel.selectByIndex(1);  
		   sel.selectByIndex(2);  
		   sel.selectByIndex(3);
		   
		   WebElement multiSelect1 = sel.getFirstSelectedOption();
		    System.out.println("Selected Value: " + multiSelect1.getText());
		    					
		     
		   driver.close();
	   }

}