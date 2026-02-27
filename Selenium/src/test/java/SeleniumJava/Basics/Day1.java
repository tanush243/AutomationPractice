package SeleniumJava.Basics;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Day1 {
    public static void main(String[] args) throws InterruptedException {
        WebDriver driver = new ChromeDriver();
        driver.get("https://www.zscaler.com/");
        System.out.println("********************");
        System.out.println(driver.getCurrentUrl());
        System.out.println("********************");
        System.out.println(driver.getTitle());
        System.out.println("********************");
//        System.out.println(driver.getPageSource());
//        System.out.println("********************");
        driver.manage().window().maximize();
        Thread.sleep(3000);
       driver.close();
    }
}
