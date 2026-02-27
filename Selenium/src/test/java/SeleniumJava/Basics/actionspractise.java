package SeleniumJava.Basics;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class actionspractise {
    public static void main(String[] args) throws InterruptedException {
        WebDriver driver= new ChromeDriver();
        driver.get("https://selenium08.blogspot.com/2020/01/click-and-hold.html");
        driver.manage().window().maximize();
        JavascriptExecutor js = (JavascriptExecutor) driver;


        WebElement A= driver.findElement(By.name("A"));
        WebElement B= driver.findElement(By.name("B"));
        //By.xpath("//span[@class='RveJvd']")
        WebElement C= driver.findElement(By.xpath("//span[contains(text(),'Sign')]"));

        js.executeScript("arguments[0].scrollIntoView(true);", A);
        Thread.sleep(2000);
        Actions act = new Actions(driver);
        act.clickAndHold(A).release(A).build().perform();
        Thread.sleep(2000);
        act.dragAndDrop(A,B).perform();
        Thread.sleep(2000);
//        js.executeScript("arguments[0].scrollIntoView(true);", C);
        act.moveToElement(C);
        Thread.sleep(5000);
        driver.close();
    }
}
