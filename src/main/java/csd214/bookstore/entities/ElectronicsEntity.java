package csd214.bookstore.entities;

import jakarta.persistence.*;

@Entity
@DiscriminatorValue("ELECTRONICS")
public abstract class ElectronicsEntity extends ProductEntity {
    private int warrantyMonths;
    private String brand;

    // No-arg constructor (REQUIRED by JPA!)
    public ElectronicsEntity() {}

    // Modified constructor - use setName() and setPrice() instead of super(price)
    public ElectronicsEntity(String brand, int warrantyMonths, double price) {
        super();  // Calls ProductEntity() constructor which generates productId
        this.brand = brand;
        this.warrantyMonths = warrantyMonths;
        setPrice(price);  // Use setter instead of constructor
        setName(brand + " Smartphone");  // Optional: set a name
    }

    // Getters and setters
    public String getBrand() { return brand; }
    public void setBrand(String brand) { this.brand = brand; }

    public int getWarrantyMonths() { return warrantyMonths; }
    public void setWarrantyMonths(int warrantyMonths) {
        this.warrantyMonths = warrantyMonths;
    }

    @Override
    public String toString() {
        return "ElectronicsEntity{" +
                "brand='" + brand + '\'' +
                ", warrantyMonths=" + warrantyMonths +
                ", price=" + getPrice() +
                ", productId='" + getProductId() + '\'' +
                ", name='" + getName() + '\'' +
                '}';
    }
}