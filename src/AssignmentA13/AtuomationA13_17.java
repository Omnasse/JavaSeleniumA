package AssignmentA13;  
import java.util.List;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
public class AtuomationA13_17 {
public static void main(String[] args) throws InterruptedException {
		ChromeDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://demowebshop.tricentis.com/");	
		driver.findElement(By.xpath("/html/body/div/div/div/ul/li[5]/a")).click();		
		 List<WebElement> ele=driver.findElements(By.xpath("//input[@value='Add to cart']"));
		 
		 for (WebElement web : ele) {			 
			 web.click();
			 Thread.sleep(1000);	  		
		}
		 driver.findElement(By.xpath("//span[@class='cart-label']")).click();		 
		   List<WebElement> price=driver.findElements(By.xpath("//span[@class='product-unit-price']"));
		   double rate2=0.0;
		   for (WebElement text : price) {
			   String rate=text.getText();			  
			   double rate1=Double.parseDouble(rate);			   
			   if(rate1>rate2)
			   {
				   rate2=rate1;
			   }   			
			  System.out.println(rate2);
		}
		   int index=1;
		   for (WebElement text1 : price) {
			   String rupee=text1.getText();
			   double rate3=Double.parseDouble(rupee);
			   if(rate2==rate3)
			   {
				   System.out.println(rate3);
				   driver.findElement(By.xpath("(//span[contains(@class,'product-unit-price')]/../../td/input[@type='checkbox'])["+index+"]")).click();
				   Thread.sleep(2000);
				   driver.findElement(By.xpath("//input[@value='Update shopping cart']")).click();
				   Thread.sleep(2000);
				   break;

			   }
			   index++;
		}
			Thread.sleep(2000);
			driver.close();
}

}
