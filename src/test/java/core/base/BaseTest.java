package core.base;

import core.device.DeviceConfig;
import core.device.DevicePool;
import core.driver.DriverFactory;
import core.driver.DriverManager;
import io.appium.java_client.AppiumDriver;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.TestInstance;

import java.net.MalformedURLException;

@TestInstance(TestInstance.Lifecycle.PER_METHOD)
public abstract class BaseTest {

    private DeviceConfig device;

    @BeforeEach
    void setUp() {
        try {
            device = DevicePool.acquire();
            AppiumDriver driver = DriverFactory.create(device);

            DriverManager.set(driver);
        }
        catch (MalformedURLException e) {
            throw new RuntimeException("Failed to create webdriver", e);
        }
    }

    @AfterEach
    void tearDown() {
        DriverManager.quit();
        DevicePool.release(device);
    }
}
