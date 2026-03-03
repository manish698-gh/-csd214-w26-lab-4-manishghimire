package csd214.bookstore.pojos;

import java.util.Scanner;

public abstract class Electronics extends Product {
    private int warrantyMonths;
    private String brand;
    private double price;

    // No-arg constructor
    public Electronics() {
        super();
    }

    // Loaded constructor
    public Electronics(String brand, int warrantyMonths, double price) {
        super();
        this.brand = brand;
        this.warrantyMonths = warrantyMonths;
        this.price = price;
    }

    // Getters and setters
    public String getBrand() {
        return brand;
    }

    public void setBrand(String brand) {
        this.brand = brand;
    }

    public int getWarrantyMonths() {
        return warrantyMonths;
    }

    public void setWarrantyMonths(int warrantyMonths) {
        this.warrantyMonths = warrantyMonths;
    }

    @Override
    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        if (price < 0) {
            throw new IllegalArgumentException("Price cannot be negative");
        }
        this.price = price;
    }

    @Override
    public void initialize(Scanner input) {
        System.out.println("Enter Brand:");
        this.brand = getInput(input, "Generic");

        System.out.println("Enter Warranty (months):");
        this.warrantyMonths = getInput(input, 12);

        System.out.println("Enter Price:");
        this.price = getInput(input, 0.0);
    }

    @Override
    public void edit(Scanner input) {
        System.out.println("Edit Brand (" + brand + "):");
        this.brand = getInput(input, this.brand);

        System.out.println("Edit Warranty (" + warrantyMonths + " months):");
        this.warrantyMonths = getInput(input, this.warrantyMonths);

        System.out.println("Edit Price ($" + price + "):");
        this.price = getInput(input, this.price);
    }

    @Override
    public String toString() {
        return "Electronics{" +
                "brand='" + brand + '\'' +
                ", warrantyMonths=" + warrantyMonths +
                ", price=" + price +
                "} " + super.toString();
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Electronics)) return false;
        if (!super.equals(o)) return false;

        Electronics that = (Electronics) o;

        if (warrantyMonths != that.warrantyMonths) return false;
        if (Double.compare(that.price, price) != 0) return false;
        return brand != null ? brand.equals(that.brand) : that.brand == null;
    }

    @Override
    public int hashCode() {
        int result = super.hashCode();
        long temp;
        result = 31 * result + warrantyMonths;
        result = 31 * result + (brand != null ? brand.hashCode() : 0);
        temp = Double.doubleToLongBits(price);
        result = 31 * result + (int) (temp ^ (temp >>> 32));
        return result;
    }
}