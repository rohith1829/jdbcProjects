package online_order_ystem;

import java.util.List;

public interface OrderDao {
    boolean insertOrder(Order order);
    List<Order> getOrdersByCustomer(int custId);
    List<CustomerTotal> getTopCustomers(int topN);
    boolean placeOrderTransaction(Order order);
}
