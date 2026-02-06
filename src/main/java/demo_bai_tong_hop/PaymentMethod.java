package demo_bai_tong_hop;

public abstract class PaymentMethod {
    protected String accountName;
    protected String paymentId;

    public PaymentMethod() {
    }

    public PaymentMethod(String accountName, String paymentId) {
        this.accountName = accountName;
        this.paymentId = paymentId;
    }

    public abstract void validate();
}
