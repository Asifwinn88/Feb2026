package Day1;



import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class Test7 {
public static void main(String[] args) throws InterruptedException {
		
		ChromeDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
		
		WebDriverWait mywait = new WebDriverWait(driver, Duration.ofSeconds(8));
		
		driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");	
        
     
		
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));

        driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");	
        driver.manage().window().maximize();
        
        //Thread.sleep(8000);
        
       driver.findElement(By.name("username")).sendKeys("Admin");
       
       driver.findElement(By.name("password")).sendKeys("admin123");
       
       driver.findElement(By.xpath("//button[normalize-space()='Login']")).click();
       
       Thread.sleep(6000);
       
       driver.close();
       
}
}
