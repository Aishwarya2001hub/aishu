package empty;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class joinfacebook {
	public static void main(String[] args) throws InterruptedException {
		WebDriver driver =new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.facebook.com/reg/");
		WebElement dropdown =driver.findElement(By.id("day"));
		Thread.sleep(2000);
		
		Select s=new Select(dropdown);
		s.selectByContainsVisibleText("12");
		Thread.sleep(2000);
		WebElement dropdown1 =driver.findElement(By.id("month"));
		Select s2=new Select(dropdown1);
		s2.selectByContainsVisibleText("Jan");
		Thread.sleep(2000);
		WebElement dropdown2 =driver.findElement(By.id("year"));
		Thread.sleep(2000);
		Select s3=new Select(dropdown2);
		Thread.sleep(2000);
		s3.selectByContainsVisibleText("2012");
		
	}


}
