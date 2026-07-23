package Automation_Selenium.Selenium_Java;

import java.time.Duration;
import java.util.concurrent.TimeUnit;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.devtools.idealized.Javascript;

public class Test1 {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub


		System.setProperty("webdriver.chrome.driver", "C:/Program Files/chromedriver-win64/chromedriver.exe");
		WebDriver driver=new ChromeDriver();
		
		driver.get("https://www.citi.com/");
		
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(7));
		driver.findElement(By.linkText("Credit Cards")).click();
		Thread.sleep(4000);
		driver.findElement(By.xpath("//ul/li/a[@id='TntNewRewards']")).click();
		String url=driver.getCurrentUrl();
		System.out.println(url);
		
		Thread.sleep(3000);
		
		driver.quit();
		

				
		
	}

}
