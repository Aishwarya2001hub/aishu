package empty;

import org.openqa.selenium.Dimension;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class script {
	public static void main(String[] args) {
		WebDriver driver =new ChromeDriver();
		Dimension size =driver.manage().window().getSize();
		System.out.println(size);
		int heigth=size.getHeight();
		int width=size.getWidth();
		System.out.println("this is height of the browser"+heigth);
		System.out.println("this is height of the browser"+width);
		
		
		
				
	}

}
