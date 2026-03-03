package main;

import model.Employee;
import model.Salary;
import model.User;
import service.*;

import java.sql.Date;
import java.util.List;
import java.util.Scanner;

public class MainApp {
     static EmployeeService service = new EmployeeServiceImpl();
     static void addEmployee(){
         Scanner sc = new Scanner(System.in);
         System.out.println("name");
        String name = sc.next();
        System.out.println("email");
        String email = sc.next();
        System.out.println("designation");
        String designation = sc.next();
        System.out.println("deptid");
        int deptid = sc.nextInt();
        System.out.println("status");
        String status = sc.next();

        Employee emp = new Employee();
        emp.setEmpName(name);
        emp.setEmail(email);
        emp.setDesignation(designation);
        emp.setDeptid(deptid);
        emp.setStatus(status);

         boolean result = service.addEmployee(emp);

        if (result)
            System.out.println("Added Succesfully");
        else
            System.out.println("Failed");
    }

     static void getAllemployees() {
        List<Employee> employees = service.getAllEmployees();

        if (employees.isEmpty()) {
            System.out.println("No Employees Found");
        } else {
            for (Employee emp : employees) {
                System.out.println(
                        emp.getEmpid() + " | " +
                                emp.getEmpName() + " | " +
                                emp.getEmail() + " | " +
                                emp.getDesignation() + " | " +
                                emp.getDeptid() + " | " +
                                emp.getStatus()
                );
            }
        }
    }

     static void updateEmployee(){
         Scanner sc = new Scanner(System.in);

        System.out.println("Enter employee ID to update");
        int empid = sc.nextInt();
        sc.nextLine();
        System.out.println("Enter new Designation");
        String designation = sc.nextLine();
        System.out.println("Enter new Status");
        String status = sc.nextLine();

        boolean update = service.updateEmployee(empid,designation,status);
        if(update)
            System.out.println("Succesfully Updated");
        else
            System.out.println("Update failed");
    }

     static void deleteEmployee(){
         Scanner sc = new Scanner(System.in);
        System.out.println("Enter empid of the employee whose data is to be deleted");
        int empid = sc.nextInt();

        boolean delete = service.deleteEmployee(empid);
        if(delete)
            System.out.println("Deleted Succesfully");
        else
            System.out.println("Deletion Failed");
    }



//    Salary wale Methods

    static SalaryService salaryService = new SalaryServiceImpl();
    static void addSalary(){

         Scanner sc = new Scanner(System.in);
         System.out.println("Enter employee id:");
         int empId = sc.nextInt();
         System.out.println("Enter Basic Salary:");
         double basic = sc.nextDouble();
         System.out.println("Enter Bonus:");
         double bonus = sc.nextDouble();
         System.out.println("Enter Deductions:");
         double deduction = sc.nextDouble();

         Date payDate = new Date(System.currentTimeMillis());

        Salary salary = new Salary(empId, basic, bonus, deduction, payDate);
        if (salaryService.addSalary(salary))
            System.out.println("Salary Added Succesfully");
        else
            System.out.println("Salary Addition Failed");
    }

    static void viewAllSalaries(){
         List<Salary> salaryList = salaryService.viewAllSalaries();

         for (Salary s: salaryList){
             System.out.println("Salary ID: " + s.getSalaryId());
             System.out.println("Employee ID: " + s.getEmpId());
             System.out.println("Basic: " + s.getBasicSalary());
             System.out.println("Bonus: " + s.getBonus());
             System.out.println("Deductions: " + s.getDeductions());
             System.out.println("Net Salary: " + s.getNetSalary());
             System.out.println("Pay Date: " + s.getPayDate());
             System.out.println("----------------------------");
         }
    }

    static void salaryOfEmployeeId(){
         Scanner sc = new Scanner(System.in);

         System.out.println("Enter Employee ID:");
         int emp_id = sc.nextInt();

         List<Salary> salaryList = salaryService.getSalaryByEmployeeId(emp_id);
         for(Salary s : salaryList){
             System.out.println("Salary ID: " + s.getSalaryId());
             System.out.println("Employee ID: " + s.getEmpId());
             System.out.println("Net Salary: " + s.getNetSalary());
             System.out.println("Pay Date: " + s.getPayDate());
             System.out.println("----------------------------");
         }
    }

