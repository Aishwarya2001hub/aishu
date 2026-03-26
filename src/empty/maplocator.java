package empty;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class maplocator {
	public static void main(String[] args) throws InterruptedException {
		WebDriver driver =new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.facebook.com");
		Thread.sleep(2000);
		driver.findElement(By.id("email")).sendKeys("aish11@gmail.com");
		driver.findElement(By.id("pass")).sendKeys("Aisahu@111");
		//driver.findElement(By.name("login")).click();
		//driver.findElement(By.linkText("Forgotten password?")).click();
		Thread.sleep(2000);
		driver.findElement(By.partialLinkText("Forgotten")).click();
		
		
		
		
	}

}
