package introduction;

import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

public class SelIntroduction {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		//Invoking Browser
		//Chrome - ChromeDriver -->Methods close get
		//FirefoxDriver  -->Methods close get
		//Safari SafariDriver --> Methods close get
		//ChromeDriver driver = new ChromeDriver();

        //Chromedriver.exe -> Chrome Browser Selenium Managaer
        // step to invoke chrome driver//
        //System.setProperty("webdriver.chrome.driver","C:/Users/Pc/Documents/chrome-win64/chrome-win64/chrome.exe");
        //System.setProperty("webdriver.chrome.driver","C:/Users/Pc/Downloads/geckodriver-v0.36.0-win64");

		WebDriver driver = new ChromeDriver();
        WebDriver driver1 = new FirefoxDriver();
        WebDriver driver2 = new EdgeDriver();

        driver.get("https://rahulshettyacademy.com");
        System.out.println("test1 "+driver.getTitle());
        System.out.println(driver.getCurrentUrl());
	    driver.quit();

        driver1.get("https://rahulshettyacademy.com");
        System.out.println("test2 "+driver1.getTitle());
        System.out.println(driver1.getCurrentUrl());
        driver1.quit();

        driver2.get("https://rahulshettyacademy.com");
        System.out.println("test3 "+driver2.getTitle());
        System.out.println(driver2.getCurrentUrl());
        driver2.quit();

	}
}
