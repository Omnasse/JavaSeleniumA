package DropDownMenu;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;


public class SelectException {
            
	    public static void main(String[] args) throws Exception {
	    	
	    	ChromeDriver driver = new ChromeDriver();
	    	driver.manage().window().maximize();
	    	Thread.sleep(2000);
	    	driver.get("https://demowebshop.tricentis.com");
	    	Thread.sleep(2000);
	    	driver.findElement(By.xpath("//a[contains(text(),'Digital downloads')]")).click();
	    	WebElement sort_by = driver.findElement(By.xpath("//select[@name='prodcts-orderby']"));
	        Select  sel = new Select(sort_by);
	        List<WebElement> options = sel.getOptions();
	        int i =0;
	        for(WebElement web: options) {
	        	sort_by = driver.findElement(By.xpath("//select[@name='prodcts-orderby']"));
	        	sel= new Select(sort_by);
	        	sel.selectByIndex(i++);
	        	Thread.sleep(1500);
	        	
	        }
	        		
	    }
}
