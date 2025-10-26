import java.time.Year;

public class Main {
    public static void main(String[] args) {
        Car[] cars = {
            new Car(1, "Toyota", "Camry", 2018, "White", 20000, "ABC123"),
            new Car(2, "BMW", "X5", 2020, "Black", 50000, "XYZ789"),
            new Car(3, "Toyota", "Corolla", 2015, "Gray", 15000, "QWE456")
        };

        Car[] toyotas = getCarByBrend(cars, "Toyota");
        System.out.println("Машины марки Toyota: " + toyotas.length);

        Car[] oldToyotas = getCarByBrendAndYearOperational(cars, "Toyota", 5);
        System.out.println("Toyota старше 5 лет: " + oldToyotas.length);
    }

    public static Car[] getCarByBrend(Car[] cars, String brand) {
        int count = 0;
        for (Car car : cars) {
            if (car.getBrand().equalsIgnoreCase(brand)) count++;
        }
        Car[] result = new Car[count];
        int i = 0;
        for (Car car : cars) {
            if (car.getBrand().equalsIgnoreCase(brand)) result[i++] = car;
        }
        return result;
    }

    public static Car[] getCarByBrendAndYearOperational(Car[] cars, String brand, int years) {
        int currentYear = Year.now().getValue();
        int count = 0;
        for (Car car : cars) {
            if (car.getBrand().equalsIgnoreCase(brand) && (currentYear - car.getYear()) > years) {
                count++;
            }
        }

        Car[] result = new Car[count];
        int i = 0;
        for (Car car : cars) {
            if (car.getBrand().equalsIgnoreCase(brand) && (currentYear - car.getYear()) > years) {
                result[i++] = car;
            }
        }
        return result;
    }
}
