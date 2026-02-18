package org.example;

import org.openqa.selenium.*;
import org.openqa.selenium.chrome.*;
import com.google.gson.*;
import java.io.*;
import java.util.*;

public class CookieLogin {

    static String COOKIE_FILE = "cookies.json";

    public static void saveCookies(WebDriver driver) throws IOException {
        Set<Cookie> cookies = driver.manage().getCookies();

        Gson gson = new GsonBuilder().setPrettyPrinting().create();
        String json = gson.toJson(cookies);

        FileWriter writer = new FileWriter(COOKIE_FILE);
        writer.write(json);
        writer.close();

        System.out.println("Cookies saved total: " + cookies.size());
    }

    public static void loadCookies(WebDriver driver) throws IOException {
        File file = new File(COOKIE_FILE);
        if (!file.exists()) {
            return;
        }

        // must navigate to the site first before adding cookies
        driver.get("https://github.com");

        BufferedReader reader = new BufferedReader(new FileReader(COOKIE_FILE));
        StringBuilder json = new StringBuilder();
        String line;
        while ((line = reader.readLine()) != null) {
            json.append(line);
        }
        reader.close();

        Gson gson = new Gson();
        JsonArray cookieArray = gson.fromJson(json.toString(), JsonArray.class);

        for (JsonElement element : cookieArray) {
            JsonObject cookieObj = element.getAsJsonObject();

            Cookie cookie = new Cookie(
                    cookieObj.get("name").getAsString(),
                    cookieObj.get("value").getAsString()
            );

            driver.manage().addCookie(cookie);
        }

        // refresh to apply cookies
        driver.navigate().refresh();
    }

    public static void main(String[] args) throws Exception {
        ChromeOptions options = new ChromeOptions();
        options.addArguments("--remote-allow-origins=*");
        options.addArguments("--start-maximized");

        WebDriver driver = new ChromeDriver(options);

        try {
            File cookieFile = new File(COOKIE_FILE);

            if (!cookieFile.exists()) {
                System.out.println("First run please login manually");
                driver.get("https://github.com/login");

                Thread.sleep(60000);

                saveCookies(driver);

            } else {
                System.out.println("Loading saved cookies");
                loadCookies(driver);

                driver.get("https://github.com");
                Thread.sleep(3000);

                System.out.println("Page Title: " + driver.getTitle());
                System.out.println("Current URL: " + driver.getCurrentUrl());
            }

            Thread.sleep(5000);

        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            driver.quit();
        }
    }
}