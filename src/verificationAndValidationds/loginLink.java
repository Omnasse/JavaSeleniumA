package verificationAndValidationds;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class loginLink {
	public static void main(String[] args) throws Exception {
		String aa = "Demo Web Shop";
		ChromeDriver driver = new ChromeDriver();
		
		driver.manage().window().maximize();
		
		driver.navigate().to("https://demowebshop.tricentis.com/");
		
		 WebElement login = driver.findElement(By.className("ico-login"));
		 
		 if(login.isEnabled()) {
			 System.out.println("The login is enabled ");
		 }
		 else {
			 driver.close();
			 throw new Exception("the logi is not enabled");
		 }
		 Thread.sleep(2000);
		 driver.close();
		 
	}

}
