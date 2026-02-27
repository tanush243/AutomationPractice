package SeleniumJava.Basics.Assignment;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;

public class Day1ass {
    public static void main(String[] args) throws InterruptedException {
        ChromeOptions options = new ChromeOptions();

        Map<String, Object> prefs = new HashMap<>();
        prefs.put("credentials_enable_service", false);
        prefs.put("profile.password_manager_enabled", false);

        options.setExperimentalOption("prefs", prefs);

        WebDriver driver = new ChromeDriver(options);



        driver.get("https://www.saucedemo.com/");
        driver.findElement(By.id("user-name")).sendKeys("standard_user");
        driver.findElement(By.id("password")).sendKeys("secret_sauce");
        driver.findElement(By.name("login-button")).click();
        Thread.sleep(4000);
        WebElement inventory_item = driver.findElement(By.className("inventory_item_name"));
        System.out.println(inventory_item.getText());
        List<WebElement> divs= driver.findElements(By.tagName("div"));
        System.out.println(divs.size());
        driver.findElement(By.linkText("Twitter")).click();
        Thread.sleep(4000);
        driver.findElement(By.partialLinkText("Face")).click();
        Thread.sleep(4000);
        driver.findElement(By.cssSelector("button.btn")).click();
        Thread.sleep(2000);
        driver.findElement(By.xpath("//a[@class='shopping_cart_link']")).click();
        System.out.println(driver.getCurrentUrl());
        Thread.sleep(2000);
//        driver.close();
    }
}
