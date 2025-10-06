package Testing.Project_demo;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.safari.SafariDriver;

public class Positive_login_test {

    public static void main(String[] args) {

        // Initialize SafariDriver
        WebDriver driver = new SafariDriver();

        try {
            // 1. Open login page
            driver.get("https://practicetestautomation.com/practice-test-login/");
//            driver.manage().window().maximize();

            // 2. Enter username
            WebElement usernameField = driver.findElement(By.id("username"));
            usernameField.sendKeys("student");

            // 3. Enter password
            WebElement passwordField = driver.findElement(By.id("password"));
            passwordField.sendKeys("Password123");

            // 4. Click Submit
            WebElement submitButton = driver.findElement(By.id("submit"));
            submitButton.click();

            // Wait a moment for page to load (simple wait)
            Thread.sleep(2000);

            // 5. Verify URL contains "logged-in-successfully"
            String currentUrl = driver.getCurrentUrl();
            System.out.println("Current URL: " + currentUrl);

            if (currentUrl.contains("logged-in-successfully")) {
                System.out.println("✅ URL verification passed!");
            } else {
                System.out.println("❌ URL verification failed!");
            }

            // 6. Verify success text
            WebElement pageBody = driver.findElement(By.tagName("body"));
            String bodyText = pageBody.getText();

            if (bodyText.contains("Congratulations") || bodyText.contains("successfully logged in")) {
                System.out.println("✅ Text verification passed!");
            } else {
                System.out.println("❌ Text verification failed!");
            }

            // 7. Verify Log out button is displayed
            try {
                // Broader XPath for log out button
                WebElement logoutButton = driver.findElement(By.xpath("//a[contains(text(),'Log out')]"));
                if (logoutButton.isDisplayed()) {
                    System.out.println("✅ Log out button is displayed!");
                } else {
                    System.out.println("❌ Log out button is not displayed!");
                }
            } catch (Exception e) {
                System.out.println("❌ Log out button not found!");
            }

        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            // Close browser
            driver.quit();
        }
    }
}
