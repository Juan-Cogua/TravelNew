package Pay;

public abstract class PaymentMethod {
    private String idPay;
    private double amount;
    private String nameOwner;
    
    public PaymentMethod(String idPay, double amount, String nameOwner) {
        this.idPay = idPay;
        this.amount = amount;
        this.nameOwner = nameOwner;
    }

    public String getIdPay() {
        return idPay;
    }

    public void setIdPay(String idPay) {
        this.idPay = idPay;
    }

    public double getAmount() {
        return amount;
    }

    public void setAmount(double amount) {
        this.amount = amount;
    }

    public String getNameOwner() {
        return nameOwner;
    }

    public void setNameOwner(String nameOwner) {
        this.nameOwner = nameOwner;
    }
   
    public abstract boolean procesarPago();
    
    private PaymentMethod metodoPago;

    public PaymentMethod getMetodoPago() {
        return metodoPago;
    }

    public void setMetodoPago(PaymentMethod metodoPago) {
        this.metodoPago = metodoPago;
    }
}
