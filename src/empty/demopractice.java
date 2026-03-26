package empty;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class demopractice {
	public static void main(String[] args) throws InterruptedException {
		WebDriver driver=new ChromeDriver();
		driver.get("https://demoapps.qspiders.com/ui?scenario=1");
		Thread.sleep(2000);
		driver.findElement(By.xpath("//section[.='Button']")).click();
		Thread.sleep(2000);
		driver.findElement(By.id("btn")).click();
		Thread.sleep(2000);
		driver.findElement(By.xpath("//section[.='Check Box']")).click();
		Thread.sleep(2000);
		driver.findElement(By.id("domain_a")).click();
		Thread.sleep(2000);
		driver.findElement(By.id("domain_b")).click();
		Thread.sleep(2000);
		driver.findElement(By.id("domain_c")).click();
		Thread.sleep(2000);
		driver.findElement(By.id("domain_d")).click();
		Thread.sleep(2000);
		driver.findElement(By.id("mode_a")).click();
		Thread.sleep(2000);
		driver.findElement(By.id("mode_b")).click();
		Thread.sleep(2000);
		driver.findElement(By.id("mode_c")).click();
		Thread.sleep(2000);
		driver.findElement(By.id("mode_d")).click();
		Thread.sleep(2000);
		driver.findElement(By.id("mode_e")).click();
		Thread.sleep(2000);
		driver.findElement(By.id("mode_f")).click();
		Thread.sleep(2000);
		driver.findElement(By.id("mode_g")).click();
		Thread.sleep(2000);
		
		
		
	}

}
