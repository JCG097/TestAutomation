import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import java.time.Duration;


public class Locators {
    public static void main(String[] args) throws InterruptedException {
        WebDriver driver = new ChromeDriver();
        driver.get("https://rahulshettyacademy.com/locatorspractice/");
        //espera implicita para cualquier elementro driver mejor manera para un test
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(2));
        //ingresar datos en name y password
        driver.findElement(By.id("inputUsername")).sendKeys("rahulsh");
        driver.findElement(By.name("inputPassword")).sendKeys("Test123");
        driver.findElement(By.className("signInBtn")).click();
        //Thread.sleep(1000);
        System.out.println(driver.findElement(By.cssSelector("p.error")).getText());

        //pausa para que cargue
        //Thread.sleep(1000);

        driver.quit();
    }

}
