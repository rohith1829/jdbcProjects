package online_order_ystem;

import org.junit.jupiter.api.*;
import java.util.Date;
import java.util.List;
import static org.junit.jupiter.api.Assertions.*;

@TestMethodOrder(MethodOrderer.OrderAnnotation.class)
public class OrderDaoTest {

    private static OrderDao dao;

    @BeforeAll
    static void setup() {
        dao = new OrderDaoImpl();
    }

    @Test
    @org.junit.jupiter.api.Order(1)
    void testInsertOrder() {
        Order order = new Order(210, 1, new Date(), 4500);
        boolean result = dao.insertOrder(order);
        assertTrue(result, "Insert order should return true");
    }

    @Test
    @org.junit.jupiter.api.Order(2)
    void testGetOrdersByCustomer() {
        List<Order> orders = dao.getOrdersByCustomer(1);
        assertNotNull(orders, "Orders list should not be null");
        assertTrue(orders.size() > 0, "Customer 1 should have orders");
    }

    @Test
    @org.junit.jupiter.api.Order(3)
    void testGetTopCustomers() {
        List<CustomerTotal> topCustomers = dao.getTopCustomers(3);
        assertNotNull(topCustomers, "Top customers list should not be null");
        assertTrue(topCustomers.size() <= 3, "Should return top 3 or less");
    }

    @Test
    @org.junit.jupiter.api.Order(4)
    void testPlaceOrderTransaction() {
        Order order = new Order(206, 2, new Date(), 5000);
        boolean result = dao.placeOrderTransaction(order);
        assertTrue(result, "Transaction should succeed and commit");
    }
}
