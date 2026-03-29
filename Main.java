import java.util.Scanner;

class Car {
    private String idNumber;
    private String brand;
    private String model;
    private int year;
    private String color;
    private String registrationNumber;
    private double price;

    public Car(String idNumber, String brand, String model, int year, String color, String registrationNumber, double price) {
        this.idNumber = idNumber;
        this.brand = brand;
        this.model = model;
        this.year = year;
        this.color = color;
        this.registrationNumber = registrationNumber;
        this.price = price;
    }

    public String getIdNumber() {
        return idNumber;
    }

    public String getBrand() {
        return brand;
    }

    public String getModel() {
        return model;
    }

    public int getYear() {
        return year;
    }

    public String getColor() {
        return color;
    }

    public String getRegistrationNumber() {
        return registrationNumber;
    }

    public double getPrice() {
        return price;
    }

    public int getYearsInUse(int currentYear) {
        return currentYear - year;
    }
}

public class Main {
    static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {

        int size = readInt("Enter number of cars (at least 5): ", 5, 1000);
        Car[] cars = new Car[size];

        for (int i = 0; i < cars.length; i++) {
            System.out.println("\nEnter data for car #" + (i + 1));
            String idNumber = readNonEmptyString("Identification number: ");
            String brand = readNonEmptyString("Brand: ");
            String model = readNonEmptyString("Model: ");
            int year = readInt("Year of manufacture: ", 1900, 2026);
            String color = readNonEmptyString("Color: ");
            String registrationNumber = readNonEmptyString("Registration number: ");
            double price = readDouble("Price: ", 0.01, 1000000000.0);

            cars[i] = new Car(idNumber, brand, model, year, color, registrationNumber, price);
        }

        System.out.println("\nAll entered cars:");
        printTableHeader();
        for (Car car : cars) {
            printCar(car);
        }

        System.out.println("\nSearch 1: List of cars of a given brand");
        String searchBrand = readNonEmptyString("Enter brand: ");
        Car[] brandCars = getCarsByBrand(cars, searchBrand);
        printSearchResult(brandCars);

        System.out.println("\nSearch 2: List of cars of a given model that have been used for more than N years");
        String searchModel = readNonEmptyString("Enter model: ");
        int nYears = readInt("Enter minimum years in use: ", 0, 200);
        Car[] modelAndYearsCars = getCarsByModelAndYears(cars, searchModel, nYears, 2026);
        printSearchResult(modelAndYearsCars);

        System.out.println("\nSearch 3: List of cars of a given year with price greater than the specified one");
        int searchYear = readInt("Enter year of manufacture: ", 1900, 2026);
        double minPrice = readDouble("Enter minimum price: ", 0.01, 1000000000.0);
        Car[] yearAndPriceCars = getCarsByYearAndMinPrice(cars, searchYear, minPrice);
        printSearchResult(yearAndPriceCars);
    }

    public static String readNonEmptyString(String prompt) {
        while (true) {
            try {
                System.out.print(prompt);
                String value = scanner.nextLine().trim();
                if (value.isEmpty()) {
                    throw new IllegalArgumentException("Input cannot be empty.");
                }
                return value;
            } catch (IllegalArgumentException e) {
                System.out.println("Error: " + e.getMessage() + " Please try again.");
            }
        }
    }

    public static int readInt(String prompt, int min, int max) {
        while (true) {
            try {
                System.out.print(prompt);
                int value = Integer.parseInt(scanner.nextLine().trim());
                if (value < min || value > max) {
                    throw new IllegalArgumentException("Number must be in range from " + min + " to " + max + ".");
                }
                return value;
            } catch (NumberFormatException e) {
                System.out.println("Error: invalid integer format. Please try again.");
            } catch (IllegalArgumentException e) {
                System.out.println("Error: " + e.getMessage() + " Please try again.");
            }
        }
    }

    public static double readDouble(String prompt, double min, double max) {
        while (true) {
            try {
                System.out.print(prompt);
                double value = Double.parseDouble(scanner.nextLine().trim());
                if (value < min || value > max) {
                    throw new IllegalArgumentException("Number must be in range from " + min + " to " + max + ".");
                }
                return value;
            } catch (NumberFormatException e) {
                System.out.println("Error: invalid real number format. Please try again.");
            } catch (IllegalArgumentException e) {
                System.out.println("Error: " + e.getMessage() + " Please try again.");
            }
        }
    }

    public static Car[] getCarsByBrand(Car[] cars, String brand) {
        int count = 0;
        for (Car car : cars) {
            if (car.getBrand().equalsIgnoreCase(brand)) {
                count++;
            }
        }

        Car[] result = new Car[count];
        int index = 0;
        for (Car car : cars) {
            if (car.getBrand().equalsIgnoreCase(brand)) {
                result[index++] = car;
            }
        }
        return result;
    }

    public static Car[] getCarsByModelAndYears(Car[] cars, String model, int nYears, int currentYear) {
        int count = 0;
        for (Car car : cars) {
            if (car.getModel().equalsIgnoreCase(model) && car.getYearsInUse(currentYear) > nYears) {
                count++;
            }
        }

        Car[] result = new Car[count];
        int index = 0;
        for (Car car : cars) {
            if (car.getModel().equalsIgnoreCase(model) && car.getYearsInUse(currentYear) > nYears) {
                result[index++] = car;
            }
        }
        return result;
    }

    public static Car[] getCarsByYearAndMinPrice(Car[] cars, int year, double minPrice) {
        int count = 0;
        for (Car car : cars) {
            if (car.getYear() == year && car.getPrice() > minPrice) {
                count++;
            }
        }

        Car[] result = new Car[count];
        int index = 0;
        for (Car car : cars) {
            if (car.getYear() == year && car.getPrice() > minPrice) {
                result[index++] = car;
            }
        }
        return result;
    }

    public static void printTableHeader() {
        System.out.printf("%-15s %-12s %-12s %-8s %-12s %-18s %-12s%n",
                "ID Number", "Brand", "Model", "Year", "Color", "Registration No.", "Price");
        System.out.println("-----------------------------------------------------------------------------------------------");
    }

    public static void printCar(Car car) {
        System.out.printf("%-15s %-12s %-12s %-8d %-12s %-18s %-12.2f%n",
                car.getIdNumber(),
                car.getBrand(),
                car.getModel(),
                car.getYear(),
                car.getColor(),
                car.getRegistrationNumber(),
                car.getPrice());
    }

    public static void printSearchResult(Car[] cars) {
        if (cars.length == 0) {
            System.out.println("No cars found for the specified criteria.");
            return;
        }

        printTableHeader();
        for (Car car : cars) {
            printCar(car);
        }
    }
}