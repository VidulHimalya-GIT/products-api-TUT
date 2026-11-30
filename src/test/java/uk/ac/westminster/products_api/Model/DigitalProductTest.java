package uk.ac.westminster.products_api.Model;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class DigitalProductTest {

    private final DigitalProduct ebook = new DigitalProduct(1L, "E-book", 9.99, "/dl/1", 4.2);

    @Test
    void shouldUpdatePriceWhenValid() {
        ebook.setPrice(7.49);

        assertEquals(7.49, ebook.getPrice(), 0.001);
    }

    @Test
    void shouldRejectNegativePrice() {
        assertThrows(IllegalArgumentException.class, () -> ebook.setPrice(-0.01));
    }

    @Test
    void shouldRejectNegativePriceInConstructor() {
        assertThrows(IllegalArgumentException.class,
                () -> new DigitalProduct(1L, "E-book", -1, "/dl/1", 4.2));
    }

    @Test
    void shouldApplyTenPercentDiscount() {
        ebook.applyDiscount(0.10);

        assertEquals(8.991, ebook.getDiscountedPrice(), 0.001);
    }

    @Test
    void shouldKeepFullPriceWhenRateIsZero() {
        ebook.applyDiscount(0);

        assertEquals(9.99, ebook.getDiscountedPrice(), 0.001);
    }

    @Test
    void shouldAcceptRateOfExactlyTwentyPercent() {
        ebook.applyDiscount(0.20);

        assertEquals(7.992, ebook.getDiscountedPrice(), 0.001);
    }

    @Test
    void shouldRejectRateBelowZero() {
        assertThrows(IllegalArgumentException.class, () -> ebook.applyDiscount(-0.01));
    }

    @Test
    void shouldRejectRateAboveTwentyPercent() {
        assertThrows(IllegalArgumentException.class, () -> ebook.applyDiscount(0.21));
    }

    @Test
    void shouldKeepDiscountedPriceWhenRateIsRejected() {
        assertThrows(IllegalArgumentException.class, () -> ebook.applyDiscount(0.21));

        assertEquals(9.99, ebook.getDiscountedPrice(), 0.001);
    }
}
