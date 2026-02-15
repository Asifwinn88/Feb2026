package Day1;

import org.openqa.selenium.chrome.ChromeDriver;
public class Test1 {
	public static void main(String[] args) throws InterruptedException {
		
		ChromeDriver driver = new ChromeDriver();
		
		
		
		driver.get("https://www.amazon.in/");
		driver.manage().window().maximize();
		
	
		String act_title = driver.getTitle();
				if (act_title.equals("Amazon.in"))
				{
					System.out.println("Pass");
				}
				else
				{
					System.out.println("Fail");
				}
				Thread.sleep(4000);
				
				driver.close();
	}
	
}


