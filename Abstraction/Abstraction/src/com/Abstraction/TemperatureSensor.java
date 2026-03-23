package com.Abstraction;

public class TemperatureSensor {

        private double currentTemperature;

        public TemperatureSensor(double initialTemperature) {
            this.currentTemperature = initialTemperature;
        }

        public double readTemperature() {
            return currentTemperature;
        }

        public void setTemperature(double temperature) {
            this.currentTemperature = temperature;
        }
    }

