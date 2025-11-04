package smarthome.visitors;

import smarthome.devices.*;

// Concrete Visitor: рассчитывает потребление энергии
// Демонстрирует, как Visitor выполняет расчёты на основе разных типов устройств
public class EnergyCalculator implements DeviceVisitor {

    // Константы потребления (Ватты)
    private static final int LIGHT_POWER = 10;      // 10W per light
    private static final int THERMOSTAT_POWER = 50; // 50W per thermostat
    private static final int CAMERA_POWER = 5;      // 5W per camera

    // Накопленное потребление
    private int totalPowerWatts;

    // Конструктор
    public EnergyCalculator() {
        this.totalPowerWatts = 0;
    }

    // Visit Light: считаем потребление лампочки
    @Override
    public void visitLight(Light light) {
        if (light.isOn()) {
            // Потребление зависит от яркости
            int power = (LIGHT_POWER * light.getBrightness()) / 100;
            totalPowerWatts += power;
        }
    }

    // Visit Thermostat: считаем потребление термостата
    @Override
    public void visitThermostat(Thermostat thermostat) {
        if (thermostat.isOn()) {
            totalPowerWatts += THERMOSTAT_POWER;
        }
    }

    // Visit Camera: считаем потребление камеры
    @Override
    public void visitCamera(Camera camera) {
        if (camera.isOn()) {
            totalPowerWatts += CAMERA_POWER;
        }
    }

    // Visit Home: не добавляем потребление (контейнер)
    @Override
    public void visitHome(Home home) {
        // Дом сам не потребляет энергию
    }

    // Метод: возвращает общее потребление в ваттах
    public int getTotalPowerWatts() {
        return totalPowerWatts;
    }

    // Метод: генерирует отчёт об энергопотреблении
    public String getReport() {
        StringBuilder report = new StringBuilder();
        report.append("\n╔════════════════════════════════════════╗\n");
        report.append("║      Energy Consumption Report         ║\n");
        report.append("╚════════════════════════════════════════╝\n");
        report.append("Total Power Consumption: ")
                .append(totalPowerWatts)
                .append(" W\n");
        report.append("Estimated Daily Cost: $")
                .append(String.format("%.2f", (totalPowerWatts * 24 * 0.12) / 1000))
                .append(" (at $0.12/kWh)\n");
        return report.toString();
    }
}