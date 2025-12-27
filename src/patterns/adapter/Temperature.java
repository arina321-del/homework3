package patterns.adapter;

public class Temperature {


        static class OldThermometer {
            int getTempCelsius() {
                return 22;
            }
        }

        interface TemperatureSensor {
            double getTemperature();
        }

        static class ThermometerAdapter implements TemperatureSensor {
            private OldThermometer thermometer;

            ThermometerAdapter(OldThermometer thermometer) {
                this.thermometer = thermometer;
            }

            @Override
            public double getTemperature() {
                return thermometer.getTempCelsius();
            }
        }

        public static void main(String[] args) {
            OldThermometer oldThermometer = new OldThermometer();

            TemperatureSensor sensor =
                    new ThermometerAdapter(oldThermometer);

            System.out.println(sensor.getTemperature());
        }
    }