package core.driver;

import core.device.DeviceConfig;
import core.platform.PlatformType;
import io.appium.java_client.AppiumDriver;
import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.android.options.UiAutomator2Options;
import io.appium.java_client.ios.IOSDriver;
import io.appium.java_client.ios.options.XCUITestOptions;

import java.io.File;
import java.net.MalformedURLException;
import java.net.URL;
import java.time.Duration;

public final class DriverFactory {

    private static final String IOS_APP = "src/test/resources/Apps/ios.app";
    private static final String AOS_APP = "src/test/resources/Apps/aos.apk";

    private static final String IOS_APP_PATH = new File(IOS_APP).getAbsolutePath();
    private static final String AOS_APP_PATH = new File(AOS_APP).getAbsolutePath();

    private static final String IOS_PLATFORM_VERSION = "26.2";
    private static final String IOS_BUNDLE_ID = "";

    private static final String AOS_APP_ACTIVITY = "";
    private static final String AOS_APP_PACKAGE = "";

    public static AppiumDriver create(DeviceConfig device)
            throws MalformedURLException {

        if (device.getPlatform() == PlatformType.IOS) {

            XCUITestOptions options = new XCUITestOptions()
                    .setPlatformName("IOS")
                    .setDeviceName(device.getDeviceName())
                    .setUdid(device.getUdid())
                    .setAutomationName("XCUITest")
                    .setApp(IOS_APP_PATH)
                    .setPlatformVersion(IOS_PLATFORM_VERSION)
                    .setBundleId(IOS_BUNDLE_ID)
                    .setAutoAcceptAlerts(true)
                    .setWdaLocalPort(device.getWdaLocalPort())
                    .setNoReset(false)
                    .setFullReset(false)
                    .setLanguage("ru-RU")
                    .setConnectHardwareKeyboard(true)
                    .setNewCommandTimeout(Duration.ofSeconds(300))
                    .setWaitForIdleTimeout(Duration.ofSeconds(10))
                    .setIncludeSafariInWebviews(true)
                    .setWebkitResponseTimeout(Duration.ofSeconds(10));

            return new IOSDriver(
                    new URL(device.getAppiumUrl()),
                    options
            );
        }

        UiAutomator2Options options = new UiAutomator2Options()
                .setPlatformName("ANDROID")
                .setUdid(device.getUdid())
                .setAutomationName("UiAutomator2")
                .setApp(AOS_APP_PATH)
                .setAppActivity(AOS_APP_ACTIVITY)
                .setAppPackage(AOS_APP_PACKAGE)
                .setAutoGrantPermissions(true)
                .setSystemPort(device.getSystemPort())
                .setNoReset(false)
                .setFullReset(false)
                .setLanguage("ru-RU")
                .setNewCommandTimeout(Duration.ofSeconds(300))
                .setUiautomator2ServerInstallTimeout(Duration.ofSeconds(60))
                .setUiautomator2ServerLaunchTimeout(Duration.ofSeconds(60))
                .setAdbExecTimeout(Duration.ofSeconds(35));

        return new AndroidDriver(
                new URL(device.getAppiumUrl()),
                options
        );
    }
}

