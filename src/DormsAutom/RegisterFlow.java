package DormsAutom;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import java.time.Duration;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.testng.Assert;


public class RegisterFlow {
    public static void main(String[] args) throws InterruptedException {
        WebDriver driver = new ChromeDriver();
        //time out implicitly set
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(3));

        driver.get("https://www.facebook.com/r.php?entry_point=login");


        WebElement Nombre = getElementBy(By.name("firstname"), driver);
        Nombre.sendKeys("Prueba");

        WebElement Apellido = getElementBy(By.name("lastname"), driver);
        Apellido.sendKeys("QAutom");


        WebElement Dia = getElementBy(By.name("birthday_day"), driver);
        Dia.click();
        WebElement Dia2 = getElementBy(By.xpath("//*[@id=\"day\"]/option[18]"), driver);
        Dia2.click();


        WebElement Mes = getElementBy(By.name("birthday_month"), driver);
        Mes.click();
        WebElement Mes2 = getElementBy(By.xpath("//*[@id=\"month\"]/option[10]"), driver);
        Mes2.click();


        WebElement Ano = getElementBy(By.name("birthday_year"), driver);
        Ano.click();
        WebElement Ano2 = getElementBy(By.xpath("//*[@id=\"year\"]/option[31]"), driver);
        Ano2.click();
                                                             ////*[@id="sex"]
        WebElement Gen = getElementBy(By.xpath("//input[@id='sex' and @value='2']"), driver);
        Gen.click();


        WebElement Mail = getElementBy(By.name("reg_email__"), driver);
        Mail.sendKeys("testfbqa1@yopmail.com");
        WebElement Pass = getElementBy(By.xpath("//*[@id=\"password_step_input\"]"), driver);
        Pass.sendKeys("QAutom123");

        WebElement Regis = getElementBy(By.name("websubmit"), driver);
        Regis.click();


        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        boolean cambioPantalla = false;

        try {
            wait.until(ExpectedConditions.or(
                    ExpectedConditions.urlContains("confirmemail")
            ));
            cambioPantalla = true;
        } catch (Exception e) {
            cambioPantalla = false;
        }

        try {
            if (cambioPantalla) {
                System.out.println("✅ Cambio de pantalla o mensaje OTP detectado correctamente.");
            } else {
                System.out.println("⚠️ No se detectó cambio de pantalla tras hacer clic en 'Registrarte'.");
                Assert.fail("❌ Error controlado: no se produjo el cambio de vista esperado tras el clic.");
            }
        } catch (Exception e) {
            System.out.println("⚠️ Excepción inesperada: " + e.getMessage());
        } finally {
            driver.quit(); // <-- Siempre se ejecuta, incluso si hay Assert.fail o error
        }
    }

    public static WebElement getElementBy(By by, WebDriver driver){
        return driver.findElement(by);
    }

}
