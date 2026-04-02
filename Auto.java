public class Auto {
    String marca;
    String modelo;
    String patente;
    boolean disponible;

    // Constructor para auto
    public Auto(String marca, String modelo, String patente) {
        this.marca = marca;
        this.modelo = modelo;
        this.patente = patente;
        this.disponible = true;
    }

    // Metodos
    public void mostrarInfo() {
        System.out.println("Auto: " + marca + " " + modelo + " | Patente: " + patente + " | Disponible: " + disponible);
    }

    public void alquilar() {
        this.disponible = false;
    }

    public void devolver() {
        this.disponible = true;
    }
}