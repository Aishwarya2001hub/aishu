package empty;

import java.io.File;
import java.io.IOException;
import java.time.Duration;


import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.io.FileHandler;

public class globaldemo {
	public static void main(String[] args) throws InterruptedException, IOException {
		WebDriver driver =new ChromeDriver();
		driver.get("https://www.globalsqa.com/demo-site/draganddrop/");
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		driver.switchTo().frame(driver.findElement(By.cssSelector(".demo-frame")));
		Actions act=new Actions(driver);
		WebElement src=driver.findElement(By.xpath(".//h5[.='HighTatras 4']"));
		Thread.sleep(2000);
		WebElement des=driver.findElement(By.id("trash"));
		act.dragAndDrop(src, des).perform();
		driver.switchTo().defaultContent();
		WebElement clk=driver.findElement(By.xpath(("//a[.='CheatSheets']")));
		clk.click();
		JavascriptExecutor js=(JavascriptExecutor)driver;
		js.executeScript("window.scrollTo(0.document.body.scrollHeight)");
		TakesScreenshot sc=(TakesScreenshot)driver;
		File temp=sc.getScreenshotAs(OutputType.FILE);
		File perm=new File("./Screenshot/global.png");
		FileHandler.copy(temp,perm);
		driver.quit();
		
		
	
		
	}

}
