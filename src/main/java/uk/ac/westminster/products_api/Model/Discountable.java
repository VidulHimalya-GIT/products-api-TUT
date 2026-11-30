package uk.ac.westminster.products_api.Model;

public interface Discountable {
    void applyDiscount(double rate);

    double getDiscountedPrice();
}
