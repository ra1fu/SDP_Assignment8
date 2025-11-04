package smarthome.devices;

import smarthome.visitors.DeviceVisitor;

// Concrete Element: лампочка
public class Light implements Device {

    // Атрибуты лампочки
    private final String name;
    private boolean isOn;
    private int brightness; // 0-100%

    // Конструктор: создаёт лампочку с именем
    public Light(String name) {
        this.name = name;
        this.isOn = false;
        this.brightness = 100;
    }

    // Геттеры
    @Override
    public String getName() {
        return name;
    }

    @Override
    public boolean isOn() {
        return isOn;
    }

    public int getBrightness() {
        return brightness;
    }

    // Методы управления
    public void turnOn() {
        this.isOn = true;
    }

    public void turnOff() {
        this.isOn = false;
    }

    public void setBrightness(int brightness) {
        if (brightness >= 0 && brightness <= 100) {
            this.brightness = brightness;
        }
    }

    // Accept method: реализует double dispatch
    // Вызывает конкретный метод visitLight у visitor
    @Override
    public void accept(DeviceVisitor visitor) {
        visitor.visitLight(this);
    }
}