package Pay;

public class CreditCard extends PaymentMethod {
    private int numberCard;
    private byte CVV;

    public CreditCard(String idPay, double amount, String nameOwner, int numberCard, byte CVV) {
        super(idPay, amount, nameOwner);
        this.numberCard = numberCard;
        this.CVV = CVV;
    }
    //Metodos
    @Override
    public boolean procesarPago() {
        System.out.println("Procesando pago con tarjeta de crédito...");
        return true;
    }


}
