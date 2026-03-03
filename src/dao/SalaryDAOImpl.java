package dao;

import model.Salary;
import util.DBConnection;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

public class SalaryDAOImpl implements  SalaryDAO{
    @Override
    public boolean addSalary(Salary salary) {
        String sql = "INSERT INTO salary (emp_id, basic_salary, bonus, deductions, net_salary, pay_date) VALUES" +
                "(?,?,?,?,?,?) ";
        try {
            Connection con = DBConnection.getConnection();
            PreparedStatement ps = con.prepareStatement(sql);

            ps.setInt(1, salary.getEmpId());
            ps.setDouble(2, salary.getBasicSalary());
            ps.setDouble(3, salary.getBonus());
            ps.setDouble(4, salary.getDeductions());
            ps.setDouble(5, salary.getNetSalary());
            ps.setDate(6, salary.getPayDate());

            int rows = ps.executeUpdate();
            return rows > 0;
        }catch (Exception e){
            e.printStackTrace();
        }
        return false;
    }

    @Override
    public List<Salary> viewAllSalaries() {
        List<Salary> salaryList = new ArrayList<>();
        String sql = "SELECT * FROM salary";
        try {
            Connection con = DBConnection.getConnection();
            PreparedStatement ps = con.prepareStatement(sql);
            ResultSet rs = ps.executeQuery();

            while (rs.next()){
                Salary salary = new Salary();

                salary.setSalaryId(rs.getInt("salary_id"));
                salary.setEmpId(rs.getInt("emp_id"));
                salary.setBasicSalary(rs.getDouble("basic_salary"));
                salary.setBonus(rs.getDouble("bonus"));
                salary.setDeductions(rs.getDouble("deductions"));
                salary.setNetSalary(rs.getDouble("net_salary"));
                salary.setPayDate(rs.getDate("pay_date"));

                salaryList.add(salary);
            }
        }catch (Exception e){
            e.printStackTrace();
        }
        return salaryList;
    }

    @Override
    public List<Salary> getSalaryByEmployeeId(int empId) {
        List<Salary> salaryList = new ArrayList<>();
        String sql = "SELECT * FROM salary WHERE emp_id = ?";

        try {
            Connection con = DBConnection.getConnection();
            PreparedStatement ps = con.prepareStatement(sql);

            ps.setInt(1, empId);
            ResultSet rs = ps.executeQuery();

            while (rs.next()){
                Salary salary = new Salary();
                salary.setSalaryId(rs.getInt("salary_id"));
                salary.setEmpId(rs.getInt("emp_id"));
                salary.setBasicSalary(rs.getDouble("basic_salary"));
                salary.setBonus(rs.getDouble("bonus"));
                salary.setDeductions(rs.getDouble("deductions"));
                salary.setNetSalary(rs.getDouble("net_salary"));
                salary.setPayDate(rs.getDate("pay_date"));

                salaryList.add(salary);
            }
        }catch (Exception e){
            e.printStackTrace();
        }

        return salaryList;
    }
}
