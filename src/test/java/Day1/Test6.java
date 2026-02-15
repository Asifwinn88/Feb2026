package Day1;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Test6 {
	public static void main(String[] args) {
		
		ChromeDriver driver = new ChromeDriver();
		driver.manage().window().maximize();

        driver.get("https://demo.nopcommerce.com/register?returnUrl=%2F");	
        driver.manage().window().maximize();
        
        /*  is Displayed
        Boolean logo = driver.findElement(By.xpath("//img[@alt='nopCommerce demo store']")).isDisplayed(); 
       System.out.println("Display " + logo);
       
         is Enabled
       Boolean Check =  driver.findElement(By.xpath("//input[@id='small-searchterms']")).isEnabled();
       System.out.println(Check);

          is Selected 
        Boolean check_m = driver.findElement(By.xpath("//input[@id='gender-male']")).isSelected();
        System.out.println(check_m);
     
       Before Selected 
       WebElement male_b = driver.findElement(By.xpath("//input[@id='gender-male']"));
       System.out.println(male_b.isSelected());
       
       After
       male_b.click();
       System.out.println(male_b.isSelected());
       
       driver.close();
         */
        
      WebElement find_p = driver.findElement(By.xpath("//input[@id='gender-male']"));
      find_p.click();
       System.out.println(find_p.isSelected());
        
	}

}
