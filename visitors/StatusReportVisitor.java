package smarthome.visitors;

import smarthome.devices.*;

// Concrete Visitor: генерирует отчёт о состоянии всех устройств
// Демонстрирует, как Visitor собирает информацию из разных типов устройств
public class StatusReportVisitor implements DeviceVisitor {

    // Накопленные данные во время обхода
    private final StringBuilder report;
    private int totalDevices;
    private int activeDevices;

    // Конструктор: инициализирует visitor
    public StatusReportVisitor() {
        this.report = new StringBuilder();
        this.totalDevices = 0;
        this.activeDevices = 0;
    }

    // Visit Light: собираем информацию о лампочке
    @Override
    public void visitLight(Light light) {
        totalDevices++;

        report.append("  [LIGHT] ")
                .append(light.getName())
                .append(": ");

        if (light.isOn()) {
            activeDevices++;
            report.append("ON, brightness ")
                    .append(light.getBrightness())
                    .append("%");
        } else {
            report.append("OFF");
        }

        report.append("\n");
    }

    // Visit Thermostat: собираем информацию о термостате
    @Override
    public void visitThermostat(Thermostat thermostat) {
        totalDevices++;

        report.append("  [THERMOSTAT] ")
                .append(thermostat.getName())
                .append(": ");

        if (thermostat.isOn()) {
            activeDevices++;
            report.append("ON, target ")
                    .append(thermostat.getTemperature())
                    .append("°C");
        } else {
            report.append("OFF");
        }

        report.append("\n");
    }

    // Visit Camera: собираем информацию о камере
    @Override
    public void visitCamera(Camera camera) {
        totalDevices++;

        report.append("  [CAMERA] ")
                .append(camera.getName())
                .append(": ");

        if (camera.isOn()) {
            activeDevices++;
            report.append("ON");

            if (camera.isRecording()) {
                report.append(", RECORDING");
            } else {
                report.append(", not recording");
            }
        } else {
            report.append("OFF");
        }

        report.append("\n");
    }

    // Visit Home: начало отчёта
    @Override
    public void visitHome(Home home) {
        report.append("\n╔════════════════════════════════════════╗\n");
        report.append("║      Device Status Report              ║\n");
        report.append("╚════════════════════════════════════════╝\n");
        report.append("Home: ").append(home.getName()).append("\n\n");
    }

    // Метод: возвращает сгенерированный отчёт
    public String getReport() {
        report.append("\nSummary: ")
                .append(activeDevices)
                .append(" of ")
                .append(totalDevices)
                .append(" devices active\n");
        return report.toString();
    }
}