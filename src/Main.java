//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

        Producto p1 = new Producto("Laptop",  15000.0, 5);
        Producto p2 = new Producto("Mouse",     350.0, 0);
        Producto p3 = new Producto("Teclado",   800.0, 12);

        // Producto 1
        p1.mostrarInfo();
        System.out.println("Valor inventario: $" + p1.inventario());
        System.out.println("¿Hay stock? " + (p1.stock() ? "Sí" : "No"));
        System.out.println("--------->");
        System.out.println("Tienes 25% de descuento...");
        p1.descuento(25);
        p1.mostrarInfo();
        System.out.println("-------------------------------------");

        // Producto 2
        p2.mostrarInfo();
        System.out.println("¿Hay stock? " + (p2.stock() ? "Sí" : "No"));
        System.out.println("-------------------------------------");

        // Producto 3
        p3.mostrarInfo();
        System.out.println("Valor inventario: $" + p3.inventario());
        System.out.println("¿Hay stock? " + (p3.stock() ? "Sí" : "No"));

    }
}
