package webElement;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class UsingGetterMethod {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		try {
			WebDriver driver=new ChromeDriver();
			driver.manage().window().maximize();
			driver.get("https://blinkit.com/");
			Thread.sleep(2000);
			WebElement locationButton=driver.findElement(By.cssSelector("button.btn.location-box.mask-button"));locationButton.click();
			System.out.println("The Vsible Text----->"+locationButton.getText());
			System.out.println("The Background color----->"+ locationButton.getCssValue("background-color"));;
			System.out.println("The size is---->"+locationButton.getSize());
			System.out.println("The style is---->"+locationButton.getAttribute("style"));
			System.out.println("The location  is---->"+ locationButton.getLocation());

			
		}catch(Exception e) {
			e.printStackTrace();
		}

	}

}
