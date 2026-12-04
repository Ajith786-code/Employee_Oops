
class Payment {

    private double amount;

    public Payment(double amount) {
        this.amount = amount;
    }

    public double getAmount() {
        return amount;
    }

    public void processPayment() {
        System.out.println("Processing payment...");
    }
}

class OnlinePayment extends Payment {

    private String transactionId;

    public OnlinePayment(double amount, String transactionId) {
        super(amount);
        this.transactionId = transactionId;
    }

    public void displayTransaction() {
        System.out.println("Transaction ID: " + transactionId);
    }
}

class UPIPayment extends OnlinePayment {

    public UPIPayment(double amount, String transactionId) {
        super(amount, transactionId);
    }

    @Override
    public void processPayment() {

        System.out.println("UPI Payment Successful!");
        System.out.println("Amount: Rs." + getAmount());

        displayTransaction();
    }
}

class CardPayment extends OnlinePayment {

    public CardPayment(double amount, String transactionId) {
        super(amount, transactionId);
    }

    @Override
    public void processPayment() {

        System.out.println("Card Payment Successful!");
        System.out.println("Amount: Rs." + getAmount());

        displayTransaction();
    }
}

public class PaymentMain {

    public static void main(String[] args) {

        Payment payment;

        // UPI Payment
        payment = new UPIPayment(500, "UPI101");
        payment.processPayment();

        System.out.println("----------------------");

        // Card Payment
        payment = new CardPayment(1000, "CARD101");
        payment.processPayment();
    }
}
    