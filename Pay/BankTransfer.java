package Pay;

public class BankTransfer extends PaymentMethod{
    private int numberAccount;
    private byte codeBank;
   
    public BankTransfer(String idPay, double amount, String nameOwner, int numberAccount, byte codeBank) {
        super(idPay, amount, nameOwner);
        this.numberAccount = numberAccount;
        this.codeBank = codeBank;
    }
    

//Metodos
    @Override
    public boolean procesarPago() {

        System.out.println("Procesando pago por transferencia bancaria...");
        return true;
    }

}
