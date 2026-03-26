package empty;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class airtelrecharge {
	public static void main(String[] args) throws InterruptedException {
		WebDriver driver=new ChromeDriver();
		driver.get("https://www.airtel.in/");
		Thread.sleep(2000);
		driver.findElement(By.xpath("//label[.='Menu']")).click();
		Thread.sleep(2000);
		driver.findElement(By.xpath("//h3[.='Postpaid']")).click();
		Thread.sleep(2000);
		driver.findElement(By.xpath("(//label[.='Pay Bill'])[1]")).click();
		Thread.sleep(2000);
		driver.findElement(By.id("mobileNumber")).sendKeys("8861048873");
		Thread.sleep(2000);
		driver.findElement(By.id("amount")).sendKeys("50000");
		Thread.sleep(2000);
		driver.findElement(By.id("buttonComponent")).click();
		
		
		
		
		
		
		
	}

}
