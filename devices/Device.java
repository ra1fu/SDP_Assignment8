package smarthome.devices;

import smarthome.visitors.DeviceVisitor;

// Element interface: базовый интерфейс для всех устройств
// Декларирует метод accept для Visitor Pattern
public interface Device {

    // Accept method: реализует double dispatch
    // Visitor применяет правильную операцию к конкретному типу устройства
    void accept(DeviceVisitor visitor);

    // Общие методы для всех устройств
    String getName();
    boolean isOn();
}