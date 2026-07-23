package Automation_Selenium.Selenium_Java;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class TestLogging {
    
    private static final Logger log = LogManager.getLogger(TestLogging.class);

    public static void main(String[] args) {
        System.setProperty("webdriver.chrome.driver", "C:\\Program Files\\chromedriver-win64\\chromedriver.exe");
        
        WebDriver driver = new ChromeDriver();
        driver.get("https://www.google.com");
        
        log.debug("Success");
        
        driver.quit();
    }
}