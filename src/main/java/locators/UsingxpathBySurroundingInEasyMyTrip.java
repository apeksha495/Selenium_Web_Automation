package locators;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class UsingxpathBySurroundingInEasyMyTrip {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
try {
	WebDriver driver=new ChromeDriver();
	driver.manage().window().maximize();
	Thread.sleep(2000);
	driver.get("https://www.easemytrip.com/");
	Thread.sleep(2000);
	driver.findElement(By.xpath("//div[@id='dvfarecal']")).click();
	Thread.sleep(2000);
	while(true) {
	String monthNameBox=driver.findElement(By.xpath("//div[@class='month2']")).getText();
	System.out.println(monthNameBox);
	if(monthNameBox.equalsIgnoreCase("Dec 2026")) {
		driver.findElement(By.xpath("//div[@class='month2']/../..//li[text()='22']")).click();
		break;
	}
	else {
		Thread.sleep(2000);
		driver.findElement(By.xpath("//img[@src='/img/nextarrow.png']")).click();
	}
		
	}
}catch(Exception e) {
	e.printStackTrace();
}
	}

}
