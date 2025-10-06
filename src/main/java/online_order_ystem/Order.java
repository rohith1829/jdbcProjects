package online_order_ystem;

import java.util.Date;

public class Order {
    private int orderId;
    private int custId;
    private Date orderDate;
    private double amount;

    public Order(int orderId, int custId, Date orderDate, double amount) {
        this.orderId = orderId;
        this.custId = custId;
        this.orderDate = orderDate;
        this.amount = amount;
    }

    public int getOrderId() {
        return orderId;
    }

    public void setOrderId(int orderId) {
        this.orderId = orderId;
    }

    public int getCustId() {
        return custId;
    }

    public void setCustId(int custId) {
        this.custId = custId;
    }

    public Date getOrderDate() {
        return orderDate;
    }

    public void setOrderDate(Date orderDate) {
        this.orderDate = orderDate;
    }

    public double getAmount() {
        return amount;
    }

    public void setAmount(double amount) {
        this.amount = amount;
    }
}

