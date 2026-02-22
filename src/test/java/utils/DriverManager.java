package utils;

import io.appium.java_client.android.AndroidDriver;
import java.net.URL;

public class DriverManager {

    private static AndroidDriver driver;

    public static AndroidDriver getDriver() {
        return driver;
    }

    public static void initDriver() {
        try {
            driver = new AndroidDriver(
                    new URL(ConfigReader.get("appiumURL")),
                    CapabilitiesManager.getOptions()
            );
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static void quitDriver() {
        if (driver != null) {
            driver.quit();
        }
    }
}