    static void generatePayslip(){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter Employee ID:");
        int empId = sc.nextInt();

        salaryService.generatePayslip(empId);
    }

    static void exportPayslipToPDF(){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter Employee ID:");
        int empId = sc.nextInt();
        salaryService.exportPayslipToPDF(empId);
    }
    static void searchEmployeeByID(){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter Employee ID:");
        int empId = sc.nextInt();
        Employee employee = service.getEmployeeById(empId);
        System.out.println("Employee ID : " + employee.getEmpid());
        System.out.println("Employee Name : " + employee.getEmpName());
        System.out.println("Email : " + employee.getEmail());
        System.out.println("Designation : " + employee.getDesignation());
        System.out.println("Department ID : " + employee.getDeptid());
        System.out.println("Employee Status : " + employee.getStatus());
    }
    static void getAllEmployeesInDepartment(){
        Scanner sc = new Scanner(System.in);
        System.out.println("Available Departments:");
        System.out.println("1 - HR");
        System.out.println("2 - IT");
        System.out.println("3 - Finance");
        System.out.println("4 - Admin");
        System.out.println("Enter Department Name:");
        String  dept_name = sc.nextLine();
        List<Employee> list = service.searchByDepartmentName(dept_name.trim());
        for(Employee e : list){
            System.out.println(e.getEmpid());
            System.out.println(e.getEmpName());
            System.out.println(e.getDeptid());
            System.out.println(e.getDeptName());
        }
    }

    private static boolean login(){
        Scanner sc = new Scanner(System.in);
        UserService userService = new UserServiceImpl();
        System.out.println("\n===== LOGIN =====");

        System.out.print("Username: ");
        String username = sc.nextLine();

        System.out.print("Password: ");
        String password = sc.nextLine();

        User user = userService.login(username, password);
        if (user != null) {
            System.out.println("Login Successful! Welcome " + user.getUsername());
            return true;
        } else {
            System.out.println("Invalid credentials. Try again.");
        }
        return false;
    }

    private static void mainMenu(){
        Scanner sc = new Scanner(System.in);
        System.out.println("\n===== Main Menu =====");

        System.out.println("Enter :  \n " +
                "1  ---------->  To add employee \n " +
                "2  ---------->  To display list of employees \n " +
                "3  ---------->  To update employee\n " +
                "4  ---------->  To Delete Employee \n " +
                "5  ---------->  To add Salary \n " +
                "6  ---------->  To get All Salaries \n " +
                "7  ---------->  To view salary of Employee Id \n " +
                "8  ---------->  To Generate Payslip \n " +
                "9  ---------->  To generate pdf \n " +
                "10 ---------->  To search Employee By ID \n " +
                "11 ---------->  To seach employee by Department Name") ;
        int n = sc.nextInt();
        if (n == 1)
            addEmployee();
        else if (n == 2) {
            getAllemployees();
        } else if (n == 3) {
            updateEmployee();
        } else if (n == 4) {
            deleteEmployee();
        } else if (n == 5) {
            addSalary();
        } else if (n == 6) {
            viewAllSalaries();
        } else if (n == 7) {
            salaryOfEmployeeId();
        } else if (n == 8) {
            generatePayslip();
        } else if (n == 9) {
            exportPayslipToPDF();
        } else if (n == 10) {
            searchEmployeeByID();
        } else if (n == 11) {
            getAllEmployeesInDepartment();
        } else
            System.out.println("Wrong input");
    }
    private static void Register(){
        UserService userService = new UserServiceImpl();
        Scanner sc = new Scanner(System.in);
        System.out.println("\n===== Register Now =====");


        System.out.print("Enter Username: ");
        String username = sc.nextLine();

        System.out.print("Enter Password: ");
        String password = sc.nextLine();

        System.out.print("Enter Role (ADMIN/USER): ");
        String role = sc.nextLine();

        userService.createUser(username, password, role);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("\n===== HOME =====");
        System.out.println("1. Register");              //Create User
        System.out.println("2. Login");

        int choice = sc.nextInt();
        if (choice == 1){
            Register();
        } else if (choice == 2) {
            if (login())
                mainMenu();
        }else
            System.out.println("Wrong choice");




    }
}
