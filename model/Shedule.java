package model;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import Pay.PaymentMethod;

public class Shedule {
    private String idReser;
    private LocalDateTime dateReser;
    private LocalDateTime dateTravel;
    private double cosTotal;
    private List<PackOfTravel> paquetes = new ArrayList<>();
    private Customer cliente;
    private PaymentMethod metodoPago; 


    public Shedule(String idReser, LocalDateTime dateReser, LocalDateTime dateTravel, double cosTotal) {
        this.idReser = idReser;
        this.dateReser = dateReser;
        this.dateTravel = dateTravel;
        this.cosTotal = cosTotal;
    }


    public String getIdReser() {
        return idReser;
    }


    public void setIdReser(String idReser) {
        this.idReser = idReser;
    }


    public LocalDateTime getDateReser() {
        return dateReser;
    }


    public void setDateReser(LocalDateTime dateReser) {
        this.dateReser = dateReser;
    }


    public LocalDateTime getDateTravel() {
        return dateTravel;
    }


    public void setDateTravel(LocalDateTime dateTravel) {
        this.dateTravel = dateTravel;
    }


    public double getCosTotal() {
        return cosTotal;
    }


    public void setCosTotal(double cosTotal) {
        this.cosTotal = cosTotal;
    }

    // Métodos getter y setter para metodoPago
    public PaymentMethod getMetodoPago() {
        return metodoPago;
    }

    public void setMetodoPago(PaymentMethod metodoPago) {
        this.metodoPago = metodoPago;
    }

    // Métodos getter y setter para cliente
    public Customer getCliente() {
        return cliente;
    }

    public void setCliente(Customer cliente) {
        this.cliente = cliente;
    }

    //Metodos
    public void agregarPaquete(PackOfTravel paquete) {
        paquetes.add(paquete);
    }

    public double calcularCosto() {
        double total = 0;
        for (PackOfTravel paquete : paquetes) {
            total += paquete.getPriceBase();
        }
        this.cosTotal = total;
        return total;
    }

    public void mostrarReserva() {
        System.out.println("Reserva: " + idReser + ", Cliente: " + (cliente != null ? cliente.getName() : "N/A"));
        
        for (PackOfTravel paquete : paquetes) {
            System.out.println("Paquete: " + paquete.getDestination());
        }
        System.out.println("Costo total: " + cosTotal);
    }

}
