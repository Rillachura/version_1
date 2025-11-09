// Clase base ligera
import java.util.ArrayList;
class Persona {
    protected String nombre;
    protected String apellido;
    protected String dni;
    protected String telefono;
    protected String correo;
    protected String direccion;

    private static ArrayList<Persona> personasRegistradas = new ArrayList<>();

    public Persona(String nombre, String apellido, String dni, String telefono, String correo, String direccion) {
        this.nombre = nombre.toUpperCase();
        this.apellido = apellido.toUpperCase();
        this.dni = dni;
        this.telefono = telefono;
        this.correo = correo;
        this.direccion = direccion;

        personasRegistradas.add(this);
    }

    public Persona() {}

    public String getNombre() { return nombre; }
    public String getApellido() { return apellido; }
    public String getDni() { return dni; }
    public String getTelefono() { return telefono; }
    public String getCorreo() { return correo; }
    public String getDireccion() { return direccion; }

    public static ArrayList<Persona> getPersonasRegistradas() { return personasRegistradas; }

    @Override
    public String toString() {
        return nombre + " " + apellido +
               "\n | DNI: " + dni +
               "\n | Tel: " + telefono +
               "\n | Correo: " + correo +
               "\n | Dirección: " + direccion ;
    }
}
