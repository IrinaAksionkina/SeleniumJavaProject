import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class SwitchToActiveWindow {
    public static void main(String[] args) {

        System.setProperty("webdriver.chrome.driver", "/Users/irina/.local/bin/chromedriver");

        WebDriver driver = new ChromeDriver();

        driver.get("https://formy-project.herokuapp.com/switch-window");

        WebElement newTabButton = driver.findElement(By.id("new-tab-button"));
        newTabButton.click();

        String originalHandle = driver.getWindowHandle();
        for (String handle1 : driver.getWindowHandles()){
            driver.switchTo().window(handle1);

        }

        System.out.println(driver.getTitle());     // now this reads the NEW tab's page
        driver.close();                            // closes only the current tab
        driver.switchTo().window(originalHandle);

        //driver.quit();
    }
}
