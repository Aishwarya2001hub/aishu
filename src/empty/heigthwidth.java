package empty;

import org.openqa.selenium.Dimension;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class heigthwidth {
	public static void main(String[] args) throws InterruptedException {
		WebDriver  driver =new ChromeDriver();
		driver.get("https://www.flipkart.com/");
		Thread.sleep(2000);
		 
		Dimension d=new Dimension(800,700);
		driver.manage().window().setSize(d);
	}

}
