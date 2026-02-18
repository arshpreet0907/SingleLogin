package org.example;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.TimeoutException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.io.File;
import java.time.Duration;

public class Main {
    static WebDriverWait wait;
    static WebDriver driver;
    static ChromeOptions options;
    static String infogram_url="https://performancemanager10.successfactors.com/sf/home?bplte_company=yashtechnoP&_s.crb=scKPun6PLztACpmP2UAlxW0SW8VX7KPFIhgBqLNUjXc%3d";
    static String vcentral_url="https://yashtech.outsystemsenterprise.com/Timesheet_New/Timesheet";
    public static void main(String[] args) {

         options = new ChromeOptions();
        String seleniumProfilePath = System.getProperty("user.home") + "\\SeleniumProfile";

        File profileDir = new File(seleniumProfilePath);
        if (!profileDir.exists()) {
            profileDir.mkdirs();
        }

        options.addArguments("user-data-dir=" + seleniumProfilePath);
        options.addArguments("--remote-allow-origins=*");

         driver = new ChromeDriver(options);

        try {
             wait = new WebDriverWait(driver, Duration.ofSeconds(30));
//            driver.get(infogram_url);
//            driver.get(vcentral_url);
            driver.manage().window().maximize();

            // Check if already logged in
            try {
//                githubLogin();
//                wait.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//input[@id='userNameInput']")));
//                System.out.println("Not logged in, performing login...");
//                driver.findElement(By.xpath("//input[@id='userNameInput']")).sendKeys(getEmail());
//                driver.findElement(By.xpath("//input[@id='passwordInput']")).sendKeys(getPass());
//                driver.findElement(By.xpath("//span[@id='submitButton']")).click();
//                driver.findElement(By.xpath("//div[@id='reactContainer']")).click();
//                driver.findElement(By.xpath("//div[@class=\"osui-btn-loading__spinner-animation\"]")).click();

                // Wait for login to complete and cookies to be saved
//                Thread.sleep(3000);
//                driver.get("https://www.google.com");
//                Thread.sleep(3000);
//                driver.get(infogram_url);
//                Actions action = new Actions(driver);
//                action.keyDown(Keys.CONTROL).sendKeys("t").keyUp(Keys.CONTROL).perform();
//                driver.get("chrome://history");
//                Thread.sleep(5000);

            } catch (TimeoutException e) {
                System.out.println("Already logged in!");
            }

            System.out.println(driver.getTitle());
            Thread.sleep(5000);

        } catch (Exception e) {
            System.out.println(e.getMessage());
        } finally {
            // ALWAYS call quit() in finally block to ensure cleanup
//            driver.quit();
        }
    }















    static String getEmail(){
//        return "arshpreet.singh@yash.com";
        return "arshpreet0907singh@gmail.com";
    }
    static String getPass(){
//        return "Hello;;2212.";
        return "#Yashkijay@123";
    }
}