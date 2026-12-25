package autoSugg;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.FluentWait;
import org.openqa.selenium.support.ui.WebDriverWait;

public class HandlingebayAutoSugg {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
try {
	WebDriver driver=new ChromeDriver();
	driver.manage().window().maximize();
	driver.manage().timeouts().pageLoadTimeout(Duration.ofSeconds(10));
	driver.get("https://www.ebay.com/");
	FluentWait<WebDriver>wait=new FluentWait<>(driver);
	 wait.pollingEvery(Duration.ofSeconds(2));
	 wait.withTimeout(Duration.ofSeconds(20));
	 wait.ignoring(Exception.class);
	wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//input[@placeholder='Search for anything']"))).sendKeys("bag");
	 List<WebElement> allSuggestion = wait.until(ExpectedConditions.visibilityOfAllElements(driver.findElements(By.xpath("//ul[@role='listbox']/child::li[@id='ebay-ac-suggestion-2']/span"))));
		for(WebElement Suggestion:allSuggestion) {
			if(Suggestion.getText().contains("bags woman")) {
				Suggestion.click();
				break;
			}
		}
	
}catch(Exception e) {
	e.printStackTrace();
}
	}

}
