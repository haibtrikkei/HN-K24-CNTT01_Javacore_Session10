package demo_anonymous_class;

import java.util.Date;

public class Tao_Anonymous_Class {
    public static void main(String[] args) {
        Person p;

        p = new Person() {

            @Override
            public double calSalary() {
                return 20000000;
            }

            @Override
            public double calScholarShip() {
                return 0;
            }
        };

        p.setFullName("Hùng Cường");
        p.setGender(true);
        p.setBirthday(new Date());
        p.setAddress("Hà Nội");
        p.display();
        System.out.println("Lương: "+p.calSalary());
    }
}
