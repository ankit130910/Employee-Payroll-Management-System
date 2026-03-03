package service;

import model.Employee;

import java.util.List;

public interface EmployeeService {
    boolean addEmployee(Employee employee);
    List<Employee> getAllEmployees();
    boolean updateEmployee(int empid, String designation, String status);
    boolean deleteEmployee(int empid);
    Employee getEmployeeById(int empId);
    List<Employee> searchByDepartmentName(String deptName);
}
