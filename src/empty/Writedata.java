package empty;

import java.io.FileOutputStream;
import java.io.IOException;
import java.util.List;

import org.apache.poi.xssf.usermodel.XSSFCell;
import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Writedata {
public static void main(String[] args) throws InterruptedException, IOException {
	WebDriver driver=new ChromeDriver();
	driver.get("https://www.facebook.com/");
	Thread.sleep(2000);
	List<WebElement>links = driver.findElements(By.xpath("//a"));
	XSSFWorkbook book=new XSSFWorkbook();
	XSSFSheet sheet=book.createSheet("links");
	int row_index=0;
	for(WebElement link:links)
	{
		String url=link.getAttribute("href");
		XSSFRow row=sheet.createRow(row_index);
		XSSFCell cell=row.createCell(0);
		cell.setCellValue(url);
		row_index++;
	}
	FileOutputStream Fis = new FileOutputStream("./Exel/flikart.xlsx");
	book.write(Fis);
	book.close();
	Fis.close();
	driver.quit();
	System.out.println("data is writen");
}	
}
	
		
		
		
	
	
	
	
	
	 
	 
	


