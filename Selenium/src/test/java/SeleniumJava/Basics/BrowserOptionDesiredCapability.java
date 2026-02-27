package SeleniumJava.Basics;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

public class BrowserOptionDesiredCapability {
    public static void main(String[] args) {
        ChromeOptions cp= new ChromeOptions();
//        cp.addArguments("--headless");
        cp.setAcceptInsecureCerts(true);
        WebDriver driver = new ChromeDriver(cp);
        driver.get("https://www.zscaler.com/");
        driver.get("https://self-signed.badssl.com/");
        driver.get("https://mail.rediff.com/cgi-bin/login.cgi");
        WebElement username= driver.findElement(By.id("login1"));
        username.sendKeys("Tanush243");
        driver.findElement(By.id("login1")).sendKeys("Sukriti");
    }
}
