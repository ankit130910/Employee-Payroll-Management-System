package service;
import com.itextpdf.text.Document;

import com.itextpdf.text.Paragraph;
import com.itextpdf.text.pdf.PdfWriter;
import dao.EmployeeDAO;
import dao.EmployeeDAOImpl;
import dao.SalaryDAO;
import dao.SalaryDAOImpl;
import model.Employee;
import model.Salary;

import java.io.FileOutputStream;
import java.util.ArrayList;
import java.util.List;

public class SalaryServiceImpl implements SalaryService{
    private EmployeeDAO employeeDAO = new EmployeeDAOImpl();
    private SalaryDAO salaryDAO = new SalaryDAOImpl();
    @Override
    public boolean addSalary(Salary salary) {
        if(salary.getBasicSalary() <= 0){
            System.out.println("Salary cannot be negative");
            return false;
        }
        if (salary.getBonus() > salary.getBasicSalary() * 0.2){
            System.out.println("Bonus cannot exceed 20% of basic salary.");
            return false;
        }
        if (salary.getDeductions() >= salary.getBasicSalary()){
            System.out.println("Deductions cannot exceed basic salary");
            return false;
        }
        Employee employee = employeeDAO.getEmployeeById(salary.getEmpId());
        if (employee == null){
            System.out.println("Employee does not exist");
            return false;
        }
        double netSalary = salary.getBasicSalary() + salary.getBonus() - salary.getDeductions();
        salary.setNetSalary(netSalary);

        return salaryDAO.addSalary(salary);
    }

    @Override
    public List<Salary> viewAllSalaries() {
        return salaryDAO.viewAllSalaries();
    }

    @Override
    public List<Salary> getSalaryByEmployeeId(int empId) {
        Employee employee = employeeDAO.getEmployeeById(empId);
        if (employee == null){
            System.out.println("Employee does not exist");
            return new ArrayList<>();
        }
        return salaryDAO.getSalaryByEmployeeId(empId);
    }

    @Override
    public void generatePayslip(int empId) {
        Employee employee = employeeDAO.getEmployeeById(empId);
        if (employee == null){
            System.out.println("Employee not Found");
            return;
        }
        List<Salary> salaries = salaryDAO.getSalaryByEmployeeId(empId);
        if (salaries.isEmpty()){
            System.out.println("Salary Record not Found");
            return;
        }

        Salary salary = salaries.get(salaries.size() - 1);
        System.out.println("=================================");
        System.out.println("            PAYSLIP              ");
        System.out.println("=================================");
        System.out.println("Employee ID   : " + employee.getEmpid());
        System.out.println("Name          : " + employee.getEmpName());
        System.out.println("Designation   : " + employee.getDesignation());
        System.out.println("---------------------------------");
        System.out.println("Basic Salary  : " + salary.getBasicSalary());
        System.out.println("Bonus         : " + salary.getBonus());
        System.out.println("Deductions    : " + salary.getDeductions());
        System.out.println("---------------------------------");
        System.out.println("Net Salary    : " + salary.getNetSalary());
        System.out.println("Pay Date      : " + salary.getPayDate());
        System.out.println("=================================");
    }


    @Override
    public void exportPayslipToPDF(int empId) {
        try {
            Employee employee = employeeDAO.getEmployeeById(empId);
            if (employee == null){
                System.out.println("Employee not Found");
                return;
            }
            List<Salary> salaries = salaryDAO.getSalaryByEmployeeId(empId);
            if (salaries.isEmpty()){
                System.out.println("No salary record found");
                return;
            }
            Salary salary = salaries.get(salaries.size() - 1);
            String fileName = "Payslip_Emp_" + empId + ".pdf";

            Document document = new Document();
            PdfWriter.getInstance(document, new FileOutputStream(fileName));
            document.open();

            document.add(new Paragraph("======================= PAYSLIP ======================="));
            document.add(new Paragraph("Emloyee Id :  " + employee.getEmpid()));
            document.add(new Paragraph("Name :  " + employee.getEmpName()));
            document.add(new Paragraph("Designation :  " + employee.getDesignation()));

            document.add(new Paragraph("------------------------------------------------------"));

            document.add(new Paragraph("Basic Salary: " + salary.getBasicSalary()));
            document.add(new Paragraph("Bonus: " + salary.getBonus()));
            document.add(new Paragraph("Deductions: " + salary.getDeductions()));
            document.add(new Paragraph("Net Salary: " + salary.getNetSalary()));
            document.add(new Paragraph("Pay Date: " + salary.getPayDate()));

            document.close();

            System.out.println("PDF generated succesfully");

        }catch (Exception e){
            e.printStackTrace();
        }
    }
}
