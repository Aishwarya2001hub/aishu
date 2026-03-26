package empty;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class automationexersize {
	public static void main(String[] args) throws InterruptedException {
		WebDriver driver =new ChromeDriver();
		driver.get("https://automationexercise.com/");
		driver.findElement(By.xpath("//a[@href='/login']")).click();
		driver.findElement(By.name("name")).sendKeys("john");
        driver.findElement(By.xpath("(//input[@type='email'])[2]")).sendKeys("Aishu123@gmail.com");
        driver.findElement(By.xpath("(//button)[2]")).click();
        Thread.sleep(2000);
        driver.findElement(By.xpath("(//input[@type='radio'])[2]")).click();
        Thread.sleep(2000);
        driver.findElement(By.id("password")).sendKeys("Aishu@112");
        Thread.sleep(2000);
        WebElement dropdown=driver.findElement(By.id("days"));
        Select s=new Select(dropdown);
        s.selectByContainsVisibleText("5");
        Thread.sleep(2000);
        WebElement dropdown1=driver.findElement(By.id("months"));
        Select s1=new Select(dropdown1);
        s1.selectByContainsVisibleText("February");
        Thread.sleep(2000);
        WebElement dropdown2=driver.findElement(By.id("years"));
        Select s2=new Select(dropdown2);
        s2.selectByContainsVisibleText("2011");
        Thread.sleep(2000);
        driver.findElement(By.id("newsletter")).click();
        Thread.sleep(2000);
        driver.findElement(By.id("optin")).click();
        driver.findElement(By.id("first_name")).sendKeys("Aishwarya");
        driver.findElement(By.id("last_name")).sendKeys("Aishu");
        driver.findElement(By.id("company")).sendKeys("Wipro");
        driver.findElement(By.id("address1")).sendKeys("rajajinagar 12th cross bypass");
        driver.findElement(By.id("address2")).sendKeys("jayanagar 5th cross main road");
        WebElement dropdown4=driver.findElement(By.id("country"));
        Select s4=new Select(dropdown4);
        s4.selectByContainsVisibleText("Canada");
        driver.findElement(By.id("state")).sendKeys("Karnataka");
        driver.findElement(By.id("city")).sendKeys("Bengaluru");
        driver.findElement(By.id("zipcode")).sendKeys("560098");
        driver.findElement(By.id("mobile_number")).sendKeys("8976543422");
        driver.findElement(By.xpath("(//button[@type='submit'])[1]")).click();
        
        
        
        
        
        
        
        
        
        
        
        
	}

}