public class Alquiler {
    Cliente cliente;
    Auto auto;
    int dias;

   
    public Alquiler(Cliente cliente, Auto auto, int dias) {
        this.cliente = cliente;
        this.auto = auto;
        this.dias = dias;
        this.auto.alquilar();
    }

    
    public double calcularCosto() {
        return dias * 5000;
    }

    
    public double calcularCosto(double descuento) {
        return (dias * 5000) - descuento;
    }

    public void mostrarResumen() {
        System.out.println("--- Resumen de Alquiler ---");
        cliente.mostrarInfo();
        auto.mostrarInfo();
        System.out.println("Dias: " + dias);
        System.out.println("Costo total: $" + calcularCosto());
    }
}