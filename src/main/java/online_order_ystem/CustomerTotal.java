package online_order_ystem;

public class CustomerTotal {
    private int custId;
    private String custName;
    private double totalAmount;

    public CustomerTotal(int custId, String custName, double totalAmount) {
        this.custId = custId;
        this.custName = custName;
        this.totalAmount = totalAmount;
    }

    public int getCustId() {
        return custId;
    }

    public void setCustId(int custId) {
        this.custId = custId;
    }

    public String getCustName() {
        return custName;
    }

    public void setCustName(String custName) {
        this.custName = custName;
    }

    public double getTotalAmount() {
        return totalAmount;
    }

    public void setTotalAmount(double totalAmount) {
        this.totalAmount = totalAmount;
    }
}
