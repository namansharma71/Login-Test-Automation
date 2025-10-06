package Testing.Project_demo;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.safari.SafariDriver;

public class Negative_password_test {

    public static void main(String[] args) {
        
        // Initialize SafariDriver (Ensure 'Allow Remote Automation' is enabled)
        WebDriver driver = new SafariDriver();

        try {
            // 1. Open the login page
            driver.get("https://practicetestautomation.com/practice-test-login/");

            // 2. Enter valid username and invalid password
            WebElement usernameField = driver.findElement(By.id("username"));
            WebElement passwordField = driver.findElement(By.id("password"));
            usernameField.sendKeys("student");
            passwordField.sendKeys("incorrectPassword");

            // 3. Click the Submit button
            WebElement submitButton = driver.findElement(By.id("submit"));
            submitButton.click();

            // 4. Wait for error message to appear (if needed)
            Thread.sleep(1000);  // Optional wait for stability

            // 5. Verify error message is displayed and text is correct
            WebElement errorMsg = driver.findElement(By.id("error"));
            if (errorMsg.isDisplayed()) {
                String msgText = errorMsg.getText();
                if (msgText.equals("Your password is invalid!")) {
                    System.out.println("✅ Error message displayed and text is correct");
                } else {
                    System.out.println("❌ Error message text mismatch: " + msgText);
                }
            } else {
                System.out.println("❌ Error message not displayed");
            }

        } catch (Exception e) {
            System.out.println("❌ Test failed due to exception: " + e.getMessage());
            e.printStackTrace();
        } finally {
            // Close the browser
            driver.quit();
        }
    }
}
