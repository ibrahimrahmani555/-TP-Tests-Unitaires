package ma.ensa.tp;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

class CalculatorTest {

    @Test
    void additionDeuxEntiers() {
        Calculator calculator = new Calculator();

        int resultat = calculator.add(5, 3);

        assertEquals(8, resultat);
    }

    @Test
    void subtractDeuxEntier (){
        Calculator calculator = new Calculator();

        int resultat = calculator.subtract(3, 5);

        assertEquals(-2, resultat);
    }

    @Test
    void multiplyDeuxEntier (){
        Calculator calculator = new Calculator();

        int resultat = calculator.multiply(6, 4);

        assertEquals(24, resultat);
    }

    @Test
    void divideDeuxEntier (){
        Calculator calculator = new Calculator();

        double resultat = calculator.divide(7, 2);

        assertEquals(3.5, resultat, 1e-9);
    }

    @Test
    void calculTotal() {
        Calculator calculator = new Calculator();

        double resultat = calculator.calculateTotal(120, 3);
        assertEquals(360,resultat , 1e-9);
    }

    @Test
    void appliquerRemise() {
        Calculator calculator = new Calculator();

        double resultat = calculator.applyDiscount(500, 10);
        assertEquals(450,resultat , 1e-9);
    }
}
