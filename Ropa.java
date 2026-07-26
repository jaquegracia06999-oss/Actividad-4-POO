public class Ropa extends Producto {

    public Ropa(String nombre, double precio) {
        super(nombre, precio);
    }

    @Override
    public void mostrarInformacion() {
        System.out.println("Ropa: " + nombre +" - $" + precio);
    }
}