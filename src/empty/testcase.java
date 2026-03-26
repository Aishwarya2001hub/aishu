package empty;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class testcase {
	public static void main(String[] args) {
		WebDriver driver =new ChromeDriver();
		driver.get("file:///C:/Users/APAC/OneDrive/Desktop/multiple2.html");
		List<WebElement> elements= driver.findElements(By.xpath("//input"));
		int size=elements.size();
		System.out.println("the element in the callect:"+size);
		for(int i=0;i<size;i++)
		{
			WebElement element=elements.get(i);
			element.click();
		}
			
		
		
	}

}
