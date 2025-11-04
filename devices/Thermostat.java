package smarthome.devices;

import smarthome.visitors.DeviceVisitor;

// Concrete Element: термостат
public class Thermostat implements Device {

    // Атрибуты термостата
    private final String name;
    private boolean isOn;
    private int temperature; // целевая температура (°C)

    // Конструктор: создаёт термостат с именем
    public Thermostat(String name) {
        this.name = name;
        this.isOn = true;
        this.temperature = 22;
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

    public int getTemperature() {
        return temperature;
    }

    // Методы управления
    public void turnOn() {
        this.isOn = true;
    }

    public void turnOff() {
        this.isOn = false;
    }

    public void setTemperature(int temperature) {
        this.temperature = temperature;
    }

    // Accept method: реализует double dispatch
    // Вызывает конкретный метод visitThermostat у visitor
    @Override
    public void accept(DeviceVisitor visitor) {
        visitor.visitThermostat(this);
    }
}