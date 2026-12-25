package locators;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class UsingXpathBySingleAttribut1 {

	public static void main(String[] args) {
		try {
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		Thread.sleep(2000);
		driver.get("https://www.facebook.com/");
		Thread.sleep(2000);
		driver.findElement(By.xpath("//input[@name='email']")).sendKeys("apekshanatkar835@gmail.com");
		Thread.sleep(2000);
		driver.findElement(By.xpath("//input[@name='pass']")).sendKeys("Apeksha@123");
		Thread.sleep(2000);
		driver.findElement(By.xpath("//div[.='Log in']")).click();
	
	}catch(Exception e) {
		e.printStackTrace();
	}

}
}


