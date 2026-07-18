// Parent class
class Printer {
    void print() {
        System.out.println("Printer is printing...");
    }
}

// Child class 1
class ColorPrinter extends Printer {
    @Override
    void print() {
        System.out.println("Color Printer is printing in color.");
    }
}

// Child class 2
class BlackWhitePrinter extends Printer {
    @Override
    void print() {
        System.out.println("Black & White Printer is printing.");
    }
}

// Main class
public class PrinterSystem {
    public static void main(String[] args) {

        // Runtime Polymorphism
        Printer p;
9*/-        p = new ColorPrinter();
        p.print();

        p = new BlackWhitePrinter();
        p.print();
    }
}