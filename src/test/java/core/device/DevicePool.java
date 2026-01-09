package core.device;

import core.platform.PlatformType;

import java.util.concurrent.BlockingQueue;
import java.util.concurrent.LinkedBlockingQueue;

public final class DevicePool {

    private static final BlockingQueue<DeviceConfig> DEVICES = new LinkedBlockingQueue<>();

    static {
        DEVICES.add(new DeviceConfig(
                PlatformType.IOS,
                "9D51E904-1E48-4759-96DA-DBC8051D47A2",
                "iPhone 17 Pro",
                4723,
                0,
                8100
        ));
        DEVICES.add(new DeviceConfig(
                PlatformType.IOS,
                "130312ED-7E3E-4394-B317-1D54AD15CC0D",
                "iPhone 17 Pro",
                4724,
                0,
                8101
        )); DEVICES.add(new DeviceConfig(
                PlatformType.IOS,
                "D93EE0F2-2FDB-4AD0-BCA4-A2FEC5BE5287",
                "iPhone 17 Pro",
                4725,
                0,
                8101
        )); DEVICES.add(new DeviceConfig(
                PlatformType.IOS,
                "673B23E4-614B-44B9-88C4-6CD3713E5B86",
                "iPhone 17 Pro",
                4726,
                0,
                8101
        )); DEVICES.add(new DeviceConfig(
                PlatformType.IOS,
                "003433E2-3F81-4AFB-9876-AFC942E3FBBE",
                "iPhone 17 Pro",
                4727,
                0,
                8101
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
