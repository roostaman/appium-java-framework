package core.base;

import core.device.DeviceConfig;
import core.device.DevicePool;
import core.driver.DriverFactory;
import core.driver.DriverManager;
import io.appium.java_client.AppiumDriver;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.TestInstance;

@TestInstance(TestInstance.Lifecycle.PER_METHOD)
public abstract class BaseTest {

    private DeviceConfig device;

    @BeforeEach
    void setUp() throws Exception {
        device = DevicePool.acquire();
        AppiumDriver driver =
                DriverFactory.create(device);

        DriverManager.set(driver);
    }

    @AfterEach
    void tearDown() {
        DriverManager.quit();
        DevicePool.release(device);
    }
}
