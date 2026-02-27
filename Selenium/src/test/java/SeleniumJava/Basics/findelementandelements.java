package SeleniumJava.Basics;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import java.util.List;

public class findelementandelements {
    public static void main(String[] args) {
        WebDriver driver = new ChromeDriver();
        driver.get("https://mail.rediff.com/cgi-bin/login.cgi");
        WebElement username= driver.findElement(By.id("login1"));
        System.out.println(username);
        username.sendKeys("tanush243");
        WebElement password= driver.findElement(By.className("form-control"));
        password.sendKeys("Sukush24@");
        List<WebElement> tagelements= driver.findElements(By.tagName("h2"));
        System.out.println(tagelements.size());
        System.out.println(tagelements.get(0));
        for(WebElement el: tagelements){
            System.out.println(el.getText());
        }
        System.out.println("####################");
        WebElement Single= driver.findElement(By.tagName("h2"));
        System.out.println(Single.getText());

        WebElement el= driver.findElement(By.cssSelector("input[class='email-input']"));
        el.sendKeys("Yess");
    }
}
