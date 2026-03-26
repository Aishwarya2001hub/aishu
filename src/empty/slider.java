package empty;

import java.awt.Desktop.Action;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class slider {
	public static void main(String[] args) throws InterruptedException {
	WebDriver driver=new ChromeDriver();
	driver.get("https://globalsqa.com/demoSite/practice/slider/range.html");
	Thread.sleep(2000);
	WebElement node_1=driver.findElement(By.xpath("//div[@id='slider-range']/span[1]"));
	Actions act=new Actions(driver);
	act.clickAndHold(node_1).moveByOffset(60, 0).release().perform();
	
	
	}

}
