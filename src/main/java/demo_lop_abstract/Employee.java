package demo_lop_abstract;

import java.util.Date;
import java.util.Scanner;

public class Employee extends Person {
    private String empId;
    private String company;
    private String department;
    private String position;
    private double basicSalary;
    private double salaryRate;
    private double bonus;

    public Employee() {
    }

    public Employee(String fullName, Boolean gender, Date birthday, String address, String empId, String company, String department, String position, double basicSalary, double salaryRate, double bonus) {
        super(fullName, gender, birthday, address);
        this.empId = empId;
        this.company = company;
        this.department = department;
        this.position = position;
        this.basicSalary = basicSalary;
        this.salaryRate = salaryRate;
        this.bonus = bonus;
    }

    public String getEmpId() {
        return empId;
    }

    public void setEmpId(String empId) {
        this.empId = empId;
    }

    public String getCompany() {
        return company;
    }

    public void setCompany(String company) {
        this.company = company;
    }

    public String getDepartment() {
        return department;
    }

    public void setDepartment(String department) {
        this.department = department;
    }

    public String getPosition() {
        return position;
    }

    public void setPosition(String position) {
        this.position = position;
    }

    public double getBasicSalary() {
        return basicSalary;
    }

    public void setBasicSalary(double basicSalary) {
        this.basicSalary = basicSalary;
    }

    public double getSalaryRate() {
        return salaryRate;
    }

    public void setSalaryRate(double salaryRate) {
        this.salaryRate = salaryRate;
    }

    public double getBonus() {
        return bonus;
    }

    public void setBonus(double bonus) {
        this.bonus = bonus;
    }

    @Override
    public double calSalary() {
        return basicSalary * salaryRate + bonus;
    }

    @Override
    public double calScholarShip() {
        return 0;
    }

    @Override
    public void input() {
        Scanner sc = new Scanner(System.in);
        System.out.println("Nhập mã nhân viên: ");
        empId = sc.nextLine();
        super.input();
        System.out.println("Nhập vào tên công ty: ");
        company = sc.nextLine();
        System.out.println("Nhập vào phòng ban: ");
        department = sc.nextLine();
        System.out.println("Nhập vào vị trí công việc: ");
        position = sc.nextLine();
        System.out.println("Nhập vào lương cơ bản: ");
        basicSalary = sc.nextDouble();
        System.out.println("Nhập vào hệ số lương: ");
        salaryRate = sc.nextDouble();
        System.out.println("Nhập vào thưởng: ");
        bonus = sc.nextDouble();
    }

    @Override
    public void display() {
        System.out.println("--------------------");
        System.out.println("Mã nhân viên: "+empId);
        super.display();
        System.out.println("Công ty: "+company);
        System.out.println("Phòng ban: "+department);
        System.out.println("Vị trí: "+position);
        System.out.println("Lương cơ bản: "+basicSalary);
        System.out.println("Hệ số lương: "+salaryRate);
        System.out.println("Thưởng: "+bonus);
        System.out.println("Tổng lương: "+calSalary());
    }
}
