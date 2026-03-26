package empty;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class demoapp {
	public static void main(String[] args) throws InterruptedException {
		WebDriver driver =new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.facebook.com/login/");
		Thread.sleep(2000);
		driver.findElement(By.id("email")).sendKeys("aishu123@gmail.com");
		Thread.sleep(2000);
		driver.findElement(By.id("pass")).sendKeys("Aishu@112");
		Thread.sleep(2000);
		driver.findElement(By.cssSelector("button[value='1']")).click();
		Thread.sleep(2000);
		driver.quit();
		
		
	}

}
