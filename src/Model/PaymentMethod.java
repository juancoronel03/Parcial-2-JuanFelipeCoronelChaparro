package Model;

public abstract class PaymentMethod {
    
    protected String idPayment;
    protected double amount;

    public PaymentMethod(String idPayment, double amount) {
        this.idPayment = idPayment;
        this.amount = amount;
    }

    public String getIdPayment() { return idPayment; }
    public void setIdPayment(String idPayment) { this.idPayment = idPayment; }
    public double getAmount() { return amount; }
    public void setAmount(double amount) { this.amount = amount; }

    public abstract boolean procesarPago();

}
