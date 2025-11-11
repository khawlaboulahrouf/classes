public class Temperature {

        double celsius;

        public Temperature(double celsius) {
            this.celsius = celsius;
        }

        public double toFahrenheit() {
            return (celsius * 9 / 5) + 32;
        }

        public void display() {
            System.out.println("Temperature in Celsius: " + celsius + "°C");
            System.out.println("Temperature in Fahrenheit: " + toFahrenheit() + "°F");
        }

        public static void main(String[] args) {
            Temperature temp1 = new Temperature(25.0);
            temp1.display();
        }

}
