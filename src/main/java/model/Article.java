package model;
import com.fasterxml.jackson.annotation.JsonProperty;
import org.example.Calculator;

    public class Article{

        @JsonProperty("name")
        private String nombre;

        @JsonProperty("quantity")
        private int cantidad;

        @JsonProperty("unitPrice")
        private double precio;

        @JsonProperty("discount")
        private double descuento;

        public Article() {
            this.nombre = "";
            this.cantidad = 0;
            this.precio = 0.0;
            this.descuento = 0.0;
        }

        public Article(String nombre, int cantidad, double precio, double descuento) {
            this.nombre = nombre;
            this.cantidad = cantidad;
            this.precio = precio;
            this.descuento = descuento;
        }

        public String getNombre() {
            return nombre;
        }

        public void setNombre(String nombre) {
            this.nombre = nombre;
        }

        public int getCantidad() {

            return cantidad;
        }

        public void setCantidad(int cantidad) {

            this.cantidad = cantidad;
        }

        public double getPrecio() {
            return precio;
        }

        public void setPrecio(double precio) {
            this.precio = precio;
        }

        public double getDescuento() {
            return descuento;
        }

        public void setDescuento(double descuento) {
            this.descuento = descuento;
        }

        public double getGrossAmount() {
            Calculator calculator = new Calculator();
            return calculator.multiply(this.cantidad, (int) this.precio);
        }

        public double getDiscountedAmount() {
            Calculator calculator = new Calculator();
            return calculator.discount(getGrossAmount(), this.descuento);
        }

        @Override
        public String toString() {
            return "Article: " + nombre + "\n"+ " Cantidad: " +
                    cantidad +"\n" + " Precio: " + precio + " €" + "\n" + "GrossAmount: " +
                    getGrossAmount() + "€" + "\n";
        }
    }
