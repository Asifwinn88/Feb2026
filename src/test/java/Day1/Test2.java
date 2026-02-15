package Day1;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Test2 {
	
	public static void main(String[] args) throws InterruptedException {
		
		
		WebDriver driver = new ChromeDriver();
		driver.get("https://www.amazon.in/");
		driver.manage().window().maximize();
		
		
		driver.findElement(By.id("twotabsearchtextbox")).sendKeys("Asif");
		
		Thread.sleep(4000);
		
		// logo display
		boolean logostatus = driver.findElement(By.id("nav-logo-sprites")).isDisplayed();
		System.out.println(logostatus);
		
		
		// to find how many header links
		List<WebElement> headerlinks = driver.findElements(By.className("nav-li"));
		System.out.println("Total:"+ headerlinks.size());
		
		//to find total links in webpage
		List<WebElement> link = driver.findElements(By.tagName("a"));
		System.out.println("Total : "+link.size()); 
		
		//to find images
		List <WebElement> Image = driver.findElements(By.tagName("img"));
		System.out.println("Total : "+Image.size());
		
		driver.close();
		
		
		
		
		
		
		
		
		
		
	}

}
