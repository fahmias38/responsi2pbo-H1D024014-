package pert7;

public class EWalletPayment implements PaymentMethod {
    protected String layanan;
    protected double saldo;
    protected double nominal;

    public EWalletPayment(String layanan, double saldo, double nominal) {
        this.layanan = layanan;
        this.saldo = saldo;
        this.nominal = nominal;
    }

    @Override
    public void processPayment() {
        if (saldo >= nominal) {
            saldo-=nominal;
            System.out.println("Pembayaran berhasil!");
        } else{
            System.out.println("Pembayaran gagal! Saldo tidak cukup.");
        }
    }

    @Override
    public double getBalance() {
        return saldo-getTransactionFee();
    }

    @Override
    public String getPaymentDetails() {
        return "Detail Transaksi: Pembayaran dilakukan melalui "+layanan;
    }

    @Override
    public double getTransactionFee() {
        return 2000.0;
    }

}
