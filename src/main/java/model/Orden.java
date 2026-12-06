package model;

import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.ArrayList;
import java.util.List;

public class Orden {

    @JsonProperty("id")
    String idPedido;

    @JsonProperty("articles")
    List<Article> listaProductos = new ArrayList<>();

    public Orden() {
        this.idPedido = "";
        this.listaProductos = new ArrayList<>();
    }

    public Orden(String idPedido, List<Article> listaProductos) {
        this.idPedido = idPedido;
        this.listaProductos = listaProductos;
    }


    public String getidPedido() {
        return idPedido;
    }

    public void setidPedido(String idPedido) {
        this.idPedido = idPedido;
    }

    public List<Article> getListaProductos() {
        return listaProductos;
    }
    public java.util.List<Article> getArticulos() {
        return this.listaProductos;
    }

    public void setListaProductos(List<Article> listaProductos) {
        this.listaProductos = listaProductos;
    }

    public double getGrossTotal() {
        if (listaProductos == null || listaProductos.isEmpty()) {
            return 0.0;
        }
        double total = 0.0;
        for (Article article : listaProductos) {
            total += article.getGrossAmount();
        }
        return total;
    }

    public double getDiscountedTotal(double rate) {
        double gross = getGrossTotal();
        return gross - (gross * (rate / 100.0));
    }

    public void setArticulos(java.util.List<Article> articulos) {
        this.listaProductos = articulos;
    }


    @Override
    public String toString() {
        return "Orden:" + idPedido
                + "listaProductos = " + listaProductos + "grossTotal = " + getGrossTotal();
    }
}

