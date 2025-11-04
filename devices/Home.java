package smarthome.devices;

import smarthome.visitors.DeviceVisitor;
import java.util.ArrayList;
import java.util.List;

// Composite Element: дом, содержащий несколько устройств
// Реализует Composite Pattern вместе с Visitor Pattern
public class Home implements Device {

    // Список устройств в доме
    private final String name;
    private final List<Device> devices;

    // Конструктор: создаёт пустой дом
    public Home(String name) {
        this.name = name;
        this.devices = new ArrayList<>();
    }

    // Метод: добавляет устройство в дом
    public void addDevice(Device device) {
        devices.add(device);
    }

    // Геттеры
    @Override
    public String getName() {
        return name;
    }

    @Override
    public boolean isOn() {
        // Дом "включен", если хотя бы одно устройство включено
        for (Device device : devices) {
            if (device.isOn()) {
                return true;
            }
        }
        return false;
    }

    public List<Device> getDevices() {
        return devices;
    }

    // Accept method: применяет visitor ко всем устройствам
    // Ключевой момент для Composite + Visitor pattern
    @Override
    public void accept(DeviceVisitor visitor) {
        // Visitor посещает сам дом
        visitor.visitHome(this);

        // Затем рекурсивно обходит все устройства
        for (Device device : devices) {
            device.accept(visitor);
        }
    }
}