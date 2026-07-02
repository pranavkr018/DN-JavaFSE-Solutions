package Week1.DataStructuresAndAlgorithms.ECommercePlatformSearchFunction;

import java.util.Arrays;

public class Main {

    public static int linearSearch(Product[] products, int targetId) {
        for (int i = 0; i < products.length; i++) {
            if (products[i].getProductId() == targetId) {
                return i;
            }
        }
        return -1;
    }

    public static int binarySearch(Product[] products, int targetId) {
        int left = 0;
        int right = products.length - 1;

        while (left <= right) {
            int mid = left + (right - left) / 2;
            
            if (products[mid].getProductId() == targetId) {
                return mid;
            }
            if (products[mid].getProductId() < targetId) {
                left = mid + 1;
            } else {
                right = mid - 1;
            }
        }
        return -1;
    }

    public static void main(String[] args) {
        Product[] inventory = {
            new Product(105, "Wireless Mouse", "Electronics"),
            new Product(101, "Mechanical Keyboard", "Electronics"),
            new Product(109, "Desk Lamp", "Home"),
            new Product(103, "Water Bottle", "Accessories"),
            new Product(107, "Monitor Stand", "Office")
        };

        int targetProductId = 107;

        System.out.println("--- Linear Search ---");
        int linearIndex = linearSearch(inventory, targetProductId);
        if (linearIndex != -1) {
            System.out.println("Found at index " + linearIndex + ": " + inventory[linearIndex]);
        } else {
            System.out.println("Product not found.");
        }

        Arrays.sort(inventory);

        System.out.println("\n--- Binary Search (After Sorting) ---");
        int binaryIndex = binarySearch(inventory, targetProductId);
        if (binaryIndex != -1) {
            System.out.println("Found at index " + binaryIndex + ": " + inventory[binaryIndex]);
        } else {
            System.out.println("Product not found.");
        }
    }
}
