package verificationAndValidationds;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class TextFieldVerification {
	public static void main(String[] args) throws Exception {
		String  expected_data = "hoddy";
		
		ChromeDriver driver = new ChromeDriver();
		
		driver.manage().window().maximize();
		
		driver.navigate().to("https://demowebshop.tricentis.com/");
		
		Thread.sleep(2000);
		
		WebElement searchField = driver.findElement(By.xpath("//input[@name='q']"));
		
		searchField.sendKeys(expected_data);
		
		String actual_data = searchField.getAttribute("value");
		
		System.out.println("searchField data is "+actual_data);
		   
		if(expected_data.equals(actual_data)) {
			System.out.println("data is same and TestCase is pass");
		}
		else {
			driver.close();
			throw new Exception("data is not same And TestCase is fail");
		}
		Thread.sleep(2000);
         driver.close();
         
		
	}

}
