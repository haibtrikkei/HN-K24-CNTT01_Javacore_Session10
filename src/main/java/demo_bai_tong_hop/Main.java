package demo_bai_tong_hop;

public class Main {
    public static void main(String[] args) {
        CreditCard cc = new CreditCard("NGUYEN VAN CUONG","TT01","9121352353532532","DGQTRQ",20000000);
        EWallet eWallet = new EWallet("NGUYEN VAN CUONG","EW01","0912314145",25000000);

        Payable pay = new Payable() {
            @Override
            public void pay(double amount) {
                if(amount >= 10000000){
                    System.out.println("Thanh toán thành công!");
                    System.out.println("Bạn nhận được 1000 điểm thưởng!");
                }else if(amount>=5000000){
                    System.out.println("Thanh toán thành công!");
                    System.out.println("Bạn nhận được 500 điểm thưởng!");
                }else{
                    System.out.println("Thanh toán thành công!");
                }
            }
        };
        System.out.println("Thanh toán hàng mua bằng thẻ tín dụng: ");
        cc.pay(7000000);
        pay.pay(7000000);

        System.out.println("\nThanh toán thẻ tín dụng bằng ví điện tử: ");
        eWallet.pay(7000000);
        pay.pay(7000000);
    }
}
