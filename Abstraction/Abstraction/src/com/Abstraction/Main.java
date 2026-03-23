package com.Abstraction;

    public class Main {
        public static void main(String[] args) {
            TemperatureAlert alertSystem = new TemperatureAlert(40.0);
            TemperatureSensor sensor = new TemperatureSensor(35.0);

            double[] readings = {36.5, 39.9, 40.1, 42.0, 38.0};

            for (double reading : readings) {
                sensor.setTemperature(reading);
                System.out.println("Current Temperature: " + sensor.readTemperature());

                if (alertSystem.checkTemperature(sensor.readTemperature())) {
                    System.out.println("⚠ ALERT: Temperature crossed threshold of "
                            + alertSystem.getThreshold() + "°C!");
                } else {
                    System.out.println("✅ Temperature is within safe range.");
                }
                System.out.println("-----------------------------");
            }
        }
    }

