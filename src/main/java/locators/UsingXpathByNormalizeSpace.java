package locators;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class UsingXpathByNormalizeSpace {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		try {
			WebDriver driver=new ChromeDriver();
			driver.manage().window().maximize();
			Thread.sleep(2000);
			driver.get("https://demowebshop.tricentis.com/books");
			Thread.sleep(2000);
			driver.findElement(By.xpath("//a[normalize-space()='Register']")).click();
			Thread.sleep(2000);
			driver.findElement(By.xpath("//label[text()='Female']")).click();
			Thread.sleep(2000);
			driver.findElement(By.xpath("//input[@name='FirstName']")).sendKeys("Apeksha");
			Thread.sleep(2000);
			driver.findElement(By.xpath("//input[@name='LastName']")).sendKeys("Natkar");
			Thread.sleep(2000);
			driver.findElement(By.xpath("//input[@name='Email']")).sendKeys("apekshanatkar835@gmail.com");
			Thread.sleep(2000);
			driver.findElement(By.xpath("//input[@name='Password']")).sendKeys("Apeksha");
			Thread.sleep(2000);
			driver.findElement(By.xpath("//input[@name='ConfirmPassword']")).sendKeys("Apeksha");
			Thread.sleep(2000);
			
			driver.findElement(By.xpath("//input[@name='register-button']")).click();
		
		}catch(Exception e) {
			e.printStackTrace();
		}

	}

}
