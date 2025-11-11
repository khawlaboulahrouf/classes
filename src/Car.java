public class Car {
        String brand;
        String model;
        int year;

        public Car() {
            brand = "Unknown";
            model = "Unknown";
            year = 0;
        }

        public Car(String brand, String model, int year) {
            this.brand = brand;
            this.model = model;
            this.year = year;
        }

        public void displayCar() {
            System.out.println("Brand: " + brand);
            System.out.println("Model: " + model);
            System.out.println("Year: " + year);
        }

        public static void main(String[] args) {
            Car car1 = new Car();
            car1.displayCar();

            System.out.println();

            Car car2 = new Car("Toyota", "Corolla", 2022);
            car2.displayCar();
        }
    }

