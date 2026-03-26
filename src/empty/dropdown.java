package empty;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class dropdown {
	public static void main(String[] args) throws InterruptedException {
		WebDriver driver =new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("file:///C:/Users/APAC/OneDrive/Desktop/selenium/dropdown.html");
		Thread.sleep(2000);
		WebElement dropdown =driver.findElement(By.id("menu"));
		Select s=new Select(dropdown);
		if(s.isMultiple())
		{
			System.out.println("it is a multiple dropdown");
		}
		else
		{
			System.out.println("it is a single dropdown");
		}
		driver.quit();
		
		
		
		
		
		
		
	}

}
