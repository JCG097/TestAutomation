package DormsAutom;


import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import java.time.Duration;


public class DormsLogin {
    public static void main(String[] args) throws InterruptedException {
        WebDriver driver = new ChromeDriver();
        //time out implicitly set
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(3));
        //Dorms Login STG page
        driver.get("https://facebook.com/");




        WebElement emailinput = getElementBy(By.id("email"), driver);
        emailinput.sendKeys("mailfbt@maildrop.cc");
        //driver.findElement(By.className("inputtext _55r1 _6luy"));
        //Thread.sleep(1000);
        WebElement passinput = getElementBy(By.id("pass"), driver);
        passinput.sendKeys("test123");


        WebElement login = getElementBy(By.name("login"), driver);
        login.click();



        //driver.quit();
    }


    public static WebElement getElementBy(By by, WebDriver driver){
        return driver.findElement(by);


    }


}
