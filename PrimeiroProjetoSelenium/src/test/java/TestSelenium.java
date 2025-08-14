import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;


public class TestSelenium {
    public static void main(String[] args) {
    	
    	String chromeDriver = "drivers/chromedriver.exe";
        System.setProperty("webdriver.edge.driver", chromeDriver);
        
        ChromeDriver selenium = new ChromeDriver();
        selenium.get("https://br.linkedin.com/");
    }
}