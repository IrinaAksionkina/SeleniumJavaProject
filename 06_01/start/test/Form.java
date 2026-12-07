import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Form {
    public static void main(String[] args) {

        System.setProperty("webdriver.chrome.driver", "/Users/irina/.local/bin/chromedriver");

        WebDriver driver = new ChromeDriver();

        driver.get("https://formy-project.herokuapp.com/form");

        driver.findElement(By.id("first-name")).sendKeys("Irina");

        driver.findElement(By.id("last-name")).sendKeys("Sha");

        driver.findElement(By.id("job-title")).sendKeys("QA Engineer");

       driver.findElement(By.id("radio-button-2")).click();

        WebElement checkBox1 = driver.findElement(By.id("checkbox-1"));
        WebElement checkBox2 = driver.findElement(By.id("checkbox-2"));

        checkBox1.click();
        checkBox2.click();
        checkBox1.click();

        WebElement yearOfExperience = driver.findElement(By.id("select-menu"));
        yearOfExperience.click();
        driver.findElement(By.cssSelector("option[value='3']")).click();

        driver.findElement(By.id("datepicker")).sendKeys("12/04/2026");
        driver.findElement(By.id("datepicker")).sendKeys(Keys.RETURN);
        driver.findElement(By.cssSelector(".btn.btn-lg.btn-primary")).click();

        //driver.quit();
    }
}
