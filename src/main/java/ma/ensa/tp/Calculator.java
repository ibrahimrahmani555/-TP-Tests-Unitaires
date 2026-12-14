package ma.ensa.tp;

public class Calculator {

    public int add(int a, int b) {
        return a + b;
    }

    public int subtract(int a, int b) {
        return a - b;
    }

    public int multiply(int a, int b) {
        return a * b;
    }

    public double divide(int a, int b) {
        if (b == 0) {
            throw new IllegalArgumentException("Division par zéro");
        }
        return (double) a / b;
    }

    public double calculateTotal(double price, int quantity) {
        if (price < 0 || quantity <= 0) {
            throw new IllegalArgumentException("Prix ou quantité invalide");
        }
        return price * quantity;
    }

    public double applyDiscount(double amount, double rate) {
        if (amount < 0 || rate < 0 || rate > 100) {
            throw new IllegalArgumentException("Montant ou taux invalide");
        }
        return amount * (1 - rate / 100);
    }

    @Test
    void multiplicationParZero() {
        assertEquals(0, calculator.multiply(8, 0));
    }

    @Test
    void divisionDeZero() {
        assertEquals(0, calculator.divide(0, 5), 1e-9);
    }

    @Test
    void divisionParZero() {
        assertThrows(IllegalArgumentException.class,
            () -> calculator.divide(5, 0));
    }

    @Test
    void prixZero() {
        assertEquals(0, calculator.calculateTotal(0, 2), 1e-9);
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
    void remiseZero() {
        assertEquals(500, calculator.applyDiscount(500, 0), 1e-9);
    }

    @Test
    void remiseCentPourCent() {
        assertEquals(0, calculator.applyDiscount(500, 100), 1e-9);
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
