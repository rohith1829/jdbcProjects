package employee_management_system;

import org.junit.jupiter.api.*;
import static org.junit.jupiter.api.Assertions.*;
import java.util.List;

public class EmployeeDaoTest {
    private EmployeeDao dao;

    @BeforeEach
    void setUp() {
        dao = new EmployeeDaoImpl();
    }

    @Test
    void testInsertEmployee() {
        Employee emp = new Employee(200, "TestUser", "Developer", 40000, 2);
        assertTrue(dao.insertEmployee(emp));
    }

    @Test
    void testGetEmployeesByDept() {
        List<Employee> itEmployees = dao.getEmployeesByDept("IT");
        assertNotNull(itEmployees);
        assertTrue(itEmployees.size() > 0);
    }

    @Test
    void testUpdateSalary() {
        assertTrue(dao.updateSalary(101, 90000));
    }

    @Test
    void testDeleteEmployee() {
        assertTrue(dao.deleteEmployee(200));
    }
}
