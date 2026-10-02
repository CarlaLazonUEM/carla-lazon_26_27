package model;

import java.util.ArrayList;

public class Orden {
    String idPedido;
    ArrayList<String> listaProductos = new ArrayList<>();

    public Orden() {
        this.idPedido = "P-001";
        listaProductos.add("Pan");
        listaProductos.add("Carne");
        listaProductos.add("Bacon");
        listaProductos.add("Gaseosa");
    }

    public Orden(String idPedido, ArrayList<String> listaProductos) {
        this.idPedido = idPedido;
        this.listaProductos = listaProductos;
    }

    public String getidPedido() {
        return idPedido;
    }

    public void setidPedido(String idPedido) {
        this.idPedido = idPedido;
    }

    public ArrayList<String> getListaProductos() {
        return listaProductos;
    }

    public void setListaProductos(ArrayList<String> listaProductos) {
        this.listaProductos = listaProductos;
    }

    public double getGrossTotal() {
        if (listaProductos == null) {
            return 0.0;
        }
        double precioPorArticulo = 2.50; //Todos los artículos valen lo mismo
        return listaProductos.size() * precioPorArticulo;
    }

    // Para añadir el descuento(%)
    public double getDiscountedTotal(double porcentajeDescuento) {
        return getGrossTotal() * (1 - porcentajeDescuento / 100.0);
    }

    @Override
    public String toString() {
        return "Orden:" + "idPedido='" + idPedido + "\n"
                + "listaProductos = " + listaProductos + ", grossTotal = " + getGrossTotal();
    }
}
