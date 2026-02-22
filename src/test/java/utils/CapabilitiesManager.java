package utils;

import io.appium.java_client.android.options.UiAutomator2Options;

public class CapabilitiesManager {

    public static UiAutomator2Options getOptions() {

        UiAutomator2Options options = new UiAutomator2Options();

        options.setPlatformName(ConfigReader.get("platformName"));
        options.setDeviceName(ConfigReader.get("deviceName"));
        options.setPlatformVersion(ConfigReader.get("platformVersion"));
        options.setAppPackage(ConfigReader.get("appPackage"));
        options.setAppActivity(ConfigReader.get("appActivity"));

        return options;
    }
}