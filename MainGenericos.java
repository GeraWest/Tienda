import java.util.ArrayList;

public class MainGenericos {
    public static void main(String[] args) {
        ArrayList<Producto<?>> inventario = new ArrayList<>();

        inventario.add(new Libro("Java Basico", 299.99, 350));
        inventario.add(new Electronico("Laptop ASUS", 15999.99, "2 anos"));
        inventario.add(new Libro("Patrones de Diseno", 499.50, 420));
        inventario.add(new Electronico("Smartphone Samsung", 10999.00, "1 ano"));
        inventario.add(new Ropa("Playera Nike", 799.99, "M"));

        System.out.println("Inventario Completo");
        for (Producto<?> p : inventario) {
            p.mostrarDetalles();
        }

        System.out.println("\n-----Filtrado Inteligente------");
        for (Producto<?> p : inventario) {
            if (p instanceof Libro && (Integer)p.getExtra() > 400) {
                p.mostrarDetalles();
            } else if (p instanceof Electronico && !((String)p.getExtra()).contains("1 ano")) {
                p.mostrarDetalles();
            }
        }
    }
}
