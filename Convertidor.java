public class Convertidor {

    record Celsius(double valor) {

        public double aFahrenheit() {
            return (this.valor * 9.0 / 5.0) + 32.0;
        }
    }

    public static void main(String[] args) {

        Celsius[] temperaturasEnCelsius = {
            new Celsius(0.0),
            new Celsius(25.0),
            new Celsius(37.0),
            new Celsius(100.0)
        };

        System.out.println("========================================");
        System.out.println("   CONVERSIÓN DE CELSIUS A FAHRENHEIT ");
        System.out.println("========================================");

        for (Celsius c : temperaturasEnCelsius) {
            double fahrenheit = c.aFahrenheit();
            System.out.printf(" %.1f°C  equivale a  %.1f°F\n", c.valor(), fahrenheit);
        }
        
        System.out.println("========================================");
    }
}