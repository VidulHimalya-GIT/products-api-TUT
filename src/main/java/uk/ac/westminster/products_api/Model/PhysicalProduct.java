// A PhysicalProduct IS-A Product because it extends Product
// Order


package uk.ac.westminster.products_api.Model;

import com.fasterxml.jackson.annotation.JsonProperty;

public class PhysicalProduct extends Product implements Discountable {
    private double weightKg;
    private String dimensions;
    // Only applyDiscount may change this; a client-sent value is ignored.
    @JsonProperty(access = JsonProperty.Access.READ_ONLY)
    private double discountedPrice;


    public PhysicalProduct(Long id, String name, double price,String dimensions,double weightKg) {
        super(id, name, price);
        this.dimensions = dimensions;
        this.weightKg = weightKg;
        this.discountedPrice = price;
    }

    @Override
    public String getSummary() {
        return "Physical: " + getName() + " | Weight: " + weightKg + " kg";
    }

    @Override
    public void applyDiscount(double rate) {
        // Shipping is never discounted, so the rate is capped at 20%.
        double capped = Math.min(rate, 0.20);
        this.discountedPrice = getPrice() * (1 - capped);
    }

    @Override
    public double getDiscountedPrice() {
        return discountedPrice;
    }

    public PhysicalProduct() {}

    public double getWeightKg() {
        return weightKg;
    }

    public void setWeightKg(double weightKg) {
        this.weightKg = weightKg;
    }

    public String getDimensions() {
        return dimensions;
    }

    public void setDimensions(String dimensions) {
        this.dimensions = dimensions;
    }
}
