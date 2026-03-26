package empty;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class scrolltoelement {
	public static void main(String[] args) throws InterruptedException {
		WebDriver driver=new ChromeDriver();
		driver.get("https://www.netflix.com/in/");
		Thread.sleep(2000);
		WebElement ele=driver.findElement(By.xpath("//h2[.='More reasons to join']"));
		JavascriptExecutor js=(JavascriptExecutor)driver;
		js.executeScript("arguements[0].scrollIntoView()",ele);
	
	}

}
