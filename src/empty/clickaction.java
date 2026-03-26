package empty;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class clickaction {
	public static void main(String[] args) throws InterruptedException {
		WebDriver driver=new ChromeDriver();
		driver.get("file:///C:/Users/APAC/OneDrive/Desktop/netflix.html");
		Thread.sleep(2000);
		driver.findElement (By.id("link")).click();
		
		
	}

}
