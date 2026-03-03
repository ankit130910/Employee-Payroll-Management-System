package dao;

import model.Employee;
import util.DBConnection;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class EmployeeDAOImpl implements EmployeeDAO{
    @Override
    public boolean addEmployee(Employee emp) {
//        Connection con = null;
//        PreparedStatement ps = null;
//        String sql = "INSERT INTO employee \" +\n" +
//                "             \"(emp_name, email, designation, dept_id, join_date, status) \" +\n" +
//                "             \"VALUES (?, ?, ?, ?, ?, ?)\";";
        String sql = "INSERT INTO employee " +
                "(emp_name, email, designation, dept_id, status) " +
                "VALUES (?, ?, ?, ?, ?)";

        try {
            Connection con = DBConnection.getConnection();
            PreparedStatement ps = con.prepareStatement(sql);

            ps.setString(1, emp.getEmpName());
            ps.setString(2, emp.getEmail());
            ps.setString(3, emp.getDesignation());
            ps.setInt(4, emp.getDeptid());
//            ps.setDate(5, emp.getJoinDate());
            ps.setString(5, emp.getStatus());

            int rows = ps.executeUpdate();
            return rows > 0;
        }catch (SQLException e){
            e.printStackTrace();
        }
//        finally {
//            try {
//                if (ps != null) ps.close();
//                if (con != null) con.close();
//            } catch (SQLException e) {
//                e.printStackTrace();
//            }
//        }
        return false;
    }

    @Override
    public List<Employee> getAllEmployees() {
        List<Employee> empList = new ArrayList<>();
        String sql = "SELECT emp_id, emp_name, email, designation, dept_id, status FROM employee";

        try{
            Connection con = DBConnection.getConnection();
            PreparedStatement ps = con.prepareStatement(sql);
            ResultSet rs = ps.executeQuery();

            while (rs.next()){
                Employee emp = new Employee();
                emp.setEmpid(rs.getInt("emp_id"));
                emp.setEmpName(rs.getString("emp_name"));
                emp.setEmail(rs.getString("email"));
                emp.setDesignation(rs.getString("designation"));
                emp.setDeptid(rs.getInt("dept_id"));
                emp.setStatus(rs.getString("status"));

                empList.add(emp);
            }
        }catch (Exception e){
            e.printStackTrace();
        }
        return empList;
    }

    @Override
    public boolean updateEmployee(int empid, String designation, String status) {
        String sql = "UPDATE employee SET designation = ?, status = ? WHERE emp_id = ?";

        try{
            Connection con = DBConnection.getConnection();
            PreparedStatement ps = con.prepareStatement(sql);

            ps.setString(1,designation);
            ps.setString(2,status);
            ps.setInt(3,empid);

            int rowsAffected = ps.executeUpdate();
            return rowsAffected > 0;
        }catch (Exception e){
            e.printStackTrace();
        }
        return false;
    }

    @Override
    public boolean deleteEmployee(int empid) {
        String sql = "DELETE FROM employee WHERE emp_id = ?";
        try{
            Connection con = DBConnection.getConnection();
            PreparedStatement ps = con.prepareStatement(sql);

            ps.setInt(1,empid);

            int rowsAffected = ps.executeUpdate();

            return rowsAffected > 0;
        }catch (Exception e){
            e.printStackTrace();
        }
        return false;
    }

    @Override
    public Employee getEmployeeById(int empId) {
        String sql = "SELECT * FROM employee WHERE emp_id = ?";

        try {
            Connection con = DBConnection.getConnection();
            PreparedStatement ps = con.prepareStatement(sql);

            ps.setInt(1, empId);
            ResultSet rs = ps.executeQuery();
            if (rs.next()){
                Employee emp = new Employee();

                emp.setEmpid(rs.getInt("emp_id"));
                emp.setEmpName(rs.getString("emp_name"));
                emp.setEmail(rs.getString("email"));
                emp.setDesignation(rs.getString("designation"));
                emp.setDeptid(rs.getInt("dept_id"));
                emp.setStatus(rs.getString("status"));

                return emp;
            }
        }catch (Exception e){
            e.printStackTrace();
        }
        return null;
    }

    @Override
    public List<Employee> getEmployeesByDepartmentName(String deptName) {
        List<Employee> list = new ArrayList<>();
        String sql = "SELECT e.emp_id, e.emp_name, d.dept_id, d.dept_name "
        +"FROM employee e "
        +"JOIN department d ON e.dept_id = d.dept_id "
        +"WHERE d.dept_name = ?";
        try {
            Connection con = DBConnection.getConnection();
            PreparedStatement ps = con.prepareStatement(sql);

            ps.setString(1,deptName);
            ResultSet rs = ps.executeQuery();

            while(rs.next()){
                Employee emp = new Employee();

                emp.setEmpid(rs.getInt("emp_id"));
                emp.setEmpName(rs.getString("emp_name"));
                emp.setDeptid(rs.getInt("dept_id"));
                emp.setDeptBame(rs.getString("dept_name"));

                list.add(emp);
            }
        }catch (Exception e){
            e.printStackTrace();
        }
        return list;
    }

    @Override
    public boolean departmentExists(String departmentName) {
        String sql = "SELECT COUNT(*) FROM department WHERE dept_name = ?";
        try {
            Connection con = DBConnection.getConnection();
            PreparedStatement ps = con.prepareStatement(sql);

            ps.setString(1,departmentName);
            ResultSet rs = ps.executeQuery();
            if (rs.next())
                return rs.getInt(1) > 0;
        }catch (Exception e){
            e.printStackTrace();
        }
        return false;
    }
}
