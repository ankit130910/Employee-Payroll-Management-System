package service;

import dao.EmployeeDAO;
import dao.EmployeeDAOImpl;
import model.Employee;

import java.util.ArrayList;
import java.util.List;

public class EmployeeServiceImpl implements EmployeeService{
    private EmployeeDAO employeeDAO = new EmployeeDAOImpl();

    @Override
    public boolean addEmployee(Employee emp) {
        // Name validation
        if (emp.getEmpName() == null || emp.getEmpName().trim().isEmpty()) {
            System.out.println("Employee name cannot be empty.");
            return false;
        }

        // Email validation (basic)
        if (emp.getEmail() == null || !emp.getEmail().contains("@gmail.com")) {
            System.out.println("Invalid email format.");
            return false;
        }
        // Status Validation
        if (emp.getStatus() == null || emp.getStatus().trim().isEmpty()){
            System.out.println("Status cannot be empty");
            return false;
        }
        return employeeDAO.addEmployee(emp);
    }

    @Override
    public List<Employee> getAllEmployees() {
        return employeeDAO.getAllEmployees();
    }

    @Override
    public boolean updateEmployee(int empid, String designation, String status) {
        return employeeDAO.updateEmployee(empid, designation, status);
    }

    @Override
    public boolean deleteEmployee(int empid) {
        return employeeDAO.deleteEmployee(empid);
    }

    @Override
    public Employee getEmployeeById(int empId) {
        return employeeDAO.getEmployeeById(empId);
    }

    public List<Employee> searchByDepartmentName(String deptName) {
        if (deptName == null || deptName.trim().isEmpty()) {
            System.out.println("Department name cannot be empty");
            return new ArrayList<>();
//            throw new IllegalArgumentException("Department name cannot be empty");
        }
        if (!employeeDAO.departmentExists(deptName)){
            System.out.println("Department does not exist");
            return new ArrayList<>();
        }
        List<Employee> employees = employeeDAO.getEmployeesByDepartmentName(deptName);
        if (employees.isEmpty()){
            System.out.println("Noemployees found in this department");
            return new ArrayList<>();
        }
        return employees;
    }

}
