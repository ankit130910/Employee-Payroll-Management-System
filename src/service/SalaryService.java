package service;

import model.Salary;

import java.util.List;

public interface SalaryService {
    boolean addSalary(Salary salary);
    List<Salary> viewAllSalaries();
    List<Salary> getSalaryByEmployeeId(int empId);
    void generatePayslip(int empId);
    void exportPayslipToPDF(int empId);
}
