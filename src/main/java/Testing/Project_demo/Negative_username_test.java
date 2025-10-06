package Testing.Project_demo;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.safari.SafariDriver;

public class Negative_username_test {

    public static void main(String[] args) {
        
        // Initialize SafariDriver (ensure 'Allow Remote Automation' enabled in Safari)
        WebDriver driver = new SafariDriver();

        try {
            // Optional: maximize window
            // driver.manage().window().maximize();

            // 1. Open the login page
            driver.get("https://practicetestautomation.com/practice-test-login/");

            // 2. Enter invalid username and valid password
            WebElement usernameField = driver.findElement(By.id("username"));
            WebElement passwordField = driver.findElement(By.id("password"));
            usernameField.sendKeys("incorrectUser");
            passwordField.sendKeys("Password123");

            // 3. Click Submit button
            WebElement submitButton = driver.findElement(By.id("submit"));
            submitButton.click();

            // 4. Verify error message presence and correct text
            WebElement errorMsg = driver.findElement(By.id("error"));
            if (errorMsg.isDisplayed() && errorMsg.getText().equals("Your username is invalid!")) {
                System.out.println("✅ Error message displayed and text is correct");
            } else {
                System.out.println("❌ Error message text mismatch or not visible");
            }

        } catch (Exception e) {
            System.out.println("❌ Test failed due to exception: " + e.getMessage());
            e.printStackTrace();
        } finally {
            // Close browser
            driver.quit();
        }
    }
}
