package empty;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class optionsofdropdown {
	public static void main(String[] args) {
		WebDriver driver =new ChromeDriver();
		driver.get("file:///C:/Users/APAC/OneDrive/Desktop/selenium/dropdown.html");
		WebElement dropdown =driver.findElement(By.id("menu"));
		Select s=new Select(dropdown);
		s.selectByIndex(2);
		s.selectByValue("f");
		WebElement option =s.getFirstSelectedOption(); 
		String text=option.getText();
		System.out.println(text);
		driver.quit();
		
		
		
		
		
		
		
	}

}
