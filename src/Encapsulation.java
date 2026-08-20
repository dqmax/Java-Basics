public class Encapsulation {
    public static void main(String[] args) {
        // hide internal state of the object and grant controlled access to it.
        // the object data should be modified only through specially provided methods. For example:
        // GETTER - method that makes field readable
        // SETTER - method that makes field writeable

        Invoice invoice = new Invoice(1, "unpaid", 3000);

        invoice.setStatus("paid");

        System.out.println("Invoice ID is " + invoice.getId());
        System.out.println("Amount is " + invoice.getAmount());
        System.out.println("Status is " + invoice.getStatus());
    }
}

class Invoice {
    private int id;
    private String status;
    private double amount;


    Invoice(int id,  String status, double amount) {
        this.id = id;
        this.status = status;
        this.amount = amount;
    }

    public int getId() {
        return id;
    }

    public String getStatus() {
        return status;
    }

    public double getAmount() {
        return amount;
    }

    public void setAmount(double amount) {
        this.amount =  amount;
    }
    public void setStatus(String status) {
        this.status = status;
    }
}

