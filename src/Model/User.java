package Model;
import java.util.ArrayList;
import java.util.List;


public class User {
  private int id;
    private String name;
    private List<Loan> loans;
    private String phoneNumber;

    public User(int id, String name, String phoneNumber) {
        this.id = id;
        this.name = name;
        this.phoneNumber = phoneNumber;
        this.loans = new ArrayList<>();
    }

    public void addLoan(Loan loan) { loans.add(loan); }


    public List<Loan> getLoans() { return loans; }
    public String getPhoneNumber() { return phoneNumber; }
    public void setphoneNumber(String phoneNumber) { this.phoneNumber = phoneNumber; }

    @Override
    public String toString() {
        return id + " - " + name + " (" + phoneNumber + ")";
    }
}
  

