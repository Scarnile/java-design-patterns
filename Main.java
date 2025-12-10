public class Main {
    public static void main(String[] args) {
        TaxCalculator calculator = geTaxCalculator();
        calculator.calculateTax();
    }

    public static TaxCalculator geTaxCalculator() {
        return new TaxCalculator2019();
    }
}

class TaxCalculator2019 implements TaxCalculator {

    public void calculateTax() {
        System.out.println("2019 Calculator");
    }

    public float calculateInsurance() {
        return 0;
    }

}

class TaxCalculator2020 implements TaxCalculator {

    public void calculateTax() {
        System.out.println("2020 Calculator");

    }

}

interface TaxCalculator {
    void calculateTax();
}