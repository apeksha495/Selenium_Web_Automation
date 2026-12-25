package autoSugg;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.FluentWait;

public class HandlingFlipkard {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
try {
	WebDriver driver=new ChromeDriver();
	driver.manage().window().maximize();
	driver.manage().timeouts().pageLoadTimeout(Duration.ofSeconds(10));
	driver.get("https://www.flipkart.com/");
	 FluentWait<WebDriver>wait=new FluentWait<>(driver);
	 wait.pollingEvery(Duration.ofSeconds(2));
	 wait.withTimeout(Duration.ofSeconds(20));
	 wait.ignoring(Exception.class);
	 wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//span[@role='button']"))).click();
	 wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//input[@type='text']"))).sendKeys("DSA");
	 List<WebElement>allSuggestion=wait.until(ExpectedConditions.visibilityOfAllElementsLocatedBy(By.xpath("//ul[contains(@class,'VCplLH lTpUwR bRjjIF')]/descendant::a/child::div[2]")));
		for(WebElement Suggestion:allSuggestion) {
			if(Suggestion.getText().contains("dsa with python")) {
				Suggestion.click();
				break;
			}
		}

	
}catch(Exception e)
{
e.printStackTrace();
}
	}

}
