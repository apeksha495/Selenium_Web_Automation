package screenShort;

import java.io.File;
import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.io.FileHandler;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class CapturingElementScreenshort {

	public static void main(String[] args) {
		try {
			WebDriver driver=new ChromeDriver();
			driver.manage().window().maximize();
			driver.manage().timeouts().pageLoadTimeout(Duration.ofSeconds(10));
			driver.get("https://tgsrtc.telangana.gov.in/");
			driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(25));
			WebDriverWait wait=new WebDriverWait(driver,Duration.ofSeconds(20));
			File tempElementFile=wait.until(ExpectedConditions.elementToBeClickable(driver.findElement(By.xpath("//img[@src='tsrtc-logo-compressed-image@5x.webp']")))).getScreenshotAs(OutputType.FILE);
			File srcFile=new File("./ScreenShortFolder/secondss.png");
			FileHandler.copy(tempElementFile,srcFile);
		
		
		}catch(Exception e) {
			e.printStackTrace();
		}
	}

}
