public class Cliente {
    String nombre;
    String apellido;
    String dni;

    
    public Cliente(String nombre, String apellido, String dni) {
        this.nombre = nombre;
        this.apellido = apellido;
        this.dni = dni;
    }

    
    public void mostrarInfo() {
        System.out.println("Cliente: " + nombre + " " + apellido + " | DNI: " + dni);
    }

    public String getNombreCompleto() {
        return nombre + " " + apellido;
    }
}