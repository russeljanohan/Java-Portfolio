class Device {
    private boolean isOn;

    public Device() {
        this.isOn = false;
    }

    public void turnOn() {
        isOn = true;
        checkStatus();
    }

    public void turnOff() {
        isOn = false;
        checkStatus();
    }

    public boolean isOn() {
        return isOn;
    }

    public void checkStatus() {
        System.out.println("[Device] | Power: " + (isOn ? "ON" : "OFF"));
    }

    public static void powerAll(Device[] devices, String status) {
        for (int i = 0; i < devices.length; i++) {
            if (status.equals("on")) devices[i].turnOn();
            else if(status.equals("off")) devices[i].turnOff();
            else System.out.println("Wrong status");
        }
    }

    public static int countPoweredOn(Device[] devices) {
        int count = 0;
        for (int i = 0; i < devices.length; i++) {
            if (devices[i].isOn()) count++;
        }
        return count;
    }
}

class AirConditioner extends Device {
    private int fanSpeed;
    private int temperature;

    public AirConditioner() {
        this.fanSpeed = 3;
        this.temperature = 24;
    }

    public void setFanSpeed(int fanSpeed) {
        this.fanSpeed = fanSpeed;
        checkStatus();
    }

    public void setTemperature(int temperature) {
        this.temperature = temperature;
        checkStatus();
    }

    @Override
    public void checkStatus() {
        System.out.println("[AirConditioner] | Power: " + (isOn() ? "ON" : "OFF") +
                " | Fan Speed: " + fanSpeed + " | Temperature: " + temperature + "°C");
    }
}

class LampShade extends Device {
    private int brightness;
    private String color;

    public LampShade() {
        this.brightness = 0;
        this.color = "White";
    }

    public LampShade(int brightness, String color) {
        this.brightness = brightness;
        this.color = color;
    }

    public LampShade(LampShade other) {
        this.brightness = other.brightness;
        this.color = other.color;
    }

    public void setBrightness(int brightness) {
        this.brightness = brightness;
        checkStatus();
    }

    public void setColor(String color) {
        this.color = color;
        checkStatus();
    }

    @Override
    public void checkStatus() {
        System.out.println("[LampShade] | Power: " + (isOn() ? "ON" : "OFF") +
                " | Brightness: " + brightness + "% | Color: " + color);
    }
}

class Television extends Device {
    private int channel;
    private int volume;

    public Television(int channel, int volume) {
        this.channel = channel;
        this.volume = volume;
    }

    public void setChannel(int channel) {
        this.channel = channel;
        checkStatus();
    }

    public void setVolume(int volume) {
        this.volume = volume;
        checkStatus();
    }

    @Override
    public void checkStatus() {
        System.out.println("[Television] | Power: " + (isOn() ? "ON" : "OFF") +
                " | Channel: " + channel + " | Volume: " + volume + "%");
    }
}

class Microwave extends Device {
    private int timer;
    private int temperature;

    public Microwave() {
        this.timer = 0;
        this.temperature = 0;
    }

    public void setTimer(int timer) {
        this.timer = timer;
        checkStatus();
    }

    public void setTemperature(int temperature) {
        this.temperature = temperature;
        checkStatus();
    }

    @Override
    public void checkStatus() {
        System.out.println("[Microwave] | Power: " + (isOn() ? "ON" : "OFF") +
                " | Timer: " + timer + " min | Temperature: " + temperature + "°C");
    }
}


public class SmartHomeControl {
    public static void main(String[] args) {
        System.out.println("=== Smart Home Control System ===");
        AirConditioner ac = new AirConditioner();
        LampShade lamp1 = new LampShade(100, "Yellow");
        LampShade lamp2 = new LampShade(lamp1);
        Television tv = new Television(1, 10);
        Microwave microwave = new Microwave();

        Device[] devices = {ac, lamp1, lamp2, tv, microwave};

        System.out.println("=== Devices are all turned ON ===");
        Device.powerAll(devices, "on");
        System.out.println("Number of devices ON: " + Device.countPoweredOn(devices));

        System.out.println("\n=== Devices are all turned OFF ===");
        Device.powerAll(devices, "off");
        System.out.println("Number of devices ON: " + Device.countPoweredOn(devices));
    }
}
