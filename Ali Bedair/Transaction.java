import java.sql.Date;

public class Transaction {

    private String type;
    private double amount;
    private Date date;


    public Transaction( String type, double amount) {
        date = new Date(System.currentTimeMillis());
       
        this.type = type;
        this.amount = amount;
    }

    

    public String getType() {
        return type;
    }

    public double getAmount() {
        return amount;
    }
    public Date getDate() {
        return date;
    }
    
}
