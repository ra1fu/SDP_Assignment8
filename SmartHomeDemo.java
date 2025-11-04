package smarthome;

import smarthome.devices.*;
import smarthome.visitors.*;

// Client класс: демонстрирует Visitor Pattern
// Показывает, как добавлять новые операции без изменения классов устройств
public class SmartHomeDemo {

    public static void main(String[] args) {
        System.out.println("╔════════════════════════════════════════╗");
        System.out.println("║   Smart Home - Visitor Pattern Demo   ║");
        System.out.println("╚════════════════════════════════════════╝");

        // Шаг 1: Создаём умный дом с устройствами
        Home myHome = createHome();

        // Шаг 2: Применяем различные visitors (операции)
        // Ключевой момент: добавляем операции БЕЗ изменения классов устройств

        // Операция 1: Показать статус всех устройств
        showStatus(myHome);

        // Операция 2: Рассчитать энергопотребление
        calculateEnergy(myHome);

        // Операция 3: Выключить все устройства
        powerOffAll(myHome);

        // Операция 4: Проверить статус после выключения
        showStatus(myHome);
    }

    // Метод: создаёт дом с устройствами
    private static Home createHome() {
        Home home = new Home("My Smart Home");

        // Добавляем лампочки
        Light livingRoomLight = new Light("Living Room Light");
        livingRoomLight.turnOn();
        livingRoomLight.setBrightness(80);
        home.addDevice(livingRoomLight);

        Light bedroomLight = new Light("Bedroom Light");
        bedroomLight.turnOn();
        bedroomLight.setBrightness(50);
        home.addDevice(bedroomLight);

        // Добавляем термостат
        Thermostat thermostat = new Thermostat("Main Thermostat");
        thermostat.setTemperature(22);
        home.addDevice(thermostat);

        // Добавляем камеру
        Camera frontCamera = new Camera("Front Door Camera");
        home.addDevice(frontCamera);

        return home;
    }

    // Операция 1: Отчёт о статусе
    private static void showStatus(Home home) {
        StatusReportVisitor statusVisitor = new StatusReportVisitor();
        home.accept(statusVisitor);
        System.out.println(statusVisitor.getReport());
    }

    // Операция 2: Расчёт энергии
    private static void calculateEnergy(Home home) {
        EnergyCalculator energyCalc = new EnergyCalculator();
        home.accept(energyCalc);
        System.out.println(energyCalc.getReport());
    }

    // Операция 3: Выключение всех устройств
    private static void powerOffAll(Home home) {
        PowerOffVisitor powerOff = new PowerOffVisitor();
        home.accept(powerOff);
        System.out.println("\nTotal devices shutdown: " +
                powerOff.getDevicesShutdown() + "\n");
    }
}