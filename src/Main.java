import java.util.Arrays;
import java.util.Comparator;
import java.util.Objects;

/**
 * The SportEquipment class represents a piece of sports equipment
 * with several characteristics such as name, type, price, weight, and brand.
 */
class SportEquipment {

    private String name;
    private String type;
    private double price;
    private double weight;
    private String brand;

    /**
     * Constructs a SportEquipment object with validation.
     *
     * @param name   the name of the equipment
     * @param type   the type of the equipment
     * @param price  the price of the equipment (must be non-negative)
     * @param weight the weight of the equipment (must be positive)
     * @param brand  the brand of the equipment
     * @throws IllegalArgumentException if any argument is invalid
     */
    public SportEquipment(String name, String type, double price, double weight, String brand) {
        if (name == null || type == null || brand == null) {
            throw new IllegalArgumentException("Name, type, and brand cannot be null.");
        }
        if (price < 0) {
            throw new IllegalArgumentException("Price cannot be negative.");
        }
        if (weight <= 0) {
            throw new IllegalArgumentException("Weight must be greater than zero.");
        }

        this.name = name;
        this.type = type;
        this.price = price;
        this.weight = weight;
        this.brand = brand;
    }

    public String getName() {
        return name;
    }

    public String getType() {
        return type;
    }

    public double getPrice() {
        return price;
    }

    public double getWeight() {
        return weight;
    }

    public String getBrand() {
        return brand;
    }

    @Override
    public String toString() {
        return String.format("Name: %s | Type: %s | Price: %.2f | Weight: %.2f | Brand: %s",
                name, type, price, weight, brand);
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof SportEquipment)) {
            return false;
        }
        SportEquipment other = (SportEquipment) obj;
        return Double.compare(price, other.price) == 0
                && Double.compare(weight, other.weight) == 0
                && name.equals(other.name)
                && type.equals(other.type)
                && brand.equals(other.brand);
    }

    @Override
    public int hashCode() {
        return Objects.hash(name, type, price, weight, brand);
    }
}

/**
 * The Main class contains the executable method that demonstrates
 * creation, sorting, and searching of SportEquipment objects.
 */
public class Main {

    /**
     * The entry point of the application.
     *
     * @param args the input arguments (not used)
     */
    public static void main(String[] args) {
        try {
            SportEquipment[] equipmentArray = {
                    new SportEquipment("Ball", "Football", 400, 0.45, "Adidas"),
                    new SportEquipment("Racket", "Tennis", 1200, 0.35, "Wilson"),
                    new SportEquipment("Gloves", "Boxing", 800, 0.50, "Everlast"),
                    new SportEquipment("Helmet", "Cycling", 950, 0.60, "Giro"),
                    new SportEquipment("Skateboard", "Skating", 1500, 2.2, "Element")
            };

            System.out.println("Original array:");
            printArray(equipmentArray);

            // Sorting: price ascending, then weight descending
            Arrays.sort(equipmentArray, Comparator
                    .comparingDouble(SportEquipment::getPrice)
                    .thenComparing(Comparator.comparingDouble(SportEquipment::getWeight).reversed()));

            System.out.println("\nSorted array (price ↑, weight ↓):");
            printArray(equipmentArray);

            // Searching for a specific equipment
            SportEquipment target = new SportEquipment("Gloves", "Boxing", 800, 0.50, "Everlast");
            int foundIndex = findEquipment(equipmentArray, target);

            if (foundIndex >= 0) {
                System.out.println("\nIdentical object found at index: " + foundIndex);
                System.out.println(equipmentArray[foundIndex]);
            } else {
                System.out.println("\nNo identical object found in the array.");
            }

        } catch (IllegalArgumentException e) {
            System.err.println("Invalid data provided: " + e.getMessage());
        } catch (NullPointerException e) {
            System.err.println("Null reference encountered: " + e.getMessage());
        } catch (ArrayIndexOutOfBoundsException e) {
            System.err.println("Array index is out of range: " + e.getMessage());
        } catch (Exception e) {
            System.err.println("Unexpected error occurred: " + e.getMessage());
        }
    }

    /**
     * Prints all elements of the provided array.
     *
     * @param array the array of SportEquipment objects
     */
    private static void printArray(SportEquipment[] array) {
        if (array == null) {
            throw new NullPointerException("Array cannot be null.");
        }
        for (SportEquipment equipment : array) {
            if (equipment != null) {
                System.out.println(equipment);
            } else {
                System.out.println("Null element encountered in array.");
            }
        }
    }

    /**
     * Searches for an identical SportEquipment object in the array.
     *
     * @param array  the array of SportEquipment objects
     * @param target the object to search for
     * @return the index of the found object, or -1 if not found
     */
    private static int findEquipment(SportEquipment[] array, SportEquipment target) {
        if (array == null || target == null) {
            throw new IllegalArgumentException("Array and target cannot be null.");
        }
        for (int i = 0; i < array.length; i++) {
            if (target.equals(array[i])) {
                return i;
            }
        }
        return -1;
    }
}
