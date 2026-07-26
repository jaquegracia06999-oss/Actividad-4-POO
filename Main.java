public class Main {

    public static void main(String[] args) {

        Producto[] inventario = {
            new Electrónico("Celular", 17000),
            new Alimento("Pan", 35),
            new Ropa("Pantalon", 480)
        };

        for (Producto producto : inventario) {
            producto.mostrarInformacion();
        }
    }
}