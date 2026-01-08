package core.device;

import core.platform.PlatformType;

import java.util.concurrent.BlockingQueue;
import java.util.concurrent.LinkedBlockingQueue;

public final class DevicePool {

    private static final BlockingQueue<DeviceConfig> DEVICES =
            new LinkedBlockingQueue<>();

    static {
        DEVICES.add(new DeviceConfig(
                PlatformType.IOS, "SIM-001", "iPhone 16 Pro Max",
                4723, 0, 8100
        ));
        DEVICES.add(new DeviceConfig(
                PlatformType.IOS, "SIM-002", "iPhone 16 Pro Max",
                4724, 0, 8101
        ));
//        DEVICES.add(new DeviceConfig(
//                PlatformType.ANDROID, "emulator-5554", "Pixel 7",
//                4727, 8200, 0
//        ));
    }

    public static DeviceConfig acquire() {
        try {
            return DEVICES.take();
        } catch (InterruptedException e) {
            throw new RuntimeException("Device acquisition interrupted", e);
        }
    }

    public static void release(DeviceConfig device) {
        DEVICES.offer(device);
    }
}
