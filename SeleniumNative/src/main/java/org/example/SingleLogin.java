package org.example;

import org.openqa.selenium.By;
import org.openqa.selenium.TimeoutException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.io.File;
import java.time.Duration;

public class SingleLogin {
    static WebDriverWait wait;
    static WebDriver driver;
    static ChromeOptions options;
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
        wait = new WebDriverWait(driver, Duration.ofSeconds(30));

        githubLogin();

    }
    static void githubLogin(){
        if (!isLoggedIn()) {
            performLogin();
        } else {
            System.out.println("already logged in!");
        }

        verifyProfile();
    }

    static boolean isLoggedIn() {
        driver.get("https://github.com");

        try {
            WebDriverWait shortWait = new WebDriverWait(driver, Duration.ofSeconds(3));
            shortWait.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//a[contains(text(), 'Sign in')]")));
            return false;
        } catch (Exception e) {
            return true;
        }
    }

    static void performLogin() {
        driver.get("https://github.com/login");

        wait.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//input[@id='login_field']"))).sendKeys(getEmail());
        wait.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//input[@id='password']"))).sendKeys(getPass());
        wait.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//input[@value='Sign in']"))).click();

        wait.until(ExpectedConditions.not(
                ExpectedConditions.urlContains("login")
        ));

        System.out.println("Login successful!");
    }

    static void verifyProfile() {
        String profileUrl = "https://github.com/" + getGithubUsername();
        driver.get(profileUrl);
        try {
            wait.until(ExpectedConditions.urlToBe(profileUrl));
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
//        driver.get("chrome://history");
    }

    private static String getGithubUsername() {
        return "arshpreet0907";
    }


    static String getEmail(){
    return "arshpreet0907singh@gmail.com";
}
static String getPass(){
    return "#Yashkijay@123";
}}