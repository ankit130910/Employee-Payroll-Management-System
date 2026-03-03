package dao;

import model.Salary;

import java.util.List;

public interface SalaryDAO {
    boolean addSalary(Salary salary);

    List<Salary> viewAllSalaries();
    List<Salary> getSalaryByEmployeeId(int empid);
}
