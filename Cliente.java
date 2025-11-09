import java.util.ArrayList;

class Cliente extends Persona {
    private String idCliente;
    private ArrayList<Cuenta> cuentas;

    
    public Cliente(String nombre, String apellido, String dni, String telefono, String correo, String direccion,
                   String idCliente, ArrayList<Cuenta> cuentas) {
        super(nombre, apellido, dni, telefono, correo, direccion);
        this.idCliente = idCliente;
        this.cuentas = cuentas != null ? cuentas : new ArrayList<>();
    }

    // Constructor vacio
    public Cliente() {
        this.cuentas = new ArrayList<>();
    }

    // Setters con validacion ( usando la metodos de la clase Validador )
        // Nombre
    public boolean setNombre(String nombre) {
        if (!Validador.esSoloLetras(nombre) || nombre.length() < 3 || nombre.length() > 16) return false;
        this.nombre = nombre.toUpperCase();
        return true;
    }
        // Apellido
    public boolean setApellido(String apellido) {
        if (!Validador.esSoloLetras(apellido) || apellido.length() < 3 || apellido.length() > 21) return false;
        this.apellido = apellido.toUpperCase();
        return true;
    }
        // DNI
    public boolean setDni(String dni) {
        if (!Validador.esDniValido(dni)) return false;
        this.dni = dni;
        return true;
    }
        // Telefono
    public boolean setTelefono(String telefono) {
        if (!Validador.esTelefonoValido(telefono)) return false;
        this.telefono = telefono;
        return true;
    }
        // Correo
    public boolean setCorreo(String correo) {
        if (!Validador.esCorreoValido(correo)) return false;
        this.correo = correo;
        return true;
    }

    public void setIdCliente(String idCliente) { this.idCliente = idCliente; } // Set comun de idCliente
    public void setDireccion(String direccion) { this.direccion = direccion; } // Set comun de direccion
    public void agregarCuenta(Cuenta cuenta) { if (cuenta != null) cuentas.add(cuenta); }

    public ArrayList<Cuenta> getCuentas() { return cuentas; }
    public String getIdCliente() { return idCliente; }

    @Override
    public String toString() {
        return "Cliente{ " + super.toString() + "\n | idCliente = " + idCliente + " }\n";
    }
}