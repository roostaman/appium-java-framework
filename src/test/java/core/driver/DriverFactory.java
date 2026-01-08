package core.driver;

import core.device.DeviceConfig;
import core.platform.PlatformType;
import io.appium.java_client.AppiumDriver;
import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.android.options.UiAutomator2Options;
import io.appium.java_client.ios.IOSDriver;
import io.appium.java_client.ios.options.XCUITestOptions;

import java.net.MalformedURLException;
import java.net.URL;
import java.time.Duration;

public final class DriverFactory {

    public static AppiumDriver create(DeviceConfig device)
            throws MalformedURLException {

        if (device.getPlatform() == PlatformType.IOS) {

            XCUITestOptions options = new XCUITestOptions()
                    .setDeviceName(device.getDeviceName())
                    .setUdid(device.getUdid())
                    .setAutomationName("XCUITest")
                    .setWdaLocalPort(device.getWdaLocalPort())
                    .setNewCommandTimeout(Duration.ofSeconds(300));

            return new IOSDriver(
                    new URL(device.getAppiumUrl()),
                    options
            );
        }

        UiAutomator2Options options = new UiAutomator2Options()
                .setUdid(device.getUdid())
                .setAutomationName("UiAutomator2")
                .setSystemPort(device.getSystemPort())
                .setNewCommandTimeout(Duration.ofSeconds(300));

        return new AndroidDriver(
                new URL(device.getAppiumUrl()),
                options
        );
    }
}

