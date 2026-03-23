package com.Abstraction;

    import java.util.function.Predicate;

    public class TemperatureAlert {
        private final double threshold;
        private final Predicate<Double> alertCondition;

        public TemperatureAlert(double threshold) {
            this.threshold = threshold;
            this.alertCondition = temp -> temp > threshold;
        }

        public boolean checkTemperature(double temperature) {
            return alertCondition.test(temperature);
        }

        public double getThreshold() {
            return threshold;
        }
    }

