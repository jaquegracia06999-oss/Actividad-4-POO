public class Electrónico extends Producto {

    public Electrónico(String nombre, double precio){
        super(nombre, precio);
    }

    @Override
    public void mostrarInformacion() {
        System.out.println("Electrónico: " + nombre + " - $" + precio);
    }
}