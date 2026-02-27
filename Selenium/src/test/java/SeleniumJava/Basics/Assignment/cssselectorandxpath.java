package SeleniumJava.Basics.Assignment;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class cssselectorandxpath {
    public static void main(String[] args) throws InterruptedException {
        WebDriver driver = new ChromeDriver();
        driver.get("https://mail.rediff.com/cgi-bin/login.cgi");

//        WebElement el = driver.findElement(By.cssSelector("input[class='email-input']"));
//        el.sendKeys("Abcde");
        WebElement el = driver.findElement(By.xpath("//button[@class='signin-btn']"));
        el.click();


        Thread.sleep(2000);
        driver.close();
    }
}