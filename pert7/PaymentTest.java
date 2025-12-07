package pert7;

public class PaymentTest {

    public static void main(String[] args) {
        EWalletPayment ovo = new EWalletPayment("OVO", 150000, 50000);
        System.out.println("=== PROGRAM SISTEM PEMBAYARAN (E-WALLET) === ");

        System.out.println("Saldo awal: " + ovo.saldo);
        System.out.println("Memproses pembayaran sebesar "+ovo.nominal);
        ovo.processPayment();
        System.out.println("Sisa saldo: "+ovo.getBalance());
        System.out.println(ovo.getPaymentDetails());

    }
}
