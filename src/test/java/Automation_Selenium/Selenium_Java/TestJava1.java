package Automation_Selenium.Selenium_Java;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class TestJava1 {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		
		
		

		System.setProperty("webdriver.chrome.driver", "C:/Program Files/chromedriver-win64/chromedriver.exe");
		WebDriver driver=new ChromeDriver();
		driver.get("https://rahulshettyacademy.com/locatorspractice");
		String title=driver.getTitle();
		System.out.println(title);
		
		driver.findElement(By.id("inputUsername")).sendKeys("kavyasomavarapu3@gmail.com");
		driver.findElement(By.name("inputPassword")).sendKeys("test");
		driver.findElement(By.className("signInBtn")).click();
		
		String err=driver.findElement(By.className("error")).getText();
		
		System.out.println(err);
		
		
		
		
		
		//System.setProperty("webdriver.chrome.driver", "C:\\path\\to\\your\\chromedriver.exe");
		//WebDriver driver = new ChromeDriver();

		
		Thread.sleep(5000);
		
		driver.quit();

	}

}
