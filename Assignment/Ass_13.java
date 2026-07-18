// Interface for Payment Operations
interface Payable {
    void processPayment(double amount);
    String getPaymentDetails();
    void refundPayment(double amount);
}

// Interface for Tax Operations
interface Taxable {
    double calculateTax();
    void generateTaxInvoice();
}

// Interface for Logging Activities
interface Loggable {
    void logActivity(String action);
}

//-----------------------------------------------------
// Credit Card Payment Class
//-----------------------------------------------------

class CreditCardPayment implements Payable, Taxable, Loggable {

    private String cardNumber;
    private double amount;
    private String status;
    private double tax;

    public CreditCardPayment(String cardNumber) {
        this.cardNumber = cardNumber;
        this.status = "Pending";
    }

    @Override
    public void processPayment(double amount) {
        this.amount = amount;
        this.status = "Completed";

        System.out.println("\nCredit Card Payment Successful.");
        logActivity("Paid ₹" + amount + " using Credit Card");
    }

    @Override
    public String getPaymentDetails() {
        return "Card Number : " + cardNumber +
               "\nAmount      : ₹" + amount +
               "\nStatus      : " + status;
    }

    @Override
    public void refundPayment(double amount) {
        status = "Refunded";

        System.out.println("Refunded ₹" + amount + " to Credit Card.");
        logActivity("Credit Card Refund Successful");
    }

    @Override
    public double calculateTax() {
        tax = amount * 0.18;
        return tax;
    }

    @Override
    public void generateTaxInvoice() {
        System.out.println("------ Credit Card Tax Invoice ------");
        System.out.println("Amount : ₹" + amount);
        System.out.println("Tax    : ₹" + tax);
    }

    @Override
    public void logActivity(String action) {
        System.out.println("Log : " + action);
    }
}

//-----------------------------------------------------
// PayPal Payment Class
//-----------------------------------------------------

class PayPalPayment implements Payable, Taxable, Loggable {

    private String email;
    private double amount;
    private String status;
    private double tax;

    public PayPalPayment(String email) {
        this.email = email;
        this.status = "Pending";
    }

    @Override
    public void processPayment(double amount) {
        this.amount = amount;
        this.status = "Completed";

        System.out.println("\nPayPal Payment Successful.");
        logActivity("Paid ₹" + amount + " using PayPal");
    }

    @Override
    public String getPaymentDetails() {
        return "PayPal Email : " + email +
               "\nAmount       : ₹" + amount +
               "\nStatus       : " + status;
    }

    @Override
    public void refundPayment(double amount) {
        status = "Refunded";

        System.out.println("Refunded ₹" + amount + " to PayPal.");
        logActivity("PayPal Refund Successful");
    }

    @Override
    public double calculateTax() {
        tax = amount * 0.10;
        return tax;
    }

    @Override
    public void generateTaxInvoice() {
        System.out.println("------ PayPal Tax Invoice ------");
        System.out.println("Amount : ₹" + amount);
        System.out.println("Tax    : ₹" + tax);
    }

    @Override
    public void logActivity(String action) {
        System.out.println("Log : " + action);
    }
}

//-----------------------------------------------------
// UPI Payment Class
//-----------------------------------------------------

class UPIPayment implements Payable, Taxable, Loggable {

    private String upiId;
    private double amount;
    private String status;
    private double tax;

    public UPIPayment(String upiId) {
        this.upiId = upiId;
        this.status = "Pending";
    }

    @Override
    public void processPayment(double amount) {
        this.amount = amount;
        this.status = "Completed";

        System.out.println("\nUPI Payment Successful.");
        logActivity("Paid ₹" + amount + " using UPI");
    }

    @Override
    public String getPaymentDetails() {
        return "UPI ID : " + upiId +
               "\nAmount : ₹" + amount +
               "\nStatus : " + status;
    }

    @Override
    public void refundPayment(double amount) {
        status = "Refunded";

        System.out.println("Refunded ₹" + amount + " to UPI.");
        logActivity("UPI Refund Successful");
    }

    @Override
    public double calculateTax() {
        tax = amount * 0.05;
        return tax;
    }

    @Override
    public void generateTaxInvoice() {
        System.out.println("------ UPI Tax Invoice ------");
        System.out.println("Amount : ₹" + amount);
        System.out.println("Tax    : ₹" + tax);
    }

    @Override
    public void logActivity(String action) {
        System.out.println("Log : " + action);
    }
}

//-----------------------------------------------------
// Main Class
//-----------------------------------------------------

public class Ass_13 {

    public static void main(String[] args) {

        // Credit Card Payment
        CreditCardPayment credit = new CreditCardPayment("1234-5678-9012-3456");

        credit.processPayment(2500);
        System.out.println(credit.getPaymentDetails());
        System.out.println("Calculated Tax : ₹" + credit.calculateTax());
        credit.generateTaxInvoice();
        credit.refundPayment(2500);

        System.out.println("\n====================================");

        // PayPal Payment
        PayPalPayment paypal = new PayPalPayment("user@gmail.com");

        paypal.processPayment(5000);
        System.out.println(paypal.getPaymentDetails());
        System.out.println("Calculated Tax : ₹" + paypal.calculateTax());
        paypal.generateTaxInvoice();
        paypal.refundPayment(5000);

        System.out.println("\n====================================");

        // UPI Payment
        UPIPayment upi = new UPIPayment("user@oksbi");

        upi.processPayment(1500);
        System.out.println(upi.getPaymentDetails());
        System.out.println("Calculated Tax : ₹" + upi.calculateTax());
        upi.generateTaxInvoice();
        upi.refundPayment(1500);
    }
}