package csd214.bookstore.pojos;

import java.util.Scanner;
import java.util.Objects;

public class Smartphone extends Electronics {
    private int cameraMP;

    // No-arg constructor
    public Smartphone() {
        super();
    }

    // Loaded constructor
    public Smartphone(String brand, int warrantyMonths, int cameraMP, double price) {
        super(brand, warrantyMonths, price);
        this.cameraMP = cameraMP;
    }

    // Getters and setters
    public int getCameraMP() {
        return cameraMP;
    }

    public void setCameraMP(int cameraMP) {
        if (cameraMP < 0) {
            throw new IllegalArgumentException("Camera MP cannot be negative");
        }
        this.cameraMP = cameraMP;
    }

    @Override
    public void initialize(Scanner input) {
        super.initialize(input);  // Get brand, warranty, price from Electronics

        System.out.println("Enter Camera Megapixels:");
        this.cameraMP = getInput(input, 12);
    }

    @Override
    public void edit(Scanner input) {
        super.edit(input);  // Edit brand, warranty, price from Electronics

        System.out.println("Edit Camera Megapixels (" + cameraMP + "):");
        this.cameraMP = getInput(input, this.cameraMP);
    }

    @Override
    public void sellItem() {
        System.out.println("Selling Smartphone: " + getBrand() +
                " with " + cameraMP + "MP camera for $" +
                String.format("%.2f", getPrice()));
    }

    @Override
    public String toString() {
        return "Smartphone{" +
                "brand='" + getBrand() + '\'' +
                ", warrantyMonths=" + getWarrantyMonths() +
                ", cameraMP=" + cameraMP +
                ", price=" + getPrice() +
                "} " + super.toString();
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Smartphone)) return false;
        if (!super.equals(o)) return false;

        Smartphone that = (Smartphone) o;
        return cameraMP == that.cameraMP;
    }

    @Override
    public int hashCode() {
        return Objects.hash(super.hashCode(), cameraMP);
    }
}