package empty;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class selectdeselect {
	public static void main(String[] args) throws InterruptedException {
		WebDriver driver =new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("file:///C:/Users/APAC/OneDrive/Desktop/selenium/dropdown.html");
		Thread.sleep(2000);
		WebElement dropdown=driver.findElement(By.id("menu"));
		Select s=new Select(dropdown);
		s.selectByIndex(1);
		Thread.sleep(2000);
		s.selectByValue("j");
		Thread.sleep(2000);
		s.selectByVisibleText("curdrice");
		Thread.sleep(2000);
		//s.deselectAl();
		s.deselectByIndex(1);
		Thread.sleep(2000);
		s.deselectByValue("j");
		Thread.sleep(2000);
		s.deselectByVisibleText("chikenbiryani");
		Thread.sleep(2000);
		s.deSelectByContainsVisibleText("curdrice");
	

		
		
		
		
		
	}

}
