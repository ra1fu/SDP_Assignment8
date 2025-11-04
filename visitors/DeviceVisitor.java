package smarthome.visitors;

import smarthome.devices.*;

// Visitor interface: декларирует методы для посещения каждого типа устройства
// Ключевой элемент Visitor Pattern - по одному методу на каждый concrete element
public interface DeviceVisitor {

    // Visit метод для лампочки
    void visitLight(Light light);

    // Visit метод для термостата
    void visitThermostat(Thermostat thermostat);

    // Visit метод для камеры
    void visitCamera(Camera camera);

    // Visit метод для дома (composite element)
    void visitHome(Home home);
}