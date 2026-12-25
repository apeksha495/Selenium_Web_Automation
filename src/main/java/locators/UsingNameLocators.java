package locators;

//import java.sql.Driver;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class UsingNameLocators {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		try {
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		Thread.sleep(2000);
		driver.get("https://www.youtube.com/");
		Thread.sleep(2000);
		driver.findElement(By.name("search_query")).sendKeys("tark matka oolta chasma");
		Thread.sleep(2000);
		driver.findElement(By.className("ytSearchboxComponentSearchButton"));
		}
		catch(Exception e) {
			e.printStackTrace();
			
		}
		
		
	

	}

}
