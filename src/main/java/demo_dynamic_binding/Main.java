package demo_dynamic_binding;

public class Main {
    public static void main(String[] args) {
        SuperClass s;

        s = new SuperClass();
        s.show();

        if(s instanceof SuperClass){
            System.out.println("S là đối tượng của lớp cha");
        }

        s = new SubClass();
        s.show();
        if(s instanceof SubClass){
            System.out.println("S là đối tượng của lớp con");
        }
    }
}

// In ra kết quả gì?
// -> Đối tượng được thể hiện qua lớp nào sẽ gọi phương thức ở lớp đó
// trước, nếu không có thì sẽ tìm ở lớp cha