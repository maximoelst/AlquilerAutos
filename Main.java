public class Main {
    public static void main(String[] args) {

        
        Auto auto1 = new Auto("Ford", "Fiesta", "ABC123");
        Auto auto2 = new Auto("Toyota", "Corolla", "XYZ789");

        Cliente cliente1 = new Cliente("Juan", "Perez", "12345678");
        Cliente cliente2 = new Cliente("Maria", "Lopez", "87654321");

        System.out.println("=== Autos disponibles ===");
        auto1.mostrarInfo();
        auto2.mostrarInfo();

        Alquiler alquiler1 = new Alquiler(cliente1, auto1, 3);
        Alquiler alquiler2 = new Alquiler(cliente2, auto2, 5);

        System.out.println("\n=== Alquileres ===");
        alquiler1.mostrarResumen();
        System.out.println();
        alquiler2.mostrarResumen();

        System.out.println("\n=== Con descuento ===");
        System.out.println("Costo con descuento de $2000: $" + alquiler1.calcularCosto(2000));

        System.out.println("\n=== Devolucion ===");
        auto1.devolver();
        System.out.println("Auto devuelto:");
        auto1.mostrarInfo();
    }
}