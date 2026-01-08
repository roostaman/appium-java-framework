package core.device;

import core.platform.PlatformType;

public class DeviceConfig {

    private final PlatformType platform;
    private final String udid;
    private final String deviceName;
    private final int appiumPort;
    private final int systemPort;     // Android
    private final int wdaLocalPort;   // iOS

    public DeviceConfig(
            PlatformType platform,
            String udid,
            String deviceName,
            int appiumPort,
            int systemPort,
            int wdaLocalPort
    ) {
        this.platform = platform;
        this.udid = udid;
        this.deviceName = deviceName;
        this.appiumPort = appiumPort;
        this.systemPort = systemPort;
        this.wdaLocalPort = wdaLocalPort;
    }

    public PlatformType getPlatform() { return platform; }
    public String getUdid() { return udid; }
    public String getDeviceName() { return deviceName; }
    public int getAppiumPort() { return appiumPort; }
    public int getSystemPort() { return systemPort; }
    public int getWdaLocalPort() { return wdaLocalPort; }

    public String getAppiumUrl() {
        return "http://127.0.0.1:" + appiumPort + "/wd/hub";
    }
}
