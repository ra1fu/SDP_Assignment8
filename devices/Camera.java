package smarthome.devices;

import smarthome.visitors.DeviceVisitor;

// Concrete Element: камера видеонаблюдения
public class Camera implements Device {

    // Атрибуты камеры
    private final String name;
    private boolean isOn;
    private boolean isRecording;

    // Конструктор: создаёт камеру с именем
    public Camera(String name) {
        this.name = name;
        this.isOn = true;
        this.isRecording = true;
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

    public boolean isRecording() {
        return isRecording;
    }

    // Методы управления
    public void turnOn() {
        this.isOn = true;
    }

    public void turnOff() {
        this.isOn = false;
        this.isRecording = false;
    }

    public void startRecording() {
        if (isOn) {
            this.isRecording = true;
        }
    }

    public void stopRecording() {
        this.isRecording = false;
    }

    // Accept method: реализует double dispatch
    // Вызывает конкретный метод visitCamera у visitor
    @Override
    public void accept(DeviceVisitor visitor) {
        visitor.visitCamera(this);
    }
}