package Model;

public class BankTransfer extends PaymentMethod {
    private String bankName;
    private String accountNumber;

    public BankTransfer(String idPayment, double amount, String bankName, String accountNumber) {
        super(idPayment, amount);
        this.bankName = bankName;
        this.accountNumber = accountNumber;
    }

    public String getBankName() { return bankName; }
    public void setBankName(String bankName) { this.bankName = bankName; }
    public String getAccountNumber() { return accountNumber; }
    public void setAccountNumber(String accountNumber) { this.accountNumber = accountNumber; }

    @Override
    public boolean procesarPago() {
        System.out.println("Procesando pago con transferencia bancaria: " + bankName);
        return true; 
    }
}
