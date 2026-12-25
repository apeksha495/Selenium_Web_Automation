package Synchronization;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class ShopperStackLogIn {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
try {
	WebDriver driver=new ChromeDriver();
	driver.manage().window().maximize();
	driver.manage().timeouts().pageLoadTimeout(Duration.ofSeconds(10));
	driver.get("https://www.shoppersstack.com/");
	
	
	//ImplicitWait se work nahi karta 
	
	
//	driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
//	driver.findElement(By.xpath("//button[@id='loginBtn']")).click();
//	driver.findElement(By.xpath("//input[@id='Email']")).sendKeys("apekshanatkar835@gmail.com");
//	driver.findElement(By.xpath("//input[@id='Password']")).sendKeys("Apeksha@123");
//	driver.findElement(By.xpath("//button[@id='Login']")).click();
	
	//So we use ExplicitWait
	
	WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//button[@id='Login']"))).click();
    wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//input[@id='Email']"))).sendKeys("apekshanatkar835@gmail.com");
    wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//input[@id='Password']"))).sendKeys("Apeksha@123");
    wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//button[@id='Login'"))).click();
    
	
}catch(Exception e) {
	e.printStackTrace();
}
	}

}
