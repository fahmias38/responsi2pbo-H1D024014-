package pert7;

public interface PaymentMethod {
    public void processPayment();
    public String getPaymentDetails();
    public double getTransactionFee();
    public double getBalance();
}
