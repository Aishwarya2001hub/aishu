package empty;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class disabledwithoutid {
	public static void main(String[] args) throws InterruptedException {
		WebDriver driver=new ChromeDriver();
		driver.get("file:///C:/Users/APAC/OneDrive/Desktop/selenium/textfield.html");
		Thread.sleep(2000);
		WebElement txt=driver.findElement(By.xpath("(//input[@type='text'])[1]"));
		JavascriptExecutor js=(JavascriptExecutor) driver;
		js.executeScript("arguements[0].value='admin'",txt);
		
	}

}
