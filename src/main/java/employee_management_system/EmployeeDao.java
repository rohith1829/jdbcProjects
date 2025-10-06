package employee_management_system;

import java.util.List;

public interface EmployeeDao {
    List<Employee> getEmployeesByDept(String deptName);
    boolean insertEmployee(Employee emp);
    boolean updateSalary(int empId, double newSalary);
    boolean deleteEmployee(int empId);
}
