package empty;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class scollaction {
	public static void main(String[] args) throws InterruptedException {
		WebDriver driver=new ChromeDriver();
		driver.get("https://www.netflix.com/in/");
		Actions act=new Actions(driver);
		act.scrollByAmount(0, 700).perform();
		Thread.sleep(4000);
		act.scrollByAmount(0, -700).perform();
	}

}
