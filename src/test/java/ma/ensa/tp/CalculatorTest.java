package ma.ensa.tp;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

class CalculatorTest {

    private final Calculator calculator = new Calculator();

    // ==========================================
    // 1. Tests des cas normaux
    // ==========================================

    @Test
    void additionDeuxEntiers() {
        int resultat = calculator.add(5, 3);

        assertEquals(8, resultat);
    }

    @Test
    void soustractionDeuxEntiers() {
        int resultat = calculator.subtract(3, 5);

        assertEquals(-2, resultat);
    }

    @Test
    void multiplicationDeuxEntiers() {
        int resultat = calculator.multiply(6, 4);

        assertEquals(24, resultat);
    }

    @Test
    void divisionDeuxEntiers() {
        double resultat = calculator.divide(7, 2);

        assertEquals(3.5, resultat, 1e-9);
    }

    @Test
    void calculTotal() {
        double resultat = calculator.calculateTotal(120, 3);

        assertEquals(360, resultat, 1e-9);
    }

    @Test
    void appliquerRemise() {
        double resultat = calculator.applyDiscount(500, 10);

        assertEquals(450, resultat, 1e-9);
    }

    // ==========================================
    // 2. Tests des cas limites
    // ==========================================

    @Test
    void multiplicationParZero() {
        assertEquals(0, calculator.multiply(8, 0));
    }

    @Test
    void divisionDeZero() {
        assertEquals(0, calculator.divide(0, 5), 1e-9);
    }

    @Test
    void prixZero() {
        assertEquals(0, calculator.calculateTotal(0, 2), 1e-9);
    }

    @Test
    void remiseZero() {
        assertEquals(500, calculator.applyDiscount(500, 0), 1e-9);
    }

    @Test
    void remiseCentPourCent() {
        assertEquals(0, calculator.applyDiscount(500, 100), 1e-9);
    }

    // ==========================================
    // 3. Tests des exceptions
    // ==========================================

    @Test
    void divisionParZero() {
        assertThrows(IllegalArgumentException.class,
                () -> calculator.divide(5, 0));
    }

    @Test
    void prixNegatif() {
        assertThrows(IllegalArgumentException.class,
                () -> calculator.calculateTotal(-10, 2));
    }

    @Test
    void quantiteZero() {
        assertThrows(IllegalArgumentException.class,
                () -> calculator.calculateTotal(10, 0));
    }

    @Test
    void montantNegatif() {
        assertThrows(IllegalArgumentException.class,
                () -> calculator.applyDiscount(-100, 10));
    }

    @Test
    void remiseNegative() {
        assertThrows(IllegalArgumentException.class,
                () -> calculator.applyDiscount(100, -1));
    }

    @Test
    void remiseSuperieureCent() {
        assertThrows(IllegalArgumentException.class,
                () -> calculator.applyDiscount(100, 101));
    }
}