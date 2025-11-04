package smarthome.visitors;

import smarthome.devices.*;

// Concrete Visitor: выключает все устройства
// Демонстрирует, как Visitor может изменять состояние устройств
public class PowerOffVisitor implements DeviceVisitor {

    // Счётчик выключенных устройств
    private int devicesShutdown;

    // Конструктор
    public PowerOffVisitor() {
        this.devicesShutdown = 0;
    }

    // Visit Light: выключаем лампочку
    @Override
    public void visitLight(Light light) {
        if (light.isOn()) {
            light.turnOff();
            devicesShutdown++;
            System.out.println("  Turned off: " + light.getName());
        }
    }

    // Visit Thermostat: выключаем термостат
    @Override
    public void visitThermostat(Thermostat thermostat) {
        if (thermostat.isOn()) {
            thermostat.turnOff();
            devicesShutdown++;
            System.out.println("  Turned off: " + thermostat.getName());
        }
    }

    // Visit Camera: выключаем камеру
    @Override
    public void visitCamera(Camera camera) {
        if (camera.isOn()) {
            camera.turnOff();
            devicesShutdown++;
            System.out.println("  Turned off: " + camera.getName());
        }
    }

    // Visit Home: начинаем процесс выключения
    @Override
    public void visitHome(Home home) {
        System.out.println("\n╔════════════════════════════════════════╗");
        System.out.println("║      Powering Off All Devices          ║");
        System.out.println("╚════════════════════════════════════════╝\n");
    }

    // Метод: возвращает количество выключенных устройств
    public int getDevicesShutdown() {
        return devicesShutdown;
    }
}