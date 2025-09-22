package model;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.List;
import java.util.ArrayList;

public class PackOfTravel {
    private String idPack;
    private String destination;
    private double priceBase;
    private int quantityAvailable;

    private static List<PackOfTravel> paquetes = new ArrayList<>();

    public PackOfTravel(String idPack, String destination, double priceBase, int quantityAvailable) {
        this.idPack = idPack;
        this.destination = destination;
        this.priceBase = priceBase;
        this.quantityAvailable = quantityAvailable;
    }

    public String getIdPack() {
        return idPack;
    }

    public void setIdPack(String idPack) {
        this.idPack = idPack;
    }

    public String getDestination() {
        return destination;
    }

    public void setDestination(String destination) {
        this.destination = destination;
    }

    public double getPriceBase() {
        return priceBase;
    }

    public void setPriceBase(double priceBase) {
        this.priceBase = priceBase;
    }

    public int getQuantityAvailable() {
        return quantityAvailable;
    }

    public void setQuantityAvailable(int quantityAvailable) {
        this.quantityAvailable = quantityAvailable;
    }
    //Metodos
    public void descontarDisponibilidad(int cantidad) {
        if (quantityAvailable >= cantidad) {
            quantityAvailable -= cantidad;
        }
    }

    public void mostrarPaquete() {
        System.out.println("Paquete: " + idPack + ", Destino: " + destination + ", Precio: " + priceBase + ", Disponibles: " + quantityAvailable);
    }

    public static List<PackOfTravel> getPaquetes() {
        return paquetes;
    }

    public static void añadir(PackOfTravel p) {
        paquetes.add(p);
    }

    public static PackOfTravel fromArchivo(String linea) {
       
        if (linea.startsWith("idPaquete")) return null;
        String[] partes = linea.split(",");
        if (partes.length == 4) {
            String id = partes[0];
            String destino = partes[1];
            double precio = Double.parseDouble(partes[2]);
            int cantidad = Integer.parseInt(partes[3]);
            return new PackOfTravel(id, destino, precio, cantidad);
        }
        return null;
    }

    public static void cargarPackOfTravel(String ruta) {
        getPaquetes().clear();
        try (BufferedReader br = new BufferedReader(new FileReader(ruta))) {
            String linea;
            while ((linea = br.readLine()) != null) {
                PackOfTravel p = fromArchivo(linea);
                if (p != null) {
                    añadir(p);
                }
            }
        } catch (IOException e) {
            
        }
    }

}
