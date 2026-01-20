package verificationAndValidationds;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class IsItSelected {
	public static void main(String[] args) throws InterruptedException {
		
		ChromeDriver driver = new ChromeDriver();
		
		driver.manage().window().maximize();
		driver.navigate().to("https://demowebshop.tricentis.com/");
		Thread.sleep(2000);
		WebElement  excellents =driver.findElement(By.id("pollanswers-1"));
	    excellents.click();
		if(excellents.isSelected()) {
			System.out.println("Excellents Element is Selected and TestCase pass");
		}
		else {
			driver.close();
			System.out.println("Excellents Element is not Selected and TestCase is fail");
			
		}
		driver.close();
		
		
	}

}
