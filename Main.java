public class Payment {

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
public class OnlinePayment extends Payment {

    private String transactionId;

    public OnlinePayment(double amount, String transactionId) {
        super(amount);
        this.transactionId = transactionId;
    }

    public void displayTransaction() {
        System.out.println("Transaction ID: " + transactionId);
    }
}


public class UPIPayment extends OnlinePayment {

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





public abstract class Main {
    public static void main(String args[]){
        
}
