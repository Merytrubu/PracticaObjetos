public class Producto {

    //Atributos
    String nombre;
    double precio;
    int stock;


    //Constructor
    Producto(String nombre, double precio, int stock) {
        this.nombre = nombre;
        this.precio = precio;
        this.stock = stock;
    }

    //Metodos
    void mostrarInfo() {
        System.out.println("Producto: " + nombre);
        System.out.println("Precio:$ " + precio);
        System.out.println("Stock:    " + stock);
    }

    double inventario() {
        return precio * stock;
    }

    void descuento(double porcentaje) {
        precio = precio - (precio * porcentaje / 100);
    }

    boolean stock() {
        return stock > 0;
    }
}