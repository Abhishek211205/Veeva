
package dropdowns;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class HiddenDropdown {

    public static void main(String[] args) {

        WebDriver driver = new ChromeDriver();

        // Explicit wait: wait up to 10 seconds for elements
        WebDriverWait wait = new WebDriverWait(
                driver, Duration.ofSeconds(10)
        );

        try {
            driver.manage().window().maximize();

            // Open OrangeHRM
            driver.get("https://opensource-demo.orangehrmlive.com/");

            // Login
            WebElement username = wait.until(
                    ExpectedConditions.visibilityOfElementLocated(
                            By.name("username")
                    )
            );
            username.sendKeys("Admin");

            driver.findElement(By.name("password"))
                    .sendKeys("admin123");

            driver.findElement(
                    By.cssSelector("button[type='submit']")
            ).click();

            // Wait until dashboard loads
            wait.until(
                    ExpectedConditions.visibilityOfElementLocated(
                            By.xpath("//span[normalize-space()='Admin']")
                    )
            );

            // Open Admin page
            driver.findElement(
                    By.xpath("//span[normalize-space()='Admin']")
            ).click();

            // Locate and click the dropdown
            By dropdown = By.xpath(
                    "(//div[contains(@class,'oxd-select-text')])[1]"
            );

            wait.until(
                    ExpectedConditions.elementToBeClickable(dropdown)
            ).click();

            // Wait for the hidden dropdown option to become visible
            By adminOption = By.xpath(
                    "//div[@role='option']//span[normalize-space()='Admin']"
            );

            wait.until(
                    ExpectedConditions.elementToBeClickable(adminOption)
            ).click();

            System.out.println("Admin option selected successfully!");

        } finally {
            // Close browser even if an error occurs
            driver.quit();
        }
    }
}
