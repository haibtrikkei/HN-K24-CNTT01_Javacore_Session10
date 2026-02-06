package demo_anonymous_class;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Scanner;

public abstract class Person {
    private String fullName;
    private Boolean gender;
    private Date birthday;
    private String address;

    public Person() {
    }

    public Person(String fullName, Boolean gender, Date birthday, String address) {
        this.fullName = fullName;
        this.gender = gender;
        this.birthday = birthday;
        this.address = address;
    }

    public String getFullName() {
        return fullName;
    }

    public void setFullName(String fullName) {
        this.fullName = fullName;
    }

    public Boolean getGender() {
        return gender;
    }

    public void setGender(Boolean gender) {
        this.gender = gender;
    }

    public Date getBirthday() {
        return birthday;
    }

    public void setBirthday(Date birthday) {
        this.birthday = birthday;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public void input(){
        Scanner sc = new Scanner(System.in);
        System.out.println("Nhập họ tên: ");
        fullName = sc.nextLine();
        System.out.println("Nhập giới tính: ");
        gender = Boolean.parseBoolean(sc.nextLine());
        System.out.println("Nhập ngày sinh: ");
        SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy");
        try {
            birthday = sdf.parse(sc.nextLine());
        } catch (ParseException e) {
            throw new RuntimeException(e);
        }
        System.out.println("Nhập quê quán: ");
        address = sc.nextLine();
    }

    public void display(){
        System.out.println("Họ tên: " + fullName);
        System.out.println("Giới tính: " + (gender?"Nam":"Nữ"));
        SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy");
        System.out.println("Ngày sinh: " + sdf.format(birthday));
        System.out.println("Quê quán: " + address);
    }

    public abstract double calSalary();
    public abstract double calScholarShip();
}
