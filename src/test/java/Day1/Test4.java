package Day1;

import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;

public class Test4 {
  public static void main(String[] args) throws InterruptedException {
	
	  ChromeDriver driver = new ChromeDriver();
	  driver.get("https://demo.opencart.com/");
	  driver.manage().window().maximize();
	  /*
	  Thread.sleep(4000);
	  driver.findElement(By.xpath("//input[@name='newsletter' and @type='text']")).sendKeys("ASIF");
	  driver.findElement(By.xpath("//button[@type='button' and @class='btn btn-primary subscribe']")).click();
	  */
	  
	  Boolean Textf = driver.findElement(By.xpath("//h3[text()='Featured']")).isDisplayed();
	  System.out.println(Textf);
	  
	  String Textw = driver.findElement(By.xpath("//h3[text()='Featured']")).getText();
	 System.out.println(Textw);
	  
	  Thread.sleep(4000);
	  driver.close();
}
}
