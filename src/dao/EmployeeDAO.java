package dao;

import model.Employee;

import java.util.List;

public interface EmployeeDAO {
    boolean addEmployee(Employee employee);
    List<Employee> getAllEmployees();
    boolean updateEmployee(int empid, String designation, String status);
    boolean deleteEmployee(int empid);
    Employee getEmployeeById(int empId);
    List<Employee> getEmployeesByDepartmentName(String deptName);
    boolean departmentExists(String departmentName);
}
