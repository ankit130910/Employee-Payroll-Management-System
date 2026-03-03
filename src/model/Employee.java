package model;

import java.sql.Date;

public class Employee {
    private int empid;

    private String empName;
    private String email;
    private String designation;
    private int deptid;
    private Date joinDate;
    private String status;
    private String deptName;


    public String getDeptName() {
        return deptName;
    }

    public void setDeptBame(String deptName) {
        this.deptName = deptName;
    }


    public int getEmpid() {
        return empid;
    }

    public void setEmpid(int empid) {
        this.empid = empid;
    }

    public String getEmpName() {
        return empName;
    }

    public void setEmpName(String empName) {
        this.empName = empName;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getDesignation() {
        return designation;
    }

    public void setDesignation(String designation) {
        this.designation = designation;
    }

    public int getDeptid() {
        return deptid;
    }

    public void setDeptid(int deptid) {
        this.deptid = deptid;
    }

//    public Date getJoinDate() {
//        return joinDate;
//    }

//    public void setJoinDate(Date joinDate) {
//        this.joinDate = joinDate;
//    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

}